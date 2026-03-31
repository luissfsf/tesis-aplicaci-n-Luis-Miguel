package cesim.individuals;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = {
        "cesim"
})
@EnableJpaRepositories(basePackages = {
        "cesim.individuals.infrastructure.repository",
        "cesim.immunization.infrastructure.persistence",
        "cesim.auth.infrastructure.persistence",
        "cesim.auth.domain.repositories",
        "cesim.vaccine.infrastructure.persistence",
        "cesim.scheme.infrastructure.persistence"
})
@EntityScan(basePackages = {
        "cesim.individuals.infrastructure.models",
        "cesim.immunization.infrastructure.persistence",
        "cesim.auth.infrastructure.persistence",
        "cesim.vaccine.infrastructure.persistence",
        "cesim.scheme.infrastructure.persistence"
})
@ComponentScan(basePackages = {"cesim"})

public class IndividualsApplication {

    public static void main(String[] args) {
        SpringApplication.run(IndividualsApplication.class, args);
    }
}