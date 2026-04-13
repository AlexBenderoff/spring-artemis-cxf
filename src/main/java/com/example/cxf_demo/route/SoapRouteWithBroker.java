package com.example.cxf_demo.route;

import com.example.cxf_demo.model.GetUserRequest;
import com.example.cxf_demo.model.GetUserResponse;
import org.apache.camel.Exchange;
import org.apache.camel.ExchangePattern;
import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class SoapRouteWithBroker extends RouteBuilder {

    @Override
    public void configure() {
        // Слушаем входящие SOAP-запросы через наш бин
        from("cxf:bean:wsServiceEndpoint")
                .log(LoggingLevel.INFO, "${body}")
                .log(LoggingLevel.INFO, "${headers}")
                .choice()
                .when(header("operationName").isEqualTo("sendMessage"))
                    //.setExchangePattern(ExchangePattern.InOnly)
                    .process("sendMessageProcessor")
                .when(header("operationName").isEqualTo("getMessages"))
                    .process("getMessagesProcessor")
                .otherwise()
                    .log("Unknown operation ${header.operationName}")
                    .setHeader(Exchange.HTTP_RESPONSE_CODE, constant(500))
                .end();
    }
}
