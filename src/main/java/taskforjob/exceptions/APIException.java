package taskforjob.exceptions;

import lombok.Getter;

/**
 * @author Abduhoshim
 * @since 24/11/2025
 */
@Getter
public class APIException extends RuntimeException {

    private static int status;

    public APIException(String message) {
        super(message);
        status = 400;
    }

    public APIException(String message,int status) {
        super(message);
        APIException.status = status;
    }
}
