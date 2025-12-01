package br.com.fullcustom.multitenancy.resources.exceptions;

import java.io.Serializable;

public record StandardError(Long timestamp, Integer status, String error, String message, String path) implements Serializable {
    private static final long serialVersionUID = 1L;

    public StandardError() {
        this(null, null, null, null, null);
    }
}
