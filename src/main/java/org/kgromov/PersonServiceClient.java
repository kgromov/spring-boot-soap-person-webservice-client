package org.kgromov;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import org.kgromov.person.client.GetPersonRequest;
import org.kgromov.person.client.GetPersonResponse;

public class PersonServiceClient extends WebServiceGatewaySupport {
    private static final Logger log = LoggerFactory.getLogger(PersonServiceClient.class);

    private final WebServiceProperties serviceProperties;

    public PersonServiceClient(WebServiceProperties serviceProperties) {
        super();
        this.serviceProperties = serviceProperties;
    }

    public GetPersonResponse getPerson(int personId) {
        GetPersonRequest request = new GetPersonRequest();
        request.setId(personId);

        log.debug("Requesting location for {}", personId);
        return (GetPersonResponse) getWebServiceTemplate()
                .marshalSendAndReceive(
                        serviceProperties.serverUrl(),
                        request,
                        new SoapActionCallback(serviceProperties.namespaceUrl() + "GetCountryRequest")
                );
    }
}
