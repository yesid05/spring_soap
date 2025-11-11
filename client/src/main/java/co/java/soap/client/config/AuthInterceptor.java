package co.java.soap.client.config;

import org.springframework.ws.client.WebServiceClientException;
import org.springframework.ws.client.support.interceptor.ClientInterceptorAdapter;
import org.springframework.ws.context.MessageContext;
import org.springframework.ws.soap.saaj.SaajSoapMessage;

import jakarta.xml.soap.Name;
import jakarta.xml.soap.SOAPEnvelope;
import jakarta.xml.soap.SOAPException;
import jakarta.xml.soap.SOAPHeader;
import jakarta.xml.soap.SOAPHeaderElement;
import jakarta.xml.soap.SOAPMessage;

public class AuthInterceptor extends ClientInterceptorAdapter{

    
    @Override
    public boolean handleRequest(MessageContext messageContext) throws WebServiceClientException {
        
        try {

            final SaajSoapMessage saajSoapMessage = (SaajSoapMessage)messageContext.getRequest();
            final SOAPMessage soapMessage = saajSoapMessage.getSaajMessage();
            final SOAPEnvelope soapEnvelope = soapMessage.getSOAPPart().getEnvelope();

            SOAPHeader soapHeader = soapMessage.getSOAPHeader();

            if(soapHeader == null)
                soapHeader = soapEnvelope.addHeader();

            Name nameHeader = soapEnvelope.createName("Authorization","auth","http://java.co/security");
            SOAPHeaderElement soapHeaderElement = soapHeader.addHeaderElement(nameHeader);

            soapHeaderElement.setTextContent("token");

            return true;
        } catch (SOAPException e) {
            return false;
        }

    }

}
