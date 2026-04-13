package com.example.cxf_demo.webservice;

import com.example.cxf_demo.model.GetUserRequest;
import com.example.cxf_demo.model.GetUserResponse;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebResult;
import jakarta.jws.WebService;

@WebService(name = "UserService", targetNamespace = "http://example.com")
public interface UserService {
    @WebMethod(operationName = "getUser")
    @WebResult(name = "GetUserResponse")
    GetUserResponse getUser(@WebParam(name = "GetUserRequest") GetUserRequest request);
}
