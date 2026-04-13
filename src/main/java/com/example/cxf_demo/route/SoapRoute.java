package com.example.cxf_demo.route;

import com.example.cxf_demo.model.GetUserRequest;
import com.example.cxf_demo.model.GetUserResponse;
import org.apache.camel.LoggingLevel;
import org.apache.camel.builder.RouteBuilder;
import org.springframework.stereotype.Component;

@Component
public class SoapRoute extends RouteBuilder {

    @Override
    public void configure() {
        // Слушаем входящие SOAP-запросы через наш бин
        from("cxf:bean:userServiceEndpoint")
                .log(LoggingLevel.INFO, "${body}")
                .log(LoggingLevel.INFO, "${headers}")
                .process(exchange -> {
                    // Получаем входящий объект запроса
                    GetUserRequest request = exchange.getIn().getBody(GetUserRequest.class);

                    // Формируем ответ программно
                    GetUserResponse response = new GetUserResponse();
                    response.setName(request.getName());
                    response.setEmail(request.getName() + "@example.com");

                    // Кладем ответ обратно в Body
                    exchange.getIn().setBody(response);
                });
    }
}
