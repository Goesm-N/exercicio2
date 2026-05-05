package com.nicolas.exercicio2.service;


import com.nicolas.exercicio2.entity.Produto;
import com.nicolas.exercicio2.repository.ProdutoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    @Autowired
    private ProdutoRepository produtoRepository;

    public Produto Criar(Produto produto){ // POST
        return produtoRepository.save(produto);
    }

    public List<Produto> listar(){ // GET ALL
        return produtoRepository.findAll();
    }

    public Produto buscarPorId(Long id){ // GET BY ID
        return produtoRepository.findById(id).orElse(null);
    }

    public void  deletar(Long id){ // DELETE BY ID
        produtoRepository.deleteById(id);
    }
}
