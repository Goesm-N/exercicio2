package com.nicolas.exercicio2.controller;

import com.nicolas.exercicio2.entity.Produto;
import com.nicolas.exercicio2.service.ProdutoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/Produtos")
public class ProdutoController {

    @Autowired
    private ProdutoService produtoService;

    @PostMapping // POST
    public Produto criar(@RequestBody Produto produto){
        return produtoService.Criar(produto);
    }

    @GetMapping
    public List<Produto> listar(){ //GET
        return produtoService.listar();
    }

    @GetMapping("/{id}") // GET ID
    public Produto buscarPorId(@PathVariable Long id){
        return produtoService.buscarPorId(id);
    }

    @DeleteMapping("/{id}")
    public void deletar(@PathVariable Long id){
        produtoService.deletar(id);
    }
}
