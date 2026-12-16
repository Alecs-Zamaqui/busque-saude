package br.edu.buscasaude.model;

import java.time.LocalDateTime;

public class Hospital
{
    private Long id;
    private String nome;
    private String tipo;
    private String endereco;
    private String telefone;
    private Integer tempoEsperaMinutos;
    // Campos de controle interno: NAO aparecem nos DTOs
    private Boolean ativo = true;
    private LocalDateTime ultimaAtualizacao = LocalDateTime.now();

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
    public Boolean getAtivo() { return ativo; }
    public void setAtivo(Boolean ativo) { this.ativo = ativo; }
    public LocalDateTime getUltimaAtualizacao() { return ultimaAtualizacao; }
    public void setUltimaAtualizacao(LocalDateTime d) { this.ultimaAtualizacao = d; }
}
