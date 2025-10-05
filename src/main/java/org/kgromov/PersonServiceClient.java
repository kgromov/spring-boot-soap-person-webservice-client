package org.kgromov;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import org.kgromov.person.client.GetPersonRequest;
import org.kgromov.person.client.GetPersonResponse;

public class PersonServiceClient extends WebServiceGatewaySupport {
    private static final Logger log = LoggerFactory.getLogger(PersonServiceClient.class);
    // TODO: move to configuration properties
    private static final String WEB_SERVICE_SERVER_URL = "http://localhost:8080/ws/persons";
    private static final String NAMESPACE_URL = "http://example.com/personservice/";


    public GetPersonResponse getPerson(int personId) {
        GetPersonRequest request = new GetPersonRequest();
        request.setId(personId);

        log.debug("Requesting location for {}", personId);
        return (GetPersonResponse) getWebServiceTemplate()
                .marshalSendAndReceive(
                        WEB_SERVICE_SERVER_URL,
                        request,
                        new SoapActionCallback(NAMESPACE_URL + "GetCountryRequest")
                );
    }
}
