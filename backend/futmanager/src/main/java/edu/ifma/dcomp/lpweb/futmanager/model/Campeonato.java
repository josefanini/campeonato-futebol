package edu.ifma.dcomp.lpweb.futmanager.model;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

@Entity
@Table(name = "campeonatos") // Mapeia a classe para a tabela 'campeonato' no banco de dados
public class Campeonato implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private String nome;

    private Integer ano;

    // Relacionamento ManyToMany com Time
    // Um Campeonato pode ter muitos Times, e um Time pode participar de muitos Campeonatos.
    // É necessária uma tabela intermediária para mapear essa relação.
    @ManyToMany
    @JoinTable(name = "campeonato_times", // Nome da tabela intermediária
            joinColumns = @JoinColumn(name = "campeonato_id"), // Coluna FK para Campeonato
            inverseJoinColumns = @JoinColumn(name = "time_id")) // Coluna FK para Time
    private Set<Time> times = new HashSet<>(); // Usamos Set para evitar duplicatas e por ser mais eficiente para buscas

    // Relacionamento OneToMany com Partida
    // Um Campeonato possui muitas Partidas.
    // O 'mappedBy' indica que a entidade "dona" do relacionamento é Partida (onde está a chave estrangeira campeonato_id).
    // CascadeType.ALL significa que operações de persistência (salvar, deletar) em Campeonato
    // serão propagadas para as Partidas associadas (se remover um Campeonato, remove as Partidas).
    @OneToMany(mappedBy = "campeonato", cascade = CascadeType.ALL, orphanRemoval = true)
    private Set<Partida> partidas = new HashSet<>(); // Usamos Set para evitar duplicatas

    // Construtor padrão (necessário para JPA)
    public Campeonato() {
    }

    // Construtor com campos
    public Campeonato(Integer id, String nome, Integer ano) {
        this.id = id;
        this.nome = nome;
        this.ano = ano;
    }

    // --- Getters e Setters ---
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public Integer getAno() {
        return ano;
    }

    public void setAno(Integer ano) {
        this.ano = ano;
    }

    public Set<Time> getTimes() {
        return times;
    }

    public void setTimes(Set<Time> times) {
        this.times = times;
    }

    public Set<Partida> getPartidas() {
        return partidas;
    }

    public void setPartidas(Set<Partida> partidas) {
        // Ao definir um novo conjunto de partidas, é importante garantir a sincronização bidirecional
        // removendo a associação com as antigas e adicionando com as novas
        if (this.partidas != null) {
            this.partidas.forEach(p -> p.setCampeonato(null)); // Desvincula as partidas antigas
        }
        this.partidas = partidas;
        if (partidas != null) {
            partidas.forEach(p -> p.setCampeonato(this)); // Vincula as novas partidas a este campeonato
        }
    }

    // Métodos auxiliares para gerenciar a lista de partidas (recomendado para OneToMany)
    public void addPartida(Partida partida) {
        this.partidas.add(partida);
        partida.setCampeonato(this);
    }

    public void removePartida(Partida partida) {
        this.partidas.remove(partida);
        partida.setCampeonato(null);
    }

    // --- Métodos equals e hashCode ---
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Campeonato that = (Campeonato) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }

    // --- Método toString ---
    @Override
    public String toString() {
        return "Campeonato{" +
                "id=" + id +
                ", nome='" + nome + '\'' +
                ", ano=" + ano +
                ", numTimes=" + (times != null ? times.size() : 0) +
                ", numPartidas=" + (partidas != null ? partidas.size() : 0) +
                '}';
    }
}