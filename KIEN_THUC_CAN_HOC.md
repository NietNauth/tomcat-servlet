# Kiến thức cần học — dự án Karaoke Manager (Servlet + JSP + JDBC)

Tài liệu này tổng hợp những gì cần nắm để hiểu và tự viết lại được dự án.
Mỗi phần có: **khái niệm**, **chỗ dùng trong code**, **điểm cần nhớ**, và **bài tập nhỏ**.

---

## 0. Lộ trình gợi ý

| Thứ tự | Chủ đề | Mức độ |
|---|---|---|
| 1 | Java core: OOP, interface, generics, lambda, `Optional`, Stream, `java.time` | Bắt buộc |
| 2 | Maven: pom, dependency, multi-module, plugin | Bắt buộc |
| 3 | HTTP cơ bản: GET/POST, status code, redirect, cookie/session | Bắt buộc |
| 4 | Servlet API (Jakarta): vòng đời, request/response, `web.xml`, listener | Bắt buộc |
| 5 | JSP + EL + JSTL | Bắt buộc |
| 6 | JDBC + SQL (MySQL) + connection pool (HikariCP) | Bắt buộc |
| 7 | Transaction, `ThreadLocal` | Quan trọng |
| 8 | Kiến trúc phân lớp: Controller → Service → Repository, DTO/Entity/Mapper | Quan trọng |
| 9 | Validation, xử lý exception, phân trang | Quan trọng |
| 10 | Logging (SLF4J + Logback) | Nên biết |
| 11 | Embedded Tomcat, đóng gói fat-jar | Nên biết |
| 12 | Bảo mật web: XSS, CSRF, SQL injection | Nên biết |
| 13 | Bước tiếp theo: Unit test, Filter, Spring Boot | Mở rộng |

---

## 1. Java core

**Cần biết**
- Class, interface, abstract class, kế thừa (`BaseServlet` là abstract, các Servlet kế thừa nó).
- **Generics**: `Page<T>`, `RowMapper<T>`, `<T> T getBean(String name, Class<T> type)`.
- **Lambda & functional interface**: `RowMapper` có `@FunctionalInterface` nên viết được `rs -> new Room(...)`.
- **Method reference**: `BookingMapper::toDTO`, `PreparedStatement::executeUpdate`.
- **Varargs**: `query(String sql, RowMapper<T> mapper, Object... params)`.
- **`Optional`**: `findByCode(...)` trả `Optional<Room>`; dùng `map`, `flatMap`, `filter`, `ifPresent`, `orElseThrow`.
- **Stream API**: `.stream().map(...).toList()`.
- **`java.time`**: `LocalDate`, `LocalTime`, `LocalDate.parse(...)`, `DateTimeParseException`.
- **Exception**: checked (`SQLException`, `IOException`) và unchecked (`RuntimeException`). Dự án bọc `SQLException` thành `DataAccessException` (unchecked) để code tầng trên gọn hơn.
- **try-with-resources**: tự đóng `Connection`, `PreparedStatement`, `ResultSet`, `InputStream`.
- `UUID.randomUUID()` để sinh khóa chính.

**Chỗ xem trong code**
- `karaoke-core/.../jdbc/JdbcTemplate.java` — generics, lambda, varargs, try-with-resources.
- `karaoke-web/.../service/impl/BookingServiceImpl.java` — `Optional` chain trong `findRoomOptions`.

**Bài tập**
- Viết lại `findRoomOptions` bằng `if/else` thường, rồi so sánh với bản dùng `Optional`.

---

## 2. Maven

**Cần biết**
- Cấu trúc `pom.xml`: `groupId`, `artifactId`, `version`, `packaging`.
- **Multi-module**: pom cha (`packaging=pom`) khai báo `<modules>`: `karaoke-core` (thư viện dùng chung) và `karaoke-web` (ứng dụng).
- **`dependencyManagement`** ở pom cha: khai báo version một chỗ, pom con chỉ cần `groupId` + `artifactId`.
- **Scope**: `compile` (mặc định), `runtime` (MySQL driver, Logback — không cần lúc compile), `test`, `provided`.
- **`exclusions`**: loại dependency kéo theo bị trùng (JSTL API loại Servlet/EL API vì Tomcat 11 đã có).
- Xung đột phiên bản: HikariCP kéo `slf4j-api 1.7`, phải ghim `2.x` cho Logback 1.6.
- **Plugin**:
  - `maven-resources-plugin` — copy `src/main/webapp` sang `target/webapp`.
  - `maven-shade-plugin` — gộp tất cả thành **fat-jar** chạy được bằng `java -jar`, có `Main-Class`.
