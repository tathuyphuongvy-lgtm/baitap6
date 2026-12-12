# Bài tập cá nhân: CRUD Category với Thymeleaf và Layout Dialect

**Sinh viên thực hiện: Tạ Thùy Phương Vy — MSSV: 24110069**

Dự án được phát triển từ BT05. Tái sử dụng Entity, Repository, Service, Controller, bảo mật và xử lý tìm kiếm/phân trang; chuyển toàn bộ view JSP/JSTL sang HTML Thymeleaf. Ảnh do sinh viên cung cấp đã được đưa vào header. Footer có họ tên và mã sinh viên.

## Sửa hiển thị tiếng Việt

Đã thay font hệ thống/serif ở tiêu đề bằng **Noto Sans nhúng trực tiếp trong dự án**, đủ ký tự tiếng Việt. Font tải từ `static/fonts`, không cần kết nối Google Fonts. CSS có mã phiên bản mới để trình duyệt tải lại giao diện.

Sau khi tải bản đã sửa, dừng ứng dụng cũ bằng Ctrl+C, giải nén và chạy lại bản mới; nhấn Ctrl+F5 trên trang web. ZIP có JAR được build lại, nên `scripts\run-demo.bat` cũng dùng bản sửa mới.

## Giao diện riêng của bản Phương Vy

- Tông **hồng đất, tím mận và kem**, nhận diện **Vy · Catalog**.
- Header nền tím có ảnh chân dung của Phương Vy, họ tên và MSSV.
- Menu dọc bên trái trên máy tính, chuyển thành thanh điều hướng gọn trên điện thoại.
- Trang Category có các ô tóm tắt, vùng tìm kiếm và bảng danh mục được thiết kế lại.
- Trang đăng nhập, form, nút, bảng, phân trang và footer dùng cùng phong cách mới.
- Mã nghiệp vụ được tái sử dụng từ BT05 qua bản Thymeleaf đính kèm; dữ liệu demo của bản này lưu riêng trong `data/thymeleaf-category-vy.mv.db`.

## 1. Chạy nhanh trên Windows

1. Giải nén ZIP hoàn toàn. Mở thư mục `springboot4-thymeleaf-category-vy` có `pom.xml` bằng VS Code.
2. Cài **JDK 21** và kiểm tra `java -version`.
3. Nhấp đúp **`scripts\run-demo.bat`**. Giữ cửa sổ chạy ứng dụng mở.
4. Chờ dòng `Started AdminApplication`, mở **http://localhost:8080**.
5. Đăng nhập **admin / Admin@123**, nhấn **Danh mục** trên thanh menu.

Nếu ZIP có `dist/thymeleaf-category-vy.jar`, script chạy ngay bản đã build, không cần tải Maven/thư viện. Nếu không có, script dùng Maven Wrapper để build và chạy (lần đầu cần Internet).

Chạy mã nguồn từ Terminal PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

Linux/macOS:

```bash
chmod +x mvnw scripts/run-demo.sh
./mvnw spring-boot:run
```

Dừng ứng dụng bằng **Ctrl+C**. Không cần cài Tomcat riêng hay MySQL để chạy thử.

## 2. Đối chiếu yêu cầu

| Yêu cầu | Phần thực hiện |
| --- | --- |
| Tái sử dụng BT05 | Giữ model, repository, service, controller, đăng ký/đăng nhập/đăng xuất, phân quyền và CRUD User |
| CRUD Category | Danh sách, chi tiết, thêm, sửa và xóa có xác nhận |
| Tìm kiếm | Tìm trong tên và mô tả, không phân biệt hoa/thường; giữ từ khóa khi chuyển trang |
| Phân trang | Chọn 5/10/20 dòng, đầu/trước/số trang/sau/cuối; giới hạn số trang hợp lệ |
| View Thymeleaf | Các file HTML trong `src/main/resources/templates` |
| Layout Dialect | `layouts/main.html` và `layout:decorate`, `layout:fragment`, `layout:title-pattern` |
| Header chứa ảnh cá nhân | `fragments/header.html`; ảnh thật tại `static/images/student-vy.png` |
| Content | Mỗi view cung cấp `layout:fragment="content"` |
| Footer chứa thông tin sinh viên | `fragments/footer.html`: Tạ Thùy Phương Vy, mã sinh viên 24110069 |
| Fragment tái sử dụng | Header, footer, phân trang, danh sách lỗi form |

