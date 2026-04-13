package com.example.cxf_demo.route.processor;

import com.example.cxf_demo.config.MyConstant;
import com.example.cxf_demo.model.GeneralClass;
import com.example.cxf_demo.model.SendRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

@Component("sendMessageProcessor")
public class SendMessageProcessor implements Processor {

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    public SendMessageProcessor(JmsTemplate jmsTemplate, ObjectMapper objectMapper) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void process(Exchange exchange) throws Exception {
        SendRequest request = exchange.getIn().getBody(SendRequest.class);

        GeneralClass message = new GeneralClass(request.getId(), request.getName(),
                request.getName()+ "@example.com");

        String stringMessage = objectMapper.writeValueAsString(message);

        jmsTemplate.convertAndSend(MyConstant.QUEUE_NAME, stringMessage);

        // Устанавливаем HTTP 200
        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 200);
    }
}
