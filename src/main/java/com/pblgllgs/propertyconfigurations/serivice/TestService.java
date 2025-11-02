package com.pblgllgs.propertyconfigurations.serivice;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.context.annotation.Configuration;
import org.springframework.stereotype.Service;

@Service
@Configuration
@ConfigurationProperties(prefix = "app.secrets")
@Data
public class TestService {

    String secret;

    public String fetchSecret(){
        return secret;
    }

}
