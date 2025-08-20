/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.alura.literalura.model;

import jakarta.persistence.*;
/**
 *
 * @author jguilherme936
 */
@Entity
@Table(name = "livros")
public class Livro {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true)
    private String titulo;

    private String idioma;
    private Double numeroDownloads;

    @ManyToOne
    private Autor autor;

    // Construtor padrão exigido pelo JPA
    public Livro() {}

    // Construtor para criar a partir dos dados da API
    public Livro(DadosLivro dadosLivro) {
        this.titulo = dadosLivro.titulo();
        // Pega o primeiro idioma da lista retornada pela API
        this.idioma = dadosLivro.idiomas().get(0);
        this.numeroDownloads = dadosLivro.numeroDownloads();
    }

    // Getters e Setters
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getIdioma() {
        return idioma;
    }

    public void setIdioma(String idioma) {
        this.idioma = idioma;
    }

    public Double getNumeroDownloads() {
        return numeroDownloads;
    }

    public void setNumeroDownloads(Double numeroDownloads) {
        this.numeroDownloads = numeroDownloads;
    }

    public Autor getAutor() {
        return autor;
    }

    public void setAutor(Autor autor) {
        this.autor = autor;
    }

    @Override
    public String toString() {
        String nomeAutor = (autor != null) ? autor.getNome() : "Autor desconhecido";
        return  "---------- LIVRO ----------\n" +
                "Título: " + titulo + "\n" +
                "Autor: " + nomeAutor + "\n" +
                "Idioma: " + idioma + "\n" +
                "Número de Downloads: " + numeroDownloads + "\n" +
                "---------------------------\n";
    }
}
