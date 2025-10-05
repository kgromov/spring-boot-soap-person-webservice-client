package org.kgromov;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.context.properties.EnableConfigurationProperties;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.oxm.jaxb.Jaxb2Marshaller;

@EnableConfigurationProperties(WebServiceProperties.class)
@Configuration
public class ClientConfig {
    @Autowired
    private WebServiceProperties serviceProperties;

    @Bean
    public Jaxb2Marshaller marshaller() {
        Jaxb2Marshaller marshaller = new Jaxb2Marshaller();
        // this package must match the package in the <generatePackage> specified in jaxws-maven-plugin
        marshaller.setContextPath("org.kgromov.person.client");
        return marshaller;
    }

    // Seems can be inside PostConstruct
    @Bean
    public PersonServiceClient personClient(Jaxb2Marshaller marshaller) {
        var client = new PersonServiceClient(serviceProperties);
        client.setDefaultUri("http://localhost:8080/ws");
        client.setMarshaller(marshaller);
        client.setUnmarshaller(marshaller);
        return client;
    }
}
