package main_account_service.service_one.utils;

import org.springframework.stereotype.Component;

@Component
public class ResponseFormat {
    private String msg;

    private int statusCode;

    public ResponseFormat(){}
    public ResponseFormat(String msg,int statusCode){
        this.msg=msg;
        this.statusCode=statusCode;
    }
    public String getMsg() {
        return msg;
    }
    public void setMsg(String msg) {
        this.msg = msg;
    }
    public int getStatusCode() {
        return statusCode;
    }
    public void setStatusCode(int statusCode) {
        this.statusCode = statusCode;
    }

}
