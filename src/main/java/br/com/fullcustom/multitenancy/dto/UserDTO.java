package br.com.fullcustom.multitenancy.dto;

import java.io.Serializable;

import br.com.fullcustom.multitenancy.domain.User;

public record UserDTO(String id, String name, String email) implements Serializable {
    private static final long serialVersionUID = 1L;

    public UserDTO(User obj) {
        this(obj.getId(), obj.getName(), obj.getEmail());
    }
}
