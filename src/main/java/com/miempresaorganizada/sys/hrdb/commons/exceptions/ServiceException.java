package es.soaint.sys.notification.exceptions;

import lombok.Getter;
import org.springframework.http.HttpStatus;

@Getter
public abstract class ServiceException extends Exception {

    private static final long serialVersionUID = 1L;

    private final HttpStatus status;

    private final String type;

    private final String title;

    protected static final HttpStatus DEFAULT_HTTP_STATUS = HttpStatus.INTERNAL_SERVER_ERROR;

    protected ServiceException(String type, String title) {
        this(DEFAULT_HTTP_STATUS, type, title, null, null);
    }

    protected ServiceException(HttpStatus status, String type, String title) {
        this(status, type, title, null, null);
    }

    protected ServiceException(String type, String title, String message) {
        this(DEFAULT_HTTP_STATUS, type, title, message, null);
    }

    protected ServiceException(HttpStatus status, String type, String title, String message) {
        this(status, type, title, message, null);
    }

    protected ServiceException(String type, String title, String message, Throwable cause) {
        this(DEFAULT_HTTP_STATUS, type, title, message, cause);
    }

    protected ServiceException(HttpStatus status, String type, String title, String message, Throwable cause) {
        super(message, cause);
        this.status = status;
        this.type = type;
        this.title = title;
    }

}
