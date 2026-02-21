package rent.properly.fixitapi;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.PropertySource;

@SpringBootApplication
@PropertySource("classpath:application.properties")
public class FixItApiApplication {

    public static void main(String[] args) {
        SpringApplication.run(FixItApiApplication.class, args);
    }

}
