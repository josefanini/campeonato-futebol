package edu.ifma.dcomp.lpweb.futmanager.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;

import java.io.Serializable;
import java.util.Objects;

@Entity
@Table(name = "resultados") // Mapeia para a tabela 'resultados' (plural)
public class Resultado implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // Relacionamento OneToOne com Partida
    // Esta é a "owning side" do relacionamento.
    @OneToOne
    @JoinColumn(name = "partida_id", unique = true, nullable = false) // Garante unicidade e não-nulidade
    private Partida partida;

    @Column(name = "num_gols_mandante", nullable = false)
    private Integer numGolsMandante;

    @Column(name = "num_gols_visitante", nullable = false)
    private Integer numGolsVisitante;

    // Construtor padrão (necessário para JPA)
    public Resultado() {
    }

    // Construtor com campos
    public Resultado(Integer id, Partida partida, Integer numGolsMandante, Integer numGolsVisitante) {
        this.id = id;
        this.partida = partida;
        this.numGolsMandante = numGolsMandante;
        this.numGolsVisitante = numGolsVisitante;
    }

    // --- Getters e Setters ---
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public Partida getPartida() {
        return partida;
    }

    // Importante: Ao setar a partida, garantimos que o outro lado do OneToOne também seja atualizado.
    public void setPartida(Partida partida) {
        // Se já houver uma partida associada e for diferente da nova, desvincula a antiga
        if (this.partida != null && !Objects.equals(this.partida, partida)) {
            this.partida.setResultado(null);
        }
        this.partida = partida;
        // Se a nova partida não for nula e ainda não tiver este resultado associado, vincula
        if (partida != null && !Objects.equals(partida.getResultado(), this)) {
            partida.setResultado(this);
        }
    }

    public Integer getNumGolsMandante() {
        return numGolsMandante;
    }

    public void setNumGolsMandante(Integer numGolsMandante) {
        this.numGolsMandante = numGolsMandante;
    }

    public Integer getNumGolsVisitante() {
        return numGolsVisitante;
    }

    public void setNumGolsVisitante(Integer numGolsVisitante) {
        this.numGolsVisitante = numGolsVisitante;
    }

    // --- Métodos equals e hashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Resultado resultado = (Resultado) o;
        return Objects.equals(id, resultado.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // --- Método toString ---
    @Override
    public String toString() {
        return "Resultado{" +
                "id=" + id +
                ", partidaId=" + (partida != null ? partida.getId() : "null") +
                ", numGolsMandante=" + numGolsMandante +
                ", numGolsVisitante=" + numGolsVisitante +
                '}';
    }
}