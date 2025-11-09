package co.java.soap.client.bo;

import org.springframework.ws.client.core.support.WebServiceGatewaySupport;

import co.java.soap.GetCountryRequest;
import co.java.soap.GetCountryResponse;

public class Country extends WebServiceGatewaySupport{

    public GetCountryResponse getCountryResponse(String country){

        GetCountryRequest getCountryRequest = new GetCountryRequest();
        getCountryRequest.setName(country);

        GetCountryResponse getCountryResponse = (GetCountryResponse)this
            .getWebServiceTemplate()
            .marshalSendAndReceive("http://localhost:8080/ws/countries",getCountryRequest);

        return getCountryResponse;

    }

}
