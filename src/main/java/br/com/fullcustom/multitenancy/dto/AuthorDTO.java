package br.com.fullcustom.multitenancy.dto;

import java.io.Serializable;

import br.com.fullcustom.multitenancy.domain.User;

public record AuthorDTO(String id, String name) implements Serializable {
    private static final long serialVersionUID = 1L;

    public AuthorDTO(User obj) {
        this(obj.getId(), obj.getName());
    }
}
