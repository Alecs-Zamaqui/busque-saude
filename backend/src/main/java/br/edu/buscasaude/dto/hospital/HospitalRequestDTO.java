package br.edu.buscasaude.dto.hospital;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public class HospitalRequestDTO
{
    @NotBlank(message = "O nome do hospital é obrigatório.")
    @Size(min = 3, max = 255, message = "O nome deve possuir entre 3 e 255 caracteres.")
    private String nome;

    @NotBlank(message = "O tipo é obrigatório (ex.: Público ou Privado).")
    private String tipo;

    @NotBlank(message = "O endereço é obrigatório.")
    @Size(max = 500, message = "O endereço deve possuir no máximo 500 caracteres.")
    private String endereco;

    @Size(max = 20, message = "O telefone deve possuir no máximo 20 caracteres.")
    private String telefone;

    @NotNull(message = "O tempo de espera é obrigatório.")
    @Min(value = 0, message = "O tempo de espera não pode ser negativo.")
    @Max(value = 600, message = "O tempo de espera deve ser de no máximo 600 minutos.")
    private Integer tempoEsperaMinutos;

    public String getNome() { return nome; }
    public void setNome(String nome) { this.nome = nome; }
    public String getTipo() { return tipo; }
    public void setTipo(String tipo) { this.tipo = tipo; }
    public String getEndereco() { return endereco; }
    public void setEndereco(String endereco) { this.endereco = endereco; }
    public String getTelefone() { return telefone; }
    public void setTelefone(String telefone) { this.telefone = telefone; }
    public Integer getTempoEsperaMinutos() { return tempoEsperaMinutos; }
    public void setTempoEsperaMinutos(Integer t) { this.tempoEsperaMinutos = t; }
}
