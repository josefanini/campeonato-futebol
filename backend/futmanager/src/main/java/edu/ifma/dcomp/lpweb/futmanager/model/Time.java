package edu.ifma.dcomp.lpweb.futmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.time.LocalDate;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@JsonIgnoreProperties({"jogadores", "campeonatos"})
@Table(name = "times") // Mapeia a classe para a tabela 'times' (plural) no banco de dados
public class Time {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome do time é obrigatório.")
    @Size(max = 100, message = "O nome do time deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String nome;

    @NotBlank(message = "A abreviação do time é obrigatória.")
    @Size(min = 2, max = 5, message = "A abreviação deve ter entre 2 e 5 caracteres.")
    @Column(nullable = false, unique = true, length = 5)
    private String abreviacao;

    @NotNull(message = "A data de fundação é obrigatória.")
    @Column(nullable = false)
    private LocalDate fundacao;

    @NotBlank(message = "A cidade do time é obrigatória.")
    @Size(max = 100, message = "A cidade deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String cidade;

    @NotBlank(message = "O estado do time é obrigatório.")
    @Size(max = 2, message = "O estado deve ter 2 caracteres (UF).")
    @Column(nullable = false, length = 2)
    private String estado;

    // Relacionamento Many-to-One com Estadio (estádio sede)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "estadio_id") // <-- CORRIGIDO AQUI: Para 'estadio_id'
    private Estadio estadio;

    // Relacionamento Many-to-Many com Campeonato
    @ManyToMany(mappedBy = "times")
    private Set<Campeonato> campeonatos = new HashSet<>();

    // Relacionamento One-to-Many com Jogador
    @OneToMany(mappedBy = "time", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Jogador> jogadores = new HashSet<>();

    // Relacionamento One-to-Many com Partida (como mandante)
    @OneToMany(mappedBy = "timeMandante", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Partida> partidasMandante = new HashSet<>();

    // Relacionamento One-to-Many com Partida (como visitante)
    @OneToMany(mappedBy = "timeVisitante", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Partida> partidasVisitante = new HashSet<>();


    // Construtores
    public Time() {}

    public Time(Integer id, String nome, String abreviacao, LocalDate fundacao,
                String cidade, String estado, Estadio estadio) {
        this.id = id;
        this.nome = nome;
        this.abreviacao = abreviacao;
        this.fundacao = fundacao;
        this.cidade = cidade;
        this.estado = estado;
        this.estadio = estadio;
    }

    // Getters
    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getAbreviacao() {
        return abreviacao;
    }

    public LocalDate getFundacao() {
        return fundacao;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEstado() {
        return estado;
    }

    public Estadio getEstadio() {
        return estadio;
    }

    public Set<Campeonato> getCampeonatos() {
        return campeonatos;
    }

    public Set<Jogador> getJogadores() {
        return jogadores;
    }

    public Set<Partida> getPartidasMandante() {
        return partidasMandante;
    }

    public Set<Partida> getPartidasVisitante() {
        return partidasVisitante;
    }


    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setAbreviacao(String abreviacao) {
        this.abreviacao = abreviacao;
    }

    public void setFundacao(LocalDate fundacao) {
        this.fundacao = fundacao;
    }

    public void setCidade(String cidade) {
        this.cidade = cidade;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }

    public void setEstadio(Estadio estadio) {
        this.estadio = estadio;
    }

    public void setCampeonatos(Set<Campeonato> campeonatos) {
        this.campeonatos = campeonatos;
    }

    public void setJogadores(Set<Jogador> jogadores) {
        this.jogadores = jogadores;
    }

    public void setPartidasMandante(Set<Partida> partidasMandante) {
        this.partidasMandante = partidasMandante;
    }

    public void setPartidasVisitante(Set<Partida> partidasVisitante) {
        this.partidasVisitante = partidasVisitante;
    }

    // Métodos equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Time time = (Time) o;
        return Objects.equals(id, time.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Time{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", abreviacao='" + abreviacao + '\'' +
                ", fundacao=" + fundacao +
                ", cidade='" + cidade + '\'' +
                ", estado='" + estado + '\'' +
                ", estadio=" + (estadio != null ? estadio.getNome() : "null") +
                '}';
    }
}