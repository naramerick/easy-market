package com.nara.marketapi;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.PositiveOrZero;
import jakarta.validation.constraints.NotNull;

import java.math.BigDecimal;

public class Produto {

    @NotBlank(message = "O nome do produto é obrigatório.") 
    private String nome;
    @NotNull(message = "O preço é obrigatório.")
    @Positive(message = "O preço deve ser maior que zero.")
    private BigDecimal preco;
    @PositiveOrZero(message = "A quantidade não pode ser negativa.")
    private int quantidade;
    private Long id;

    public Produto(){

    }

    public String getNome() {
        return nome;
    }
    public void setNome(String nome) {
        this.nome = nome;
    }
    public BigDecimal getPreco() {
        return preco;
    }
    public void setPreco(BigDecimal preco) {
        this.preco = preco;
    }
    public int getQuantidade() {
        return quantidade;
    }
    public void setQuantidade(int quantidade) {
        this.quantidade = quantidade;
    }
    public Long getId(){
        return id;
    }
    public void setId(Long id){
        this.id = id;
    }


}

