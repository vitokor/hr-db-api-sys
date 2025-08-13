package es.soaint.sys.notification.exceptions;

import com.fasterxml.jackson.annotation.JsonInclude;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 * Respuesta de error basada en https://tools.ietf.org/html/rfc7807.
 */
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@JsonInclude(JsonInclude.Include.NON_NULL)
public class ErrorResponse {

    /**
     * URI identifier that categorizes the error
     */
    private String type;

    /**
     * Brief human-readable message about the error
     */
    private String title;

    /**
     * HTTP response code (optional)
     */
    private int status;

    /**
     * Human-readable explanation of the error
     */
    private String detail;

    /**
     * URI that identifies the specific occurrence of the error
     */
    private String instance;

    /** Cause (optional) */
    //private ErrorResponse cause;

}
