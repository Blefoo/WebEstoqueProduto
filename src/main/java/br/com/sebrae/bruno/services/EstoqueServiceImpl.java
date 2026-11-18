package br.com.sebrae.bruno.services;

import br.com.sebrae.bruno.entity.EstoqueEntity;
import br.com.sebrae.bruno.models.Estoque;
import br.com.sebrae.bruno.repository.EstoqueRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class EstoqueServiceImpl implements EstoqueService {
    @Autowired
    EstoqueRepository estoqueRepository;

    @Override
    public String cadastrarEstoque(Estoque estoque) {
        EstoqueEntity estoqueEntity = new EstoqueEntity();

        estoqueEntity.setNome(estoque.getNome());
        estoqueEntity.setQuantidade(estoque.getQuantidade());
        estoqueEntity.setValor_unitario(estoque.getValor_unitario());
        estoqueEntity.setValor_total(estoque.getValor_total());

        estoqueRepository.save(estoqueEntity);

        return "";
    }
}
