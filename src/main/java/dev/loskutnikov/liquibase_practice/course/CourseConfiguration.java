package dev.loskutnikov.liquibase_practice.course;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.*;

import java.math.BigDecimal;

@Configuration
public class CourseConfiguration {

    @Bean
    CommandLineRunner demo(
            CourseRepository courseRepository
    ) {
        return args -> {
            Course course = new Course();
            course.setTitle("Liquibase Basics");
            course.setPrice(new BigDecimal("1990.00"));
            course.setDescription("Java Developer");
            course.setEmail("igor@losku.ru");
            course.setAge(47);

            courseRepository.save(course);
        };
    }
}
