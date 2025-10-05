package org.kgromov;

import org.kgromov.person.client.GetPersonResponse;
import org.kgromov.person.client.DeletePersonResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.ApplicationRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class SpringBootSoapPersonWebserviceClientApplication {
    private static final Logger log = LoggerFactory.getLogger(SpringBootSoapPersonWebserviceClientApplication.class);

    public static void main(String[] args) {
        SpringApplication.run(SpringBootSoapPersonWebserviceClientApplication.class, args);
    }

    @Bean
    ApplicationRunner clientRunner(PersonServiceClient client) {
        return args -> {
            GetPersonResponse response = client.getPerson(1);
            log.info("response: {}", PersonUtils.personToString(response.getPerson()));

            DeletePersonResponse deletePersonResponse = client.deletePerson(1);
            log.info("deletePersonResponse: {}", deletePersonResponse.isSuccess());

            GetPersonResponse response2 = client.getPerson(1);
            log.info("response: {}", PersonUtils.personToString(response2.getPerson()));
        };
    }

}
