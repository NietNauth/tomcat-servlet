package org.example.thuan.jdbc;

import org.example.thuan.exception.DataAccessException;
import org.example.thuan.paging.Page;
import org.example.thuan.paging.PageRequest;

import javax.sql.DataSource;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class JdbcTemplate {
    private final DataSource dataSource;
    private final ThreadLocal<Connection> transactionConnection = new ThreadLocal<>();

    public JdbcTemplate(DataSource dataSource) {
        this.dataSource = dataSource;
    }

    public <T> List<T> query(String sql, RowMapper<T> mapper, Object... params) {
        return execute(sql, params, ps -> {
            List<T> list = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    list.add(mapper.mapRow(rs));
                }
            }
            return list;
        });
    }

    public <T> Optional<T> queryOne(String sql, RowMapper<T> mapper, Object... params) {
        List<T> list = query(sql, mapper, params);
        return list.isEmpty() ? Optional.empty() : Optional.of(list.get(0));
    }

    public long queryForLong(String sql, Object... params) {
        return query(sql, rs -> rs.getLong(1), params).get(0);
    }

    public <T> Page<T> queryPage(String sql, String countSql, RowMapper<T> mapper,
                                 PageRequest pageRequest, Object... params) {
        long total = queryForLong(countSql, params);
        Object[] pageParams = Arrays.copyOf(params, params.length + 2);
        pageParams[params.length] = pageRequest.getSize();
        pageParams[params.length + 1] = pageRequest.getOffset();
        List<T> content = query(sql + " LIMIT ? OFFSET ?", mapper, pageParams);
        return new Page<>(content, pageRequest, total);
    }

    public int update(String sql, Object... params) {
        return execute(sql, params, PreparedStatement::executeUpdate);
    }

    public void inTransaction(Runnable action) {
        if (transactionConnection.get() != null) {
            action.run();
            return;
        }
        try (Connection conn = dataSource.getConnection()) {
            conn.setAutoCommit(false);
            transactionConnection.set(conn);
            try {
                action.run();
                conn.commit();
            } catch (RuntimeException e) {
                conn.rollback();
                throw e;
            } finally {
                transactionConnection.remove();
                conn.setAutoCommit(true);
            }
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    private <T> T execute(String sql, Object[] params, StatementCallback<T> callback) {
        try {
            Connection current = transactionConnection.get();
            if (current != null) {
                return run(current, sql, params, callback);
            }
            try (Connection conn = dataSource.getConnection()) {
                return run(conn, sql, params, callback);
            }
        } catch (SQLException e) {
            throw new DataAccessException(e);
        }
    }

    private <T> T run(Connection conn, String sql, Object[] params, StatementCallback<T> callback)
            throws SQLException {
        try (PreparedStatement ps = conn.prepareStatement(sql)) {
            for (int i = 0; i < params.length; i++) {
                ps.setObject(i + 1, params[i]);
            }
            return callback.doInStatement(ps);
        }
    }

    @FunctionalInterface
    private interface StatementCallback<T> {
        T doInStatement(PreparedStatement ps) throws SQLException;
    }
}
