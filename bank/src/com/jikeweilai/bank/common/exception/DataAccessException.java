package com.jikeweilai.bank.common.exception;

public class DataAccessException extends RuntimeException {
    //自定义异常中我想给每个异常添加一个错误代码。
    private String errorCode;

    public DataAccessException() {
        super();
    }
    //只有一个异常消息的构造方法
    public DataAccessException(String message) {
        super(message);
    }
    //既有异常描述的消息，又有原始异常对象。
    public DataAccessException(String message, Throwable cause) {
        super(message,cause);
    }
    //既包括错误代码，有包括异常的描述信息
    public DataAccessException(String errorCode, String message) {
        super(message);
        this.errorCode = errorCode;
    }
    //既有错误代码，又有异常描述信息，又包含原始异常。
    public DataAccessException(String errorCode, String message, Throwable cause) {
        super(message,cause);
        this.errorCode = errorCode;
    }


}
