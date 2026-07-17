package br.com.snoosegosse.bibliotecajogos_a3;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author thais
 */
public class Jogo {

    private int id;
    private String nome;
    private String plataforma;
    private String genero;
    private String progresso;
    private boolean favorito;
    private String status;
    private boolean isWishlist;

    public Jogo(String nome, String plataforma, String genero, String progresso, boolean favorito, boolean isWishlist) {
        this.nome = nome;
        this.plataforma = plataforma;
        this.genero = genero;
        this.progresso = progresso;
        this.favorito = favorito;
        this.isWishlist = isWishlist;
    }

    public int getId() {
        return id;

    }
    
    public void setId(int id){
    this.id = id;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma = plataforma;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public String getProgresso() {
        return progresso;
    }

    public void setProgresso(String progresso) {
        this.progresso = progresso;
    }

    public boolean isFavorito() {
        return favorito;
    }

    public void setFavorito(boolean isFavorite) {
        this.favorito = isFavorite;
    }

    public boolean isIsWishlist() {
        return isWishlist;
    }

    public void setIsWishlist(boolean isWishlist) {
        this.isWishlist = isWishlist;
    }

    public String getWishlistLabel() {
        return isWishlist ? "Lista de desejos" : "Minha Biblioteca";
    }

}
