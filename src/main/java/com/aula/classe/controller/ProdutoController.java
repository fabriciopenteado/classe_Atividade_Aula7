package com.aula.classe.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.aula.classe.model.Produto;

@Controller
public class ProdutoController {

    private List<Produto> produtos = new ArrayList<>();

    @GetMapping("/produtos")
    public String listar(Model model) {
        model.addAttribute("produtos", produtos);
        return "produtos";
    }

    @GetMapping("produtos/novo")
    public String formulario() {
        return "formulario-produtos";
    }

    @PostMapping("/produtos")
    public String cadastrar(@RequestParam String nome, @RequestParam double preco, @RequestParam int quantidade) {
        Produto produto = new Produto(nome, preco, quantidade);
        produtos.add(produto);
        // model.addAttribute("produtos", produtos);
        return "redirect:/produtos";
    }
}