Nội dung triển khai bám phần biểu thức `${...}`, `*{...}`, URL `@{...}`, `th:object`, `th:field`, `th:each`, `th:if`, `th:replace` và hướng dẫn layout trong bài giảng Thymeleaf. Không còn JSP/JSTL hoặc cấu hình resolver JSP.

## 3. Thao tác kiểm tra Category

- Chọn **Danh mục**, xem dữ liệu mẫu. Nhấn tên danh mục để xem chi tiết.
- Nhấn **Thêm danh mục**, nhập tên và mô tả, chọn trạng thái, nhấn **Lưu danh mục**.
- Nhập từ khóa có trong tên hoặc mô tả rồi nhấn **Tìm kiếm**. Nhấn **Đặt lại** để xem tất cả.
- Đổi số dòng thành 5/10/20 rồi nhấn **Tìm kiếm**. Chuyển bằng các nút phân trang phía dưới.
- Nhấn **Sửa**, đổi thông tin rồi lưu. Thử tắt ô **Cho phép hoạt động** để kiểm tra checkbox.
- Nhấn **Xóa**, xác nhận; bản ghi bị xóa khỏi database.
- Thử để trống tên, nhập tên trùng hoặc tên dài hơn 100 ký tự: form báo lỗi.
- Tìm từ khóa không tồn tại: hiện trạng thái không có kết quả.

Các thay đổi dữ liệu dùng POST và CSRF. Thymeleaf tự thêm CSRF token vào form có `th:action`. Nội dung người dùng được hiển thị bằng `th:text` để escape HTML.

## 4. Tài khoản và database

| Vai trò | Tên đăng nhập | Mật khẩu |
| --- | --- | --- |
| ADMIN | `admin` | `Admin@123` |
| USER | `user1` đến `user12` | `User@123` |

Mặc định dùng H2 lưu trên đĩa tại `data/thymeleaf-category-vy.mv.db`; dữ liệu còn sau khi tắt ứng dụng. Lần đầu tự tạo 12 Category và 13 tài khoản mẫu khi bảng tương ứng rỗng. USER không vào được `/admin/**`; đăng ký chỉ tạo USER. Mật khẩu dùng BCrypt. Đây là tài khoản demo cho bài tập.

Dùng **MySQL 8+** nếu cần:

1. Tạo database bằng `database/schema-mysql.sql` (hoặc cho tài khoản quyền tự tạo database).
2. Trong PowerShell tại thư mục dự án:

```powershell
$env:DB_USERNAME="root"
$env:DB_PASSWORD="mat_khau_mysql_cua_ban"
.\mvnw.cmd spring-boot:run "-Dspring-boot.run.profiles=mysql"
```

Chạy JAR với MySQL:

```powershell
java -jar .\dist\thymeleaf-category-vy.jar --spring.profiles.active=mysql
```

Mặc định database MySQL là `thymeleaf_category_vy_db`. Đặt `DB_URL` nếu cần đổi host, port hoặc tên database. H2 và MySQL có dữ liệu riêng; ứng dụng không tự di chuyển dữ liệu. Không commit mật khẩu thật.

## 5. Cấu trúc chính

```text
src/main/java/vn/edu/utex/admin/
  config/       SecurityConfig, DemoData, ViewModelAdvice
  model/        Category, AppUser, Role (tái sử dụng BT05)
  repository/   JPA Repository (tái sử dụng BT05)
  service/      CategoryService, UserService, Queries (tái sử dụng BT05)
  web/          MVC Controllers, form validation
src/main/resources/
  templates/layouts/main.html
  templates/fragments/header.html
  templates/fragments/sidebar.html
  templates/fragments/footer.html
  templates/fragments/pager.html
  templates/fragments/errors.html
  templates/admin/categories/list.html
  templates/admin/categories/detail.html
  templates/admin/categories/form.html
  templates/admin/users/
  templates/auth/
  static/css/app.css
  static/images/student-vy.png
  application.properties
  application-mysql.properties
src/test/java/.../ApplicationIntegrationTest.java
scripts/        Chạy, build, hỗ trợ đưa mã nguồn lên GitHub
```

