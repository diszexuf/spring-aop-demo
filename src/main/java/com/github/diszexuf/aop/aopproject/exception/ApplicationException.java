package com.github.diszexuf.aop.aopproject.exception;

import com.github.diszexuf.aop.aopproject.annotation.Throw;

@Throw
public class ApplicationException extends RuntimeException {

    public ApplicationException() {
    }

    public ApplicationException(String message) {
        super(message);
    }

    public ApplicationException(Throwable cause) {
        super(cause);
    }
}
