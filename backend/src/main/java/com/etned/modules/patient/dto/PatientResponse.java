
package com.etned.modules.patient.dto;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

public record PatientResponse(
        UUID id,
        String cpf,
        String fullName,
        LocalDate birthDate,
        String sex,
        String phone,
        String email,
        String address,
        boolean active,
        LocalDateTime createdAt
) {
}
