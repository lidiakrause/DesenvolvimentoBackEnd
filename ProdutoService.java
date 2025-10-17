package br.unipar.labtools.estoquelabtools.service;

import br.unipar.labtools.estoquelabtools.model.Produto;
import br.unipar.labtools.estoquelabtools.repository.ProdutoRepository;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProdutoService {

    private final ProdutoRepository produtoRepository;


    public ProdutoService(ProdutoRepository produtoRepository) {
        this.produtoRepository = produtoRepository;

    }

    public List<Produto> listarProdutos(String nome) {
        if (nome != null && !nome.isEmpty()) {
            // Se quiser filtrar por nome, precisa ter um método no repositório.
            // Caso não tenha, basta retornar todos:
            return produtoRepository.findAll();
        }
        return produtoRepository.findAll();
    }

    public Produto ListarId(Long id) {
        return produtoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produto não encontrado: " + id));
    }

    public Produto atualizarProduto(Long id, Produto produto) {
        Produto existente = produtoRepository.findById(id).orElseThrow(() -> new EntityNotFoundException("Produto não encontrado: " + id));

        existente.setNome(produto.getNome());
        existente.setPreco(produto.getPreco());

        return produtoRepository.save(existente);
    }

    public void deletar(Long id) {
        if (!produtoRepository.existsById(id)) {
            throw new EntityNotFoundException("Produto não encontrado: " + id);
        }
        produtoRepository.deleteById(id);
    }

    public Produto cadastrarProduto(Produto produto) {
        return produtoRepository.save(produto);
    }


}
