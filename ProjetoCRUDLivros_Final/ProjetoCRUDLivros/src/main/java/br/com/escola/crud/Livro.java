package br.com.escola.crud;

import java.util.Date;

public class Livro {
    private int id;
    private String titulo;
    private String autor;
    private String genero;
    private int quantidade;
    private double preco;
    private Date dataPublicacao;

    public Livro(int id, String titulo, String autor, String genero,
                 int quantidade, double preco, Date dataPublicacao) {
        this.id = id;
        this.titulo = titulo;
        this.autor = autor;
        this.genero = genero;
        this.quantidade = quantidade;
        this.preco = preco;
        this.dataPublicacao = dataPublicacao;
    }

    public int getId() { return id; }
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
    public String getGenero() { return genero; }
    public int getQuantidade() { return quantidade; }
    public double getPreco() { return preco; }
    public Date getDataPublicacao() { return dataPublicacao; }

    public void setId(int id) { this.id = id; }
    public void setTitulo(String titulo) { this.titulo = titulo; }
    public void setAutor(String autor) { this.autor = autor; }
    public void setGenero(String genero) { this.genero = genero; }
    public void setQuantidade(int quantidade) { this.quantidade = quantidade; }
    public void setPreco(double preco) { this.preco = preco; }
    public void setDataPublicacao(Date dataPublicacao) { this.dataPublicacao = dataPublicacao; }
}
