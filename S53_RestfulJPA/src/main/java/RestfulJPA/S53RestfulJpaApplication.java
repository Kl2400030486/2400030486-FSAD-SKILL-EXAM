package RestfulJPA;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "RestfulJPA.Repository")
public class S53RestfulJpaApplication {

    public static void main(String[] args) {
        SpringApplication.run(S53RestfulJpaApplication.class, args);
    }
}