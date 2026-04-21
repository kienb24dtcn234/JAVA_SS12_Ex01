package re.homework;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class JavaSs12Ex1Application {

    public static void main(String[] args) {
        SpringApplication.run(JavaSs12Ex1Application.class, args);
        System.out.println("Hospital Web Service is ready on Embedded Tomcat!");
    }

    // spring-boot-starter-web được gọi là "Starter" vì nó gom sẵn nhiều dependency
    // cần cho ứng dụng Web vào một gói duy nhất do Spring Boot cung cấp.
    //
    // Nhờ đó, ta không phải tự khai báo rời rạc các thư viện như Spring MVC,
    // Jackson (JSON), logging hay Embedded Tomcat. Chỉ cần thêm một starter,
    // Spring Boot sẽ auto-configure toàn bộ stack Web và ứng dụng có thể chạy
    // ngay trên server nhúng mà không cần cấu hình XML phức tạp hay cài Tomcat ngoài.
}
