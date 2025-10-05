package org.kgromov;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.ws.client.core.support.WebServiceGatewaySupport;
import org.springframework.ws.soap.client.core.SoapActionCallback;
import org.kgromov.person.client.GetPersonRequest;
import org.kgromov.person.client.GetPersonResponse;
import org.kgromov.person.client.CreatePersonRequest;
import org.kgromov.person.client.CreatePersonResponse;
import org.kgromov.person.client.UpdatePersonRequest;
import org.kgromov.person.client.UpdatePersonResponse;
import org.kgromov.person.client.DeletePersonRequest;
import org.kgromov.person.client.DeletePersonResponse;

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

        log.debug("Getting person {}", personId);
        return this.getResponse(request, "GetPersonRequest");
    }

    public CreatePersonResponse createPerson(CreatePersonRequest request) {
        log.debug("Creating person {}", request);
        return this.getResponse(request, "CreatePersonRequest");
    }

    public UpdatePersonResponse updatePerson(UpdatePersonRequest request) {
        log.debug("Updating person {}", request);
        return this.getResponse(request, "UpdatePersonRequest");
    }

    public DeletePersonResponse deletePerson(int personId) {
        DeletePersonRequest request = new DeletePersonRequest();
        request.setId(personId);

        log.debug("Deleting person {}", personId);
        return this.getResponse(request, "DeletePersonRequest");
    }

    @SuppressWarnings("unchecked")
    private <Res, Req> Res getResponse(Req request, String action) {
        return (Res) getWebServiceTemplate()
                .marshalSendAndReceive(
                        serviceProperties.serverUrl(),
                        request,
                        new SoapActionCallback(serviceProperties.namespaceUrl() + action)
                );
    }
}
