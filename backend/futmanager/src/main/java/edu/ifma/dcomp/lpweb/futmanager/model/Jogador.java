package edu.ifma.dcomp.lpweb.futmanager.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.validation.constraints.DecimalMin;

import java.time.LocalDate;
import java.util.Objects;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

@Entity
@Table(name = "jogadores")
@JsonIgnoreProperties({"time"})
public class Jogador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @NotBlank(message = "O nome do jogador é obrigatório.")
    @Size(max = 255, message = "O nome do jogador deve ter no máximo 255 caracteres.")
    @Column(nullable = false, length = 255)
    private String nome;

    @NotBlank(message = "A posição do jogador é obrigatória.")
    @Size(max = 50, message = "A posição do jogador deve ter no máximo 50 caracteres.")
    @Column(nullable = false, length = 50)
    private String posicao;

    @NotNull(message = "A data de nascimento do jogador é obrigatória.")
    @Column(name = "data_nascimento", nullable = false)
    private LocalDate dataNascimento;

    @NotBlank(message = "A nacionalidade do jogador é obrigatória.")
    @Size(max = 100, message = "A nacionalidade deve ter no máximo 100 caracteres.")
    @Column(nullable = false, length = 100)
    private String nacionalidade;

    @NotBlank(message = "O gênero do jogador é obrigatório.") // <-- ADICIONADO
    @Size(max = 20, message = "O gênero deve ter no máximo 20 caracteres.")
    @Column(nullable = false, length = 20)
    private String genero;

    @NotNull(message = "A altura do jogador é obrigatória.") // <-- ADICIONADO
    @DecimalMin(value = "0.50", message = "A altura mínima é 0.50 metros.")
    @Column(nullable = false) // Ex: 1.78 (3 dígitos no total, 2 depois da vírgula)
    private Double altura;


    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "time_id") // Nome da coluna de chave estrangeira
    private Time time;


    public Jogador() {}

    // Construtor completo (se você estiver usando um)
    public Jogador(Integer id, String nome, String posicao, LocalDate dataNascimento,
                   String nacionalidade, String genero, Double altura, Time time) {
        this.id = id;
        this.nome = nome;
        this.posicao = posicao;
        this.dataNascimento = dataNascimento;
        this.nacionalidade = nacionalidade;
        this.genero = genero;
        this.altura = altura;
        this.time = time;
    }


    // Getters
    public Integer getId() {
        return id;
    }

    public String getNome() {
        return nome;
    }

    public String getPosicao() {
        return posicao;
    }

    public LocalDate getDataNascimento() {
        return dataNascimento;
    }

    public String Nacionalidade() {
        return nacionalidade;
    }

    public Time getTime() {
        return time;
    }

    public String getGenero() { // <-- NOVO GETTER
        return genero;
    }

    public Double getAltura() { // <-- NOVO GETTER
        return altura;
    }

    // Setters
    public void setId(Integer id) {
        this.id = id;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public void setPosicao(String posicao) {
        this.posicao = posicao;
    }

    public void setDataNascimento(LocalDate dataNascimento) {
        this.dataNascimento = dataNascimento;
    }

    public void setNacionalidade(String nacionalidade) {
        this.nacionalidade = nacionalidade;
    }

    public void setTime(Time time) {
        this.time = time;
    }

    public void setGenero(String genero) { // <-- NOVO SETTER
        this.genero = genero;
    }

    public void setAltura(Double altura) { // <-- NOVO SETTER
        this.altura = altura;
    }

    // Métodos equals e hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Jogador jogador = (Jogador) o;
        return Objects.equals(id, jogador.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    @Override
    public String toString() {
        return "Jogador{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", posicao='" + posicao + '\'' +
                ", dataNascimento=" + dataNascimento +
                ", nacionalidade='" + nacionalidade + '\'' +
                ", genero='" + genero + '\'' +
                ", altura=" + altura +
                ", time=" + (time != null ? time.getNome() : "null") +
                '}';
    }
}