- Vòng đời: `clean`, `compile`, `package`, `install`.

**Lệnh hay dùng**
```bash
mvn clean package            # build cả 2 module
mvn dependency:tree          # xem cây dependency, tìm xung đột
java -jar karaoke-web/target/karaoke-web-1.0-SNAPSHOT.jar
```

**Bài tập**
- Chạy `mvn dependency:tree` trong `karaoke-web` và tìm xem `slf4j-api` đến từ đâu.

---

## 3. HTTP cơ bản

**Cần biết**
- Request gồm: method, URL, query string, header, body. Response gồm: status, header, body.
- **GET** để đọc (hiển thị danh sách, form), **POST** để thay đổi dữ liệu (thêm/sửa/xóa).
- Status code: `200`, `302` (redirect), `404`, `500`.
- Form HTML gửi dữ liệu dạng `application/x-www-form-urlencoded`.
- **Cookie & Session**: HTTP không có trạng thái; Session (cookie `JSESSIONID`) giúp server nhớ người dùng giữa các request.
- **Pattern PRG (Post/Redirect/Get)**: sau POST thành công thì redirect sang trang GET → F5 không gửi lại form.

**Chỗ xem trong code**
- `RoomServlet.save()` → thành công thì `redirect(...)`, lỗi validate thì `forward` lại form.

**Bài tập**
- Mở DevTools (F12) → tab Network, thêm một phòng, quan sát request POST trả `302` rồi trình duyệt GET `/rooms`.

---

## 4. Servlet API (Jakarta Servlet 6)

**Cần biết**
- Gói `jakarta.servlet.*` (Tomcat 10+), **không còn** `javax.servlet.*`.
- **Vòng đời Servlet**: `init()` → `service()` (gọi `doGet`/`doPost`) → `destroy()`.
- **Mỗi Servlet chỉ có 1 instance**, nhiều thread dùng chung → **không lưu dữ liệu của request vào field**. Field chỉ nên chứa đối tượng dùng chung, không đổi (như `roomService`).
- `HttpServletRequest`: `getParameter`, `setAttribute`, `getSession`, `getContextPath`, `getRequestDispatcher`.
- `HttpServletResponse`: `sendRedirect`, `setStatus`.
- **Forward vs Redirect**:
  - `forward`: chuyển nội bộ server, URL không đổi, giữ request attribute → dùng để render JSP.
  - `redirect`: bảo trình duyệt gọi URL mới, mất request attribute → dùng sau POST.
- **4 phạm vi (scope)** lưu dữ liệu: page, **request**, **session**, **application** (`ServletContext`).
- **`web.xml`**: khai báo servlet, `servlet-mapping`, `listener`, `error-page`, encoding UTF-8, `jsp-config`.
  - `<url-pattern></url-pattern>` (rỗng) = trang gốc `/` của ứng dụng.
- **`ServletContextListener`**: chạy 1 lần khi ứng dụng khởi động/tắt → dùng để tạo DataSource, Service và cất vào `ServletContext` (DI thủ công).
- Thư mục `WEB-INF/` không truy cập trực tiếp từ trình duyệt được → đặt JSP ở `WEB-INF/views` để buộc đi qua Servlet.

**Chỗ xem trong code**
- `config/AppContextListener.java` — khởi tạo và đóng pool, đăng ký service.
- `controller/BaseServlet.java` — `getBean`, `param`, `render`, `redirect`, **flash message** (lưu vào session, lấy ra 1 lần rồi xóa).
- `controller/RoomServlet.java` — điều hướng theo tham số `action` (`new`, `edit`, `update`, `delete`).
- `WEB-INF/web.xml`.

**Bài tập**
- Thử chuyển cấu hình `RoomServlet` từ `web.xml` sang annotation `@WebServlet("/rooms")` và giải thích khác biệt.
- Tự viết một `Filter` ghi log thời gian xử lý mỗi request.

---

## 5. JSP, EL, JSTL