Công nghệ: Java 21, Spring Boot 4.0.0, Spring MVC, Spring Security, JPA, Validation, Thymeleaf và `nz.net.ultraq.thymeleaf:thymeleaf-layout-dialect`. Phiên bản thư viện phụ thuộc do Spring Boot quản lý. Dự án dùng executable **JAR** vì Thymeleaf không cần JSP/Tomcat Jasper.

## 6. Thông tin và ảnh sinh viên

`src/main/resources/application.properties`:

```properties
app.student.name=T\u1ea1 Th\u00f9y Ph\u01b0\u01a1ng Vy
app.student.id=24110069
app.student.photo=/images/student-vy.png
```

Tên trong file properties dùng Unicode escape để luôn hiển thị đúng **Tạ Thùy Phương Vy**.

Ảnh đính kèm đã được chép nguyên bản vào `src/main/resources/static/images/student-vy.png`; giao diện dùng CSS `object-fit: cover` để hiển thị gọn trong header. Không dùng dịch vụ ảnh ngoài. Nếu muốn thay ảnh, thay file này rồi build lại hoặc chạy từ mã nguồn.

## 7. Build và kiểm thử

```powershell
.\mvnw.cmd clean verify
java -jar .\target\thymeleaf-category-vy.jar
```

`scripts\build.bat` chạy `clean verify` và chép JAR mới vào `dist`. Sau khi sửa mã nguồn hoặc ảnh, cần build lại trước khi dùng `run-demo.bat`; hoặc dùng `mvnw.cmd spring-boot:run` để chạy trực tiếp mã hiện tại.

Kiểm thử tích hợp chạy Tomcat thật với H2 trong bộ nhớ, không thay đổi dữ liệu demo. Kiểm tra layout render thật, ảnh/header/footer, CRUD Category/User, chi tiết, validate form, checkbox, tìm kiếm/phân trang, escape HTML, đăng ký/đăng nhập/đăng xuất, CSRF và phân quyền. Xem `CHECK_TEST.md` để biết kết quả xác minh của bản bàn giao.

## 8. GitHub và nộp bài

Đưa mã nguồn cùng `pom.xml`, Maven Wrapper, README, ảnh cá nhân, SQL và tests lên repository bài tập. `.gitignore` bỏ qua `target`, `dist`, `data`, log và `.env`.

Nếu đã có Git và GitHub CLI:

```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\publish-github.ps1 -Public
```

Script chỉ chạy khi bạn chủ động gọi; có thể tạo repository công khai, bao gồm ảnh và thông tin sinh viên trong dự án. Nếu muốn repository riêng tư, bỏ `-Public` và cấp quyền cho giảng viên theo yêu cầu. Mặc định tên repository là `24110069-TaThuyPhuongVy-Thymeleaf-Category`.

Hoặc tạo repository trên GitHub rồi dùng Git trong VS Code. Nộp link repository hoặc ZIP theo đúng ô nộp của giảng viên. Việc bàn giao ZIP không có nghĩa đã tạo repository hay nộp bài lên LMS.

## 9. Lỗi thường gặp

- Java chưa cài hoặc phiên bản thấp: cài JDK 21, đặt JAVA_HOME và mở Terminal mới.
- Cổng 8080 bận: dừng ứng dụng cũ, hoặc `java -jar .\dist\thymeleaf-category-vy.jar --server.port=8081`, mở http://localhost:8081.
- MySQL Access denied: kiểm tra DB_USERNAME, DB_PASSWORD và quyền database.
- Database H2 đang được dùng: dừng phiên ứng dụng cũ; không chạy hai phiên cùng thư mục dữ liệu.
- Sửa code nhưng giao diện cũ: build lại bằng `scripts\build.bat` hoặc chạy từ mã nguồn.
- Maven chưa tải được thư viện: kiểm tra mạng/proxy; chạy lại khi có Internet.

Tài liệu tham khảo: bài giảng `11_Thymeleaf.pdf` được gửi kèm yêu cầu và tài liệu chính thức https://ultraq.github.io/thymeleaf-layout-dialect/getting-started/ .
