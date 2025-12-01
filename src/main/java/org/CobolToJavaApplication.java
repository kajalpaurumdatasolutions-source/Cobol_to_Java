package org;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan("org.entity")
public class CobolToJavaApplication {
    public static void main(String[] args)
    { SpringApplication.run(CobolToJavaApplication.class, args); }
}