**Cần biết**
- JSP được Tomcat dịch thành Servlet (xem các file `*_jsp.java` trong thư mục `tomcat.8080/work`).
- **Directive**: `<%@ taglib ... %>`, `<%@ include file="..." %>` (gộp file `.jspf` lúc dịch).
- **EL (Expression Language)**: `${room.name}` gọi `getName()`; `${empty list}`, toán tử 3 ngôi `${a ? b : c}`, `${pageContext.request.contextPath}`.
  - EL tìm biến lần lượt: page → request → session → application. Có thể chỉ rõ: `${requestScope.message}`.
- **JSTL** (`jakarta.tags.core`, `jakarta.tags.fmt`):
  - `c:if`, `c:choose/c:when/c:otherwise`, `c:forEach` (có `varStatus`), `c:set`, `c:out`.
  - `fmt:formatNumber`, `fmt:setLocale`.
- Bố cục dùng chung: `header.jspf`, `footer.jspf`, `pagination.jspf`, `errors.jspf`.
- Luôn dùng `${ctx}` (context path) khi tạo link để app vẫn chạy nếu không deploy ở `/`.

**Chỗ xem trong code**
- `WEB-INF/views/rooms/list.jsp`, `common/header.jspf`, `common/pagination.jspf`.

**Bài tập**
- Viết trang chi tiết một phòng `rooms/detail.jsp` có định dạng giá tiền.

---

## 6. JDBC, SQL, Connection Pool

**Cần biết**
- Các đối tượng chính: `DataSource` → `Connection` → `PreparedStatement` → `ResultSet`.
- **Luôn dùng `PreparedStatement` với `?`** để chống SQL injection, không nối chuỗi giá trị người dùng nhập.
- `executeQuery()` cho SELECT, `executeUpdate()` cho INSERT/UPDATE/DELETE (trả số dòng bị ảnh hưởng).
- **Connection pool (HikariCP)**: mở kết nối DB rất tốn → pool giữ sẵn và cho mượn. `close()` một connection từ pool nghĩa là **trả lại pool**, không đóng thật.
- Cấu hình đọc từ `db.properties` qua `ClassLoader.getResourceAsStream` (không commit mật khẩu thật; có file `.example`).
- **RowMapper**: hàm chuyển 1 dòng `ResultSet` thành 1 object.
- **`JdbcTemplate` tự viết**: gom code lặp (mở connection, set tham số, đóng tài nguyên, bắt `SQLException`) vào một chỗ — đây cũng là ý tưởng của `JdbcTemplate` trong Spring.
- SQL cần biết: `CREATE TABLE`, `PRIMARY KEY`, `UNIQUE`, `FOREIGN KEY`, `SELECT ... WHERE ... ORDER BY`, `COUNT(*)`, `LIMIT ? OFFSET ?`, charset `utf8mb4` (tiếng Việt, emoji).
- **Update có điều kiện (atomic)**: `UPDATE room SET occupied = TRUE WHERE code = ? AND occupied = FALSE` → nếu trả về 0 dòng nghĩa là phòng đã có người đặt; tránh 2 người cùng đặt một phòng.

**Chỗ xem trong code**
- `karaoke-core/.../jdbc/JdbcTemplate.java`, `RowMapper.java`
- `karaoke-web/.../config/DataSourceConfig.java`
- `karaoke-web/.../repository/impl/RoomRepositoryImpl.java` (`occupy`, `release`)
- `karaoke-web/db/schema.sql`, `seed.sql`

**Bài tập**
- Thêm chức năng tìm phòng theo tên: `WHERE name LIKE ?` (tham số là `"%" + keyword + "%"`).

---

## 7. Transaction và ThreadLocal

**Cần biết**
- Transaction đảm bảo **ACID**: một nhóm câu lệnh hoặc thành công hết, hoặc không có gì thay đổi.
- Trong JDBC: `conn.setAutoCommit(false)` → chạy lệnh → `commit()`; lỗi thì `rollback()`.
- Mọi câu lệnh trong cùng transaction **phải dùng chung một `Connection`**.
- **`ThreadLocal<Connection>`**: mỗi request chạy trên một thread riêng, nên cất connection vào `ThreadLocal` để các repository trong cùng thread tự dùng lại connection đó mà không cần truyền qua tham số.
- `inTransaction` lồng nhau: nếu đã có transaction thì chạy luôn, không mở cái mới.
- Phải `transactionConnection.remove()` trong `finally` (thread của Tomcat được tái sử dụng, quên xóa sẽ rò rỉ).

