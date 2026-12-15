package com.softwarewerke.odbr;

import lombok.Getter;
import lombok.Setter;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties("odbc")
@Getter
@Setter
public class OdbcConfig {

    private String dsn;
    private String user;
    private String pass;
}
