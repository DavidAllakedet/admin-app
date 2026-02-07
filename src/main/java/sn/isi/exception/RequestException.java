package sn.isi.exception;

import org.springframework.http.HttpStatus;

public class RequestException extends RuntimeException {

    public RequestException(String message, HttpStatus conflict) {
        super(message);
    }

    public RequestException(String message, Throwable cause) {
        super(message, cause);
    }
}
