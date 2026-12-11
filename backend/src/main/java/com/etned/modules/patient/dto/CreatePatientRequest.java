
package com.etned.modules.patient.dto;

import com.etned.common.validation.CpfValidator;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Size;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
@NoArgsConstructor
public class CreatePatientRequest {

    @NotBlank(message = "CPF é obrigatório.")
    @Size(min = 11, max = 14, message = "CPF deve conter 11 dígitos.")
    private String cpf;

    @NotBlank(message = "Nome completo é obrigatório.")
    @Size(max = 150, message = "Nome deve ter no máximo 150 caracteres.")
    private String fullName;

    @NotNull(message = "Data de nascimento é obrigatória.")
    @Past(message = "Data de nascimento deve estar no passado.")
    private LocalDate birthDate;

    @NotBlank(message = "Sexo é obrigatório.")
    private String sex;

    @NotBlank(message = "Telefone é obrigatório.")
    @Size(max = 20, message = "Telefone deve ter no máximo 20 caracteres.")
    private String phone;

    @Email(message = "E-mail inválido.")
    @Size(max = 255)
    private String email;

    @NotBlank(message = "Endereço é obrigatório.")
    @Size(max = 255)
    private String address;

    @jakarta.validation.constraints.AssertTrue(message = "CPF inválido.")
    public boolean isCpfValid() {
        return CpfValidator.isValid(cpf);
    }
}
