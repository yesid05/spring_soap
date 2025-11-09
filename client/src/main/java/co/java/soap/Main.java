package co.java.soap;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

import co.java.soap.client.bo.Country;

@SpringBootApplication
public class Main {
    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }

    @Bean
    CommandLineRunner run(Country country){
        return (String[] args) -> {
            String aCountry = "Colombia";
            GetCountryResponse getCountryResponse = country.getCountryResponse(aCountry);
            System.out.println("Response "+getCountryResponse.country.getName());
        };
    }
}