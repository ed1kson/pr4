package eduard_oplakanksyi_pr1.config;

import eduard_oplakanksyi_pr1.model.Student;
import eduard_oplakanksyi_pr1.service.StudentService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class DataInitializer {

    @Bean
    CommandLineRunner init(StudentService service) {
        return args -> {
            service.addStudent(new Student("edik", "titan@gmail.com", 18));
            service.addStudent(new Student("misha", "mishasniper@gmail.com", 18));
            service.addStudent(new Student("nikita", "nikita2006@gmail.com", 18));
            service.addStudent(new Student("svetlana", "salfetka@gmail.com", 18));
        };
    }
}
