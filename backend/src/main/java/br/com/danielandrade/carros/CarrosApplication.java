package br.com.danielandrade.carros;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class CarrosApplication {

    public static void main(String[] a) {
        SpringApplication.run(CarrosApplication.class, a);
    }
}
