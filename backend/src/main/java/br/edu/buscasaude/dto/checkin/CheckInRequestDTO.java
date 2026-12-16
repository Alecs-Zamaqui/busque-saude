package br.edu.buscasaude.dto.checkin;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

public class CheckInRequestDTO
{
    @NotNull(message = "O hospital é obrigatório.")
    @Positive(message = "O id do hospital deve ser maior que zero.")
    private Long hospitalId;

    @NotBlank(message = "O nome é obrigatório.")
    @Size(min = 3, max = 100, message = "O nome deve possuir entre 3 e 100 caracteres.")
    private String nome;

    // Opcional: @Email aceita null, mas rejeita formato inválido
    @Email(message = "Informe um e-mail válido.")
    private String email;

    @Size(max = 20, message = "O telefone deve possuir no máximo 20 caracteres.")
    private String telefone;

    public Long getHospitalId() { return hospitalId; }
    public void setHospitalId(Long hospitalId) { this.hospitalId = hospitalId; }
    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
}
