package org.example.model;

public class Tarefa {
    private int id;
    private String titulo;
    private String descricao;
    private boolean concluida;

    public Tarefa (int id, String titulo, String descricao){
        this.id = id;
        this.titulo = titulo;
        this.descricao = descricao;
        this.concluida = false;

    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        if(id >0) {
            this.id = id;
        }else{
            System.out.println("Erro: Id negativo. Inválido!");
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        if(titulo == null || titulo.isBlank()){
            System.out.println("Erro: Digite título da tafera!");
        }else{
            this.titulo = titulo;
        }

    }

    public String getDescricao() {
        return descricao;
    }

    public void setDescricao(String descricao) {
        this.descricao = descricao;
    }

    public boolean isConcluida() {
        return concluida;
    }

    public void setConcluida(boolean concluida) {
        this.concluida = concluida;
    }


}