**Chỗ xem trong code**
- `JdbcTemplate.inTransaction(...)`
- `BookingServiceImpl.create/update/delete` — đặt phòng = chiếm phòng + ghi booking trong 1 transaction.

**Bài tập**
- Cố tình ném exception sau `occupyRoom(...)` trong `create` rồi kiểm tra DB: phòng có bị đánh dấu "có khách" không? (Đáp án đúng: không, vì đã rollback.)

---

## 8. Kiến trúc phân lớp

```
Trình duyệt
   │  HTTP
Controller (Servlet)   ← đọc tham số, gọi service, chọn view / redirect
   │  Form / DTO
Service                ← nghiệp vụ, validate, transaction
   │  Entity
Repository             ← chỉ làm việc với SQL
   │  JDBC
MySQL
```

**Các loại object**
- **Entity** (`entity/Room`, `Booking`, `MenuItem`): ánh xạ bảng DB, kiểu dữ liệu thật (`long`, `LocalDate`, `UUID`).
- **Form** (`dto/RoomForm`...): dữ liệu người dùng nhập, **toàn String** để giữ nguyên giá trị sai khi hiển thị lại form.
- **DTO** (`dto/RoomDTO`...): dữ liệu gửi ra view, chỉ chứa thứ view cần (không có `id`).
- **Mapper** (`mapper/RoomMapper`...): chuyển Entity ↔ DTO/Form.

**Nguyên tắc**
- Lập trình theo **interface** (`RoomService`, `RoomRepository`) + lớp `impl`.
- **Dependency Injection thủ công qua constructor**: `new BookingServiceImpl(jdbc, bookingRepository, roomRepository)` trong `AppContextListener`.
- Controller không viết SQL; Repository không biết đến HTTP.
- `karaoke-core` là code dùng chung, không phụ thuộc web (JDBC, phân trang, exception).

**Bài tập**
- Thêm chức năng **Nhân viên (Employee)** đầy đủ các lớp: schema → entity → repository → service → DTO/Form/Mapper → servlet → JSP → đăng ký trong `web.xml` và `AppContextListener`.

---

## 9. Validation, Exception, Phân trang

**Validation**
- Kiểm tra ở tầng Service: bắt buộc nhập, định dạng (regex `HD\d{3}`), parse số/ngày, trùng mã.
- Gom tất cả lỗi vào `List<String>` rồi `ValidationException.throwIfAny(errors)`.
- Controller bắt `ValidationException` → đặt `errors` vào request → hiển thị lại form với dữ liệu cũ.
- Chuẩn hóa dữ liệu trước khi kiểm tra (`trim`, `toUpperCase`).

**Exception**
- `ValidationException`: lỗi do người dùng → hiện thông báo.
- `DataAccessException`: lỗi DB → để lan lên, Tomcat chuyển đến trang `error/500.jsp` (cấu hình `error-page`).

**Phân trang**
- `PageRequest(page, size)` → `offset = (page - 1) * size`.
- 2 câu SQL: `COUNT(*)` để biết tổng, và `LIMIT ? OFFSET ?` để lấy dữ liệu trang.
- `totalPages = ceil(total / size)` viết bằng số nguyên: `(total + size - 1) / size`.
- `Page.map(...)` để đổi `Page<Room>` thành `Page<RoomDTO>`.

**Chỗ xem trong code**
- `karaoke-core/.../exception/`, `karaoke-core/.../paging/`, `JdbcTemplate.queryPage`, `common/pagination.jspf`.

---

## 10. Logging (SLF4J + Logback)

**Cần biết**
- **SLF4J** là API (interface) ghi log, **Logback** là phần cài đặt thật.
- Lấy logger: `LoggerFactory.getLogger(Xxx.class)`; dùng `log.info("Phòng {} đã được đặt", code)` (placeholder `{}`, không nối chuỗi).
- Cấp độ: `TRACE < DEBUG < INFO < WARN < ERROR`.
- `logback.xml`: appender ra console và ra file `logs/app.log`, xoay file theo ngày, giữ 30 ngày.
- `jul-to-slf4j` + `SLF4JBridgeHandler`: chuyển log của Tomcat (dùng `java.util.logging`) sang Logback.

**Chỗ xem trong code**
- `Main.java`, `src/main/resources/logback.xml`.

**Bài tập**
- Thêm log `INFO` khi tạo/xóa booking và log `WARN` khi validate thất bại.

