/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.cardapio.projetoCardapio.service;

import com.cardapio.projetoCardapio.model.CardapioBean;
import com.cardapio.projetoCardapio.repository.CardapioDAO;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 *
 * @author Aluno
 */
@Service
public class CardapioService {
    
    @Autowired
    private CardapioDAO repository;
    
    public List<CardapioBean> lerTodos() {
        return repository.listar();
    }
    public void adicionar(CardapioBean cardapio) {
        repository.adicionar(cardapio);
    }
    
}
