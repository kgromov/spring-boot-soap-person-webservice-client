# Spring Boot SOAP Person Web Service Client

A Spring Boot application that demonstrates how to consume a SOAP web service for managing person records.

## Features

- Create, read, update, and delete person records via SOAP
- Auto-generated Java classes from WSDL
- Configurable service endpoint through properties
- Logging of SOAP requests and responses

## Prerequisites

- Java 21 or later
- Maven 3.6.3 or later
- Access to the target SOAP web service

## Configuration

Update `application.properties` with your SOAP service details:

```properties
web.settings.server-url
web.settings.namespace-url
```

## Building and Running

```bash
mvn clean package
java -jar target/spring-boot-soap-person-webservice-client-0.0.1-SNAPSHOT.jar
```

## Project Structure

- `PersonServiceClient.java` - Main SOAP client implementation
- `ClientConfig.java` - Web service client configuration
- `WebServiceProperties.java` - Configuration properties
- Auto-generated SOAP client classes in `org.kgromov.person.client`

