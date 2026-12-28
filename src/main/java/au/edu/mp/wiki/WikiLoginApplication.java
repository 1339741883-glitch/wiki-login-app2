package au.edu.mp.wiki;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Entry point of the Wiki content management web application.
 * Running this class starts an embedded Tomcat on port 8081.
 */
@SpringBootApplication
public class WikiLoginApplication {

    public static void main(String[] args) {
        SpringApplication.run(WikiLoginApplication.class, args);
        System.out.println("Wiki application is up on http://localhost:8081");
    }
}
