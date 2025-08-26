package program;

import io.github.cdimascio.dotenv.Dotenv;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

    @SpringBootApplication
    public class KlixLinkApplication {

        public static void main(String[] args) {
            Dotenv dotenv = Dotenv.load();

            dotenv.entries().forEach(entry ->
                    System.setProperty(entry.getKey(), entry.getValue())
            );
            SpringApplication.run(KlixLinkApplication.class, args);
        }
    }

