package org.kgromov;

import org.springframework.boot.context.properties.ConfigurationProperties;

@ConfigurationProperties(prefix = "web.settings")
public record WebServiceProperties(String serverUrl, String namespaceUrl) {
}
