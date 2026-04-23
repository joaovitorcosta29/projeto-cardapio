/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.projetoCardapio.controller;

import com.cardapio.projetoCardapio.model.CardapioBean;
import com.cardapio.projetoCardapio.service.CardapioService;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 *
 * @author Aluno
 */
@RestController
public class CardapioController {
    
    @Autowired
    private CardapioService cardapioService;
    
    @GetMapping("/cardapios")
    public List<CardapioBean> lerTodos(){
        return cardapioService.lerTodos();
    }
    
    @PostMapping("/adicionarcardapio")
    public String adicionar(@RequestBody CardapioBean cardapio) {
        cardapioService.adicionar(cardapio);
        return "Cardápio Adicionado com Sucesso!";
    }
    
    
}
