package br.com.sebrae.bruno.controllers;

import br.com.sebrae.bruno.BrunoApplication;
import br.com.sebrae.bruno.models.Estoque;
import br.com.sebrae.bruno.services.EstoqueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

@Controller
public class EstoqueController {

    private static final Logger log = LoggerFactory.getLogger(EstoqueController.class);

    @Autowired
    EstoqueService estoqueService;

    @GetMapping("/")
    public String index() { return "painel"; }

    @PostMapping("/cadastrar-produto")
    public String cadastrarProduto(Estoque estoque) {
        log.info(estoque.toString());
        estoqueService.cadastrarEstoque(estoque);
        return "painel";
    }
}
