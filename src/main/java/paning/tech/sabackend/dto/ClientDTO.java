package paning.tech.sabackend.dto;

import jakarta.persistence.Column;

public record ClientDTO(
        Integer id,
        String email,
        String telephone
) {
}
