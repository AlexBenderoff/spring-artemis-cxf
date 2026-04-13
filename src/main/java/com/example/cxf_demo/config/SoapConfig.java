package com.example.cxf_demo.config;

import com.example.cxf_demo.webservice.UserService;
import com.example.cxf_demo.webservice.WsService;
import org.apache.camel.component.cxf.common.DataFormat;
import org.apache.camel.component.cxf.jaxws.CxfEndpoint;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class SoapConfig {

    @Bean
    public CxfEndpoint userServiceEndpoint() {
        CxfEndpoint cxfEndpoint = new CxfEndpoint();
        cxfEndpoint.setServiceClass(UserService.class);
        cxfEndpoint.setDataFormat(DataFormat.POJO);
        cxfEndpoint.setAddress("/userService"); // Путь будет /services/userService
        return cxfEndpoint;
    }

    @Bean
    public CxfEndpoint wsServiceEndpoint() {
        CxfEndpoint cxfEndpoint = new CxfEndpoint();
        cxfEndpoint.setServiceClass(WsService.class);
        cxfEndpoint.setDataFormat(DataFormat.POJO);
        cxfEndpoint.setAddress("/wsService"); // Путь будет /services/wsService
        cxfEndpoint.setSynchronous(true);
        return cxfEndpoint;
    }
}