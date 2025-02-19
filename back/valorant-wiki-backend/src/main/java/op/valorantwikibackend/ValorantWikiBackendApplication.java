package op.valorantwikibackend;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication
@EnableJpaRepositories(basePackages = "op.valorantwikibackend.repository")
public class ValorantWikiBackendApplication {
    public static void main(String[] args) {
        SpringApplication.run(ValorantWikiBackendApplication.class, args);
    }
}