package model;

import java.time.LocalDate;
import java.util.Objects;

/**
 * Representa uma Tarefa no sistema.
 * Segue o princípio da Entidade (Model).
 */
public class Tarefa {
    // Variável estática para garantir o autoincremento do ID.
    private static int nextId = 1;

    private final int id;
    private String titulo;
    private String descricao;
    private LocalDate dataConclusao;

    /**
     * Construtor para criar uma nova Tarefa com um ID autoincrementado.
     * @param titulo O título da tarefa.
     * @param descricao A descrição detalhada da tarefa.
     * @param dataConclusao A data alvo para a conclusão.
     */
    public Tarefa(String titulo, String descricao, LocalDate dataConclusao) {
        this.id = nextId++;
        this.titulo = titulo;
        this.descricao = descricao;
        this.dataConclusao = dataConclusao;
    }

    // --- Getters e Setters ---

    public int getId() {
        return id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public LocalDate getDataConclusao() {
        return dataConclusao;
    }

    public void setDataConclusao(LocalDate dataConclusao) {
        this.dataConclusao = dataConclusao;
    }

    // --- Métodos Utilitários ---

    /**
     * Sobrescreve o método toString para uma representação amigável no console.
     */
    @Override
    public String toString() {
        return String.format("ID: %d | Título: %s | Data de Conclusão: %s\n" +
                        "   Descrição: %s",
                id, titulo, dataConclusao, descricao);
    }

    /**
     * Sobrescreve equals e hashCode para permitir comparações baseadas no ID.
     */
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Tarefa tarefa = (Tarefa) o;
        return id == tarefa.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}