package org.example.model;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "presidentes")
public class Presidente {

    @Id
    private String id;
    private String nome;
    private int idades;
    private String partido;

    // Constructores
    public Presidente() {}

    public Presidente(String id, String nome, int idades, String partido) {
        this.id = id;
        this.nome = nome;
        this.idades = idades;
        this.partido = partido;
    }

    // Getters y setters
    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdades() {
        return idades;
    }

    public void setIdades(int idades) {
        this.idades = idades;
    }

    public String getPartido() {
        return partido;
    }

    public void setPartido(String partido) {
        this.partido = partido;
    }

    @Override
    public String toString() {
        return "Presidente{" +
                "id='" + id + '\'' +
                ", nome='" + nome + '\'' +
                ", idades=" + idades +
                ", partido='" + partido + '\'' +
                '}';
    }
}