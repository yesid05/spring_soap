package co.java.soap.webservice.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import co.java.soap.Country;
import co.java.soap.Currency;
import co.java.soap.GetCountryRequest;
import co.java.soap.GetCountryResponse;

@Endpoint
public class CountryWS {

    @PayloadRoot(namespace = "http://java.co/soap", localPart = "getCountryRequest")
    @ResponsePayload
    public GetCountryResponse getCountryResponse(@RequestPayload GetCountryRequest getCountryRequest){

        GetCountryResponse getCountryResponse = new GetCountryResponse();
        
        Country country = new Country();
        country.setName("Colombia");
        country.setPopulation(50000000);
        country.setCapital("Bogotá");
        country.setCurrency(Currency.COP);

        getCountryResponse.setCountry(country);

        return getCountryResponse;

    }

}
