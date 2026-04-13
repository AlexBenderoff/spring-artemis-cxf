package com.example.cxf_demo.route.processor;

import com.example.cxf_demo.config.MyConstant;
import com.example.cxf_demo.model.GeneralClass;
import com.example.cxf_demo.model.GetRequest;
import com.example.cxf_demo.model.GetResponse;
import com.example.cxf_demo.model.SendRequest;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.camel.Exchange;
import org.apache.camel.Processor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

import static com.example.cxf_demo.config.MyConstant.QUEUE_NAME;

@Component("getMessagesProcessor")
public class GetMessagesProcessor implements Processor {
    private static final Logger log = LoggerFactory.getLogger(GetMessagesProcessor.class);

    private final JmsTemplate jmsTemplate;
    private final ObjectMapper objectMapper;

    public GetMessagesProcessor(JmsTemplate jmsTemplate, ObjectMapper objectMapper) {
        this.jmsTemplate = jmsTemplate;
        this.objectMapper = objectMapper;
    }

    @Override
    public void process(Exchange exchange) throws Exception {
        GetRequest request = exchange.getIn().getBody(GetRequest.class);
        log.info("got request with count = {}", request.getCount());

        List<GetResponse> resultList = new ArrayList<>();
        int cnt = 0;
        try {
            cnt = Integer.parseInt(request.getCount());
            if (cnt > 10) {
                cnt = 10;
            }
        } catch (NumberFormatException e) {
            cnt = 1;
        }

        String message = null;
        for (int i = 0; i < cnt; i++) {
            // Пытаемся считать одно сообщение
            message = (String) jmsTemplate.receiveAndConvert(QUEUE_NAME);
            log.info("read message: {}", message);

            if (message != null) {
                // reslutList.add(objectMapper.readValue(message, TestClass.class));
                GeneralClass generalClass = objectMapper.readValue(message, GeneralClass.class);
                GetResponse response = new GetResponse();
                response.setId(generalClass.getId());
                response.setName(generalClass.getName());
                response.setEmail(generalClass.getEmail());

                log.info("add to List read message");
                resultList.add(response);
            } else {
                // Если сообщений больше нет — выходим из цикла
                break;
            }
        }

        // Устанавливаем HTTP 200
        exchange.getIn().setHeader(Exchange.HTTP_RESPONSE_CODE, 200);
        log.info("added http code = 200");
        org.apache.cxf.message.MessageContentsList wrapper =
                new org.apache.cxf.message.MessageContentsList();

        wrapper.add(resultList);
        exchange.getIn().setBody(wrapper);
    }
}
