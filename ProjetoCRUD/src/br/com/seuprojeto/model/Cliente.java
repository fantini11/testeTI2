package br.com.seuprojeto.model;

public class Cliente {
    private int id;
    private String nome;
    private String email;

    // Getters e Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    // toString para facilitar a exibição dos dados
    @Override
    public String toString() {
        return "Cliente [ID=" + id + ", Nome=" + nome + ", Email=" + email + "]";
    }
}