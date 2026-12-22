package com.example.soap.ws;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;
import org.springframework.stereotype.Service;
import org.springframework.ws.client.core.WebServiceTemplate;

import com.example.soap.ws.stub.Acknowledgement;
import com.example.soap.ws.stub.CustomerRequest;

@Service
public class SoapClient {

	@Autowired
	private Jaxb2Marshaller marshaller;

	private WebServiceTemplate template;

	public Acknowledgement getLoanStatus(CustomerRequest request) {
		template = new WebServiceTemplate(marshaller);
		// Service SOAP du TP precedent (port 8090 sur ce poste, 8080 etant occupe)
		Acknowledgement acknowledgement = (Acknowledgement) template.marshalSendAndReceive("http://localhost:8090/ws",
				request);
		return acknowledgement;
	}
}
