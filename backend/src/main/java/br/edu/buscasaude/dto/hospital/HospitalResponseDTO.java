package br.edu.buscasaude.dto.hospital;

public class HospitalResponseDTO
{
    private Long id;
    private String nome;
    private String tipo;
    private String endereco;
    private String telefone;
    private Integer tempoEsperaMinutos;
    private String nivelEspera; // CURTO, MODERADO ou LONGO

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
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
    public String getNivelEspera() { return nivelEspera; }
    public void setNivelEspera(String nivelEspera) { this.nivelEspera = nivelEspera; }
}
