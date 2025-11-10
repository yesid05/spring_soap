package co.java.soap.webservice.config;

import java.util.Iterator;

import org.springframework.ws.context.MessageContext;
import org.springframework.ws.server.endpoint.interceptor.EndpointInterceptorAdapter;
import org.springframework.ws.soap.saaj.SaajSoapMessage;

import jakarta.xml.soap.Node;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPHeaderElement;
import jakarta.xml.soap.SOAPMessage;

public class HeaderInterceptor extends EndpointInterceptorAdapter{

    @Override
    public boolean handleRequest(MessageContext messageContext, Object endpoint) throws Exception {
        
        //Get the header and validate the token
        SOAPMessage soapMessage = ((SaajSoapMessage)messageContext.getRequest()).getSaajMessage();
        SOAPHeader soapHeader = soapMessage.getSOAPHeader();

        if(soapHeader == null)
            throw new RuntimeException("Missing SOAP header");
        
        Node nodeAuthorization = getNodeAuthorization(soapHeader.examineAllHeaderElements());

        if(nodeAuthorization == null)
            throw new RuntimeException("Missing Authorization header");

        String authorizationValue = nodeAuthorization.getValue();

        if(authorizationValue.equals("token") == false)
            throw new RuntimeException("Missing invalid token");

        return true;

    }

    private Node getNodeAuthorization(Iterator<SOAPHeaderElement> soapHeaderIterator){
        
        Node nodeAuthorization = null;

        while (soapHeaderIterator.hasNext()) {
            SOAPHeaderElement soapHeaderElement = soapHeaderIterator.next();
            if("Authorization".equals(soapHeaderElement.getLocalName()))
                nodeAuthorization = soapHeaderElement;
        }

        return nodeAuthorization;

    }

}
