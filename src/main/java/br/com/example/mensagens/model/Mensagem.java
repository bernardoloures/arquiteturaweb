package br.com.example.mensagens.model;

public class Mensagem {
    private Integer id;
    private String texto;

    public Mensagem() {}

    public Mensagem(Integer id, String texto) {
        this.id = id;
        this.texto = texto;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getTexto() {
        return texto;
    }

    public void setTexto(String texto) {
        this.texto = texto;
    }
}