---

## 11. Embedded Tomcat & chạy ứng dụng

**Cần biết**
- Thay vì cài Tomcat rồi deploy file `.war`, dự án **nhúng Tomcat** vào code: `new Tomcat()`, `setPort(8080)`, `addWebapp("", path)`, `start()`, `await()`.
- `tomcat-embed-jasper` cần để biên dịch JSP.
- Thư mục `tomcat.8080/` được tạo khi chạy (chứa JSP đã dịch) → nên cho vào `.gitignore`.
- Cần MySQL chạy sẵn và có `db.properties` đúng.

**Các bước chạy**
1. Tạo DB và chạy `karaoke-web/db/schema.sql`, `seed.sql`.
2. Copy `db.properties.example` → `db.properties`, điền thông tin.
3. `mvn clean package` rồi chạy `Main` (hoặc `java -jar` file shade).
4. Mở `http://localhost:8080`.

---

## 12. Bảo mật web cơ bản

- **SQL Injection**: đã xử lý nhờ `PreparedStatement`. Không bao giờ nối chuỗi input vào SQL (chỉ nối phần cố định như `WHERE occupied = FALSE`).
- **XSS**: `${...}` trong JSP **không** tự escape HTML; `<c:out value="..."/>` thì có.
  - Ví dụ trong `rooms/list.jsp`: tên phòng dùng `c:out` (an toàn), còn `${room.code}` in thẳng — an toàn nhờ validate định dạng mã, nhưng nên tập thói quen dùng `c:out` (hoặc `fn:escapeXml`) cho mọi dữ liệu người dùng nhập.
- **CSRF**: form POST hiện chưa có token chống CSRF → tìm hiểu cách sinh token lưu trong session và kiểm tra trong Filter.
- **Bí mật cấu hình**: không commit `db.properties` có mật khẩu thật.
- Xóa dữ liệu chỉ qua **POST**, không dùng link GET (đã làm đúng).

---

## 13. Mở rộng sau khi nắm vững

1. **Unit test** với JUnit 5 + Mockito: test `BookingServiceImpl` bằng repository giả (mock).
2. **Filter**: logging, kiểm tra đăng nhập, chống CSRF.
3. **Đăng nhập / phân quyền**: lưu user vào session, băm mật khẩu bằng BCrypt.
4. **REST API + JSON** (Jackson) bên cạnh giao diện JSP.
5. **Flyway/Liquibase** để quản lý thay đổi schema DB.
6. **Spring Boot**: sau khi hiểu Servlet/JDBC thủ công, sẽ thấy Spring tự động hóa đúng những thứ dự án này đang tự làm:

| Tự làm trong dự án | Spring tương ứng |
|---|---|
| `AppContextListener` tạo & nối các object | IoC Container, `@Component`, `@Autowired` |
| `BaseServlet` + `action` param | `@Controller`, `@GetMapping`, `@PostMapping` |
| `JdbcTemplate` tự viết | `org.springframework.jdbc.core.JdbcTemplate` / Spring Data JPA |
| `jdbc.inTransaction(...)` | `@Transactional` |
| `ValidationException` + validate tay | Bean Validation `@Valid`, `@NotBlank`, `@Pattern` |
| `PageRequest` / `Page` | `Pageable` / `Page` của Spring Data |
| Flash message qua session | `RedirectAttributes.addFlashAttribute` |
| Embedded Tomcat trong `Main` | Spring Boot starter web |

---

## Checklist tự đánh giá

- [ ] Giải thích được vì sao Servlet không nên có field lưu dữ liệu của request.
- [ ] Phân biệt được forward và redirect, và khi nào dùng cái nào.
- [ ] Giải thích được PRG và flash message hoạt động thế nào.
- [ ] Vẽ được luồng một request `POST /bookings` từ trình duyệt đến DB và quay về.
- [ ] Giải thích được vì sao `JdbcTemplate` dùng `ThreadLocal` và vì sao phải `remove()`.
- [ ] Giải thích được vì sao `occupy()` dùng `WHERE ... AND occupied = FALSE`.
- [ ] Phân biệt được Entity, Form, DTO và lý do Form dùng toàn `String`.
- [ ] Biết `${x}` và `<c:out value="${x}"/>` khác nhau về bảo mật.
- [ ] Tự thêm được một module CRUD mới (ví dụ Employee) theo đúng kiến trúc.
