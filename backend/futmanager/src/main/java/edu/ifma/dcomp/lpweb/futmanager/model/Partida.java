package edu.ifma.dcomp.lpweb.futmanager.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

@Entity
@Table(name = "partidas") // Mapeia a classe para a tabela 'partidas' no banco de dados (PLURAL)
public class Partida implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    // A data não é uma entidade separada, é apenas um atributo da partida
    @Column(nullable = false) // Garante que a coluna 'data' não seja nula no BD
    private LocalDate data;

    @Column(nullable = false) // Garante que a coluna 'hora' não seja nula no BD
    private LocalTime hora;

    @ManyToOne // Muitas partidas podem ter o mesmo time como time da casa
    @JoinColumn(name = "time_mandante_id", nullable = false) // Nome da coluna de chave estrangeira (CORRIGIDO PARA MANDANTE e NOT NULL)
    private Time timeMandante; // Renomeado para timeMandante para clareza

    @ManyToOne // Muitas partidas podem ter o mesmo time como time visitante
    @JoinColumn(name = "time_visitante_id", nullable = false) // Nome da coluna de chave estrangeira (CORRIGIDO PARA VISITANTE e NOT NULL)
    private Time timeVisitante;

    @ManyToOne // Muitas partidas podem ser jogadas no mesmo estádio
    @JoinColumn(name = "estadio_id", nullable = false) // Nome da coluna de chave estrangeira (CORRIGIDO PARA NOT NULL)
    private Estadio estadio;

    @ManyToOne
    @JoinColumn(name = "campeonato_id", nullable = false) // Coluna FK na tabela 'partidas' que referencia a PK de 'campeonatos' (CORRIGIDO PARA NOT NULL)
    private Campeonato campeonato;

    // Relacionamento OneToOne com Resultado
    // mappedBy indica que a entidade "owner" do relacionamento é Resultado
    // CascadeType.ALL significa que operações de persistência (salvar, deletar) em Partida
    // serão propagadas para Resultado.
    @OneToOne(mappedBy = "partida", cascade = CascadeType.ALL, orphanRemoval = true)
    private Resultado resultado;

    // Construtor padrão (necessário para JPA)
    public Partida() {
    }

    // Construtor com campos (ajustado para incluir campeonato e renomear times)
    public Partida(Integer id, LocalDate data, LocalTime hora, Time timeMandante, Time timeVisitante, Estadio estadio, Campeonato campeonato, Resultado resultado) {
        this.id = id;
        this.data = data;
        this.hora = hora;
        this.timeMandante = timeMandante;
        this.timeVisitante = timeVisitante;
        this.estadio = estadio;
        this.campeonato = campeonato;
        this.resultado = resultado;
    }

    // --- Getters e Setters ---
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public LocalDate getData() {
        return data;
    }

    public void setData(LocalDate data) {
        this.data = data;
    }

    public LocalTime getHora() {
        return hora;
    }

    public void setHora(LocalTime hora) {
        this.hora = hora;
    }

    public Time getTimeMandante() { // Getters renomeados
        return timeMandante;
    }

    public void setTimeMandante(Time timeMandante) { // Setters renomeados
        this.timeMandante = timeMandante;
    }

    public Time getTimeVisitante() { // Getters renomeados
        return timeVisitante;
    }

    public void setTimeVisitante(Time timeVisitante) { // Setters renomeados
        this.timeVisitante = timeVisitante;
    }

    public Estadio getEstadio() {
        return estadio;
    }

    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }

    public Resultado getResultado() {
        return resultado;
    }

    public Campeonato getCampeonato() {
        return campeonato;
    }

    public void setCampeonato(Campeonato campeonato) {
        this.campeonato = campeonato;
    }

    // Ao definir o resultado, também garantimos que a partida seja definida no resultado
    // Isso é importante para o mapeamento bidirecional OneToOne
    public void setResultado(Resultado resultado) {
        if (this.resultado != null) {
            this.resultado.setPartida(null); // Desvincula o resultado antigo, se houver
        }
        this.resultado = resultado;
        if (resultado != null) {
            resultado.setPartida(this); // Vincula o novo resultado a esta partida
        }
    }

    // --- Métodos equals e hashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Partida partida = (Partida) o;
        return Objects.equals(id, partida.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // --- Método toString ---
    @Override
    public String toString() {
        return "Partida{" +
                "id=" + id +
                ", data=" + data +
                ", hora=" + hora +
                ", timeMandante=" + (timeMandante != null ? timeMandante.getAbreviacao() : "null") + // Renomeado
                ", timeVisitante=" + (timeVisitante != null ? timeVisitante.getAbreviacao() : "null") + // Renomeado
                ", estadio=" + (estadio != null ? estadio.getNome() : "null") +
                ", resultado=" + (resultado != null ? "tem resultado" : "null") +
                ", campeonato=" + (campeonato != null ? campeonato.getNome() : "null") +
                '}';
    }
}