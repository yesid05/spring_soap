package co.java.soap.client.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.ws.client.support.interceptor.ClientInterceptor;

import co.java.soap.client.bo.Country;

@Configuration
public class Config {

    @Bean
    public Jaxb2Marshaller jaxb2Marshaller(){
        
        Jaxb2Marshaller jaxb2Marshaller = new Jaxb2Marshaller();
        jaxb2Marshaller.setContextPath("co.java.soap");

        return jaxb2Marshaller;

    }

    @Bean
    public Country country(Jaxb2Marshaller jaxb2Marshaller){

        Country country = new Country();
        country.setDefaultUri("http://localhost:8080/ws");
        country.setMarshaller(jaxb2Marshaller);
        country.setUnmarshaller(jaxb2Marshaller);
        country.setInterceptors(new ClientInterceptor[]{new AuthInterceptor()});

        return country;
    }

}
