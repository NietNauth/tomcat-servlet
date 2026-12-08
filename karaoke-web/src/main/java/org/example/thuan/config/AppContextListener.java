package org.example.thuan.config;

import com.zaxxer.hikari.HikariDataSource;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import org.example.thuan.jdbc.JdbcTemplate;
import org.example.thuan.repository.BookingRepository;
import org.example.thuan.repository.EmployeeRepository;
import org.example.thuan.repository.MenuItemRepository;
import org.example.thuan.repository.RoomRepository;
import org.example.thuan.repository.impl.BookingRepositoryImpl;
import org.example.thuan.repository.impl.EmployeeRepositoryImpl;
import org.example.thuan.repository.impl.MenuItemRepositoryImpl;
import org.example.thuan.repository.impl.RoomRepositoryImpl;
import org.example.thuan.service.impl.BookingServiceImpl;
import org.example.thuan.service.impl.EmployeeServiceImpl;
import org.example.thuan.service.impl.MenuItemServiceImpl;
import org.example.thuan.service.impl.RoomServiceImpl;

public class AppContextListener implements ServletContextListener {
    public static final String ROOM_SERVICE = "roomService";
    public static final String BOOKING_SERVICE = "bookingService";
    public static final String MENU_ITEM_SERVICE = "menuItemService";
    public static final String EMPLOYEE_SERVICE = "employeeService";

    private HikariDataSource dataSource;

    @Override
    public void contextInitialized(ServletContextEvent event) {
        dataSource = new DataSourceConfig().createDataSource();
        JdbcTemplate jdbc = new JdbcTemplate(dataSource);
        RoomRepository roomRepository = new RoomRepositoryImpl(jdbc);
        BookingRepository bookingRepository = new BookingRepositoryImpl(jdbc);
        MenuItemRepository menuItemRepository = new MenuItemRepositoryImpl(jdbc);
        EmployeeRepository employeeRepository = new EmployeeRepositoryImpl(jdbc);

        ServletContext context = event.getServletContext();
        context.setAttribute(ROOM_SERVICE, new RoomServiceImpl(roomRepository));
        context.setAttribute(BOOKING_SERVICE, new BookingServiceImpl(jdbc, bookingRepository, roomRepository));
        context.setAttribute(MENU_ITEM_SERVICE, new MenuItemServiceImpl(menuItemRepository));
        context.setAttribute(EMPLOYEE_SERVICE, new EmployeeServiceImpl(employeeRepository));
    }

    @Override
    public void contextDestroyed(ServletContextEvent event) {
        if (dataSource != null) {
            dataSource.close();
        }
    }
}
