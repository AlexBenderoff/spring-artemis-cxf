package com.example.cxf_demo.webservice;

import com.example.cxf_demo.model.GetRequest;
import com.example.cxf_demo.model.GetResponse;
import com.example.cxf_demo.model.SendRequest;
import jakarta.jws.*;

import java.util.List;

@WebService(name = "MyWebService", targetNamespace = "http://example.ras.ru")
public interface WsService {

    @WebMethod(operationName = "sendMessage")
    void sendMessageToBroker(@WebParam(name = "SendRequest") SendRequest sendRequest);

    @WebMethod(operationName = "getMessages")
    @WebResult(name = "GetResponse")
    List<GetResponse> getMessages(@WebParam(name = "GetRequest")GetRequest getRequest);
}
