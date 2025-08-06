package edu.ifma.dcomp.lpweb.futmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.Size;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "estadios") // Nome da tabela no plural
public class Estadio {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome do estádio é obrigatório.")
    @Size(max = 255, message = "O nome do estádio deve ter no máximo 255 caracteres.")
    @Column(nullable = false, length = 255)
    private String nome;

    @NotBlank(message = "A cidade do estádio é obrigatória.")
    @Size(max = 100, message = "A cidade deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String cidade;

    @NotBlank(message = "O estado do estádio é obrigatório.")
    @Size(max = 2, message = "O estado deve ter 2 caracteres (UF).")
    @Column(nullable = false, length = 2)
    private String estado;

    @NotNull(message = "A capacidade do estádio é obrigatória.")
    @Min(value = 100, message = "A capacidade mínima do estádio é 100.")
    @Column(nullable = false)
    private Integer capacidade;

    // Relacionamento One-to-Many com Times (um estádio pode ser a casa de muitos times)
    @OneToMany(mappedBy = "estadio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Time> times = new HashSet<>(); // <-- CORRIGIDO: Removido 'public using'

    // Relacionamento One-to-Many com Partidas (um estádio pode sediar muitas partidas)
    @OneToMany(mappedBy = "estadio", cascade = CascadeType.ALL, orphanRemoval = true, fetch = FetchType.LAZY)
    private Set<Partida> partidas = new HashSet<>();

    public Estadio() {
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public Integer getCapacidade() {
        return capacidade;
    }

    public Set<Time> getTimes() {
        return times;
    }

    public Set<Partida> getPartidas() {
        return partidas;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setCapacidade(Integer capacidade) {
        this.capacidade = capacidade;
    }

    public void setTimes(Set<Time> times) {
        this.times = times;
    }

    // CORRIGIDO: Setter para partidas não deve ter 'return'
    public void setPartidas(Set<Partida> partidas) {
        this.partidas = partidas; // <-- CORRIGIDO: Atribuição correta
    }

    // Métodos equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estadio estadio = (Estadio) o;
        return Objects.equals(id, estadio.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Estadio{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", cidade='" + cidade + '\'' +
                ", estado='" + estado + '\'' +
                ", capacidade=" + capacidade +
                '}';
    }
}