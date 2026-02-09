package com.ruoyi.pay.airwallex.client.exception;

import lombok.Getter;

@Getter
public class AirwallexApiException extends RuntimeException {
    private final int statusCode;
    private final String errorCode;
    private final String errorDetails;

    public AirwallexApiException(int statusCode, String errorCode, String errorDetails, String message) {
        super(message);
        this.statusCode = statusCode;
        this.errorCode = errorCode;
        this.errorDetails = errorDetails;
    }

    public AirwallexApiException(String message, Throwable cause) {
        super(message, cause);
        this.statusCode = -1; // Default for unknown status code
        this.errorCode = "UNKNOWN_ERROR";
        this.errorDetails = "";
    }

    @Override
    public String toString() {
        return "AirwallexApiException{" +
               "statusCode=" + statusCode +
               ", errorCode='" + errorCode + '\'' +
               ", errorDetails='" + errorDetails + '\'' +
               ", message='" + getMessage() + '\'' +
               '}';
    }
}

