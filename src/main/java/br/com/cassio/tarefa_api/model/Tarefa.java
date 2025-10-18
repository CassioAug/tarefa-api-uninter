package br.com.cassio.tarefa_api.model;

import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // Classe: Tabela no banco de dados
public class Tarefa {

    @Id // Definindo a chave primária
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Gerando o ID automaticamente
    private Long id;

    private String nome;
    private LocalDate dataEntrega;
    private String responsavel;

    // --- Construtores, Getters e Setters ---
    // Construtor vazio
    public Tarefa() {
    }

    // Getters e Setters (para o Spring acessar os campos)
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public LocalDate getDataEntrega() {
        return dataEntrega;
    }

    public void setDataEntrega(LocalDate dataEntrega) {
        this.dataEntrega = dataEntrega;
    }

    public String getResponsavel() {
        return responsavel;
    }

    public void setResponsavel(String responsavel) {
        this.responsavel = responsavel;
    }
}