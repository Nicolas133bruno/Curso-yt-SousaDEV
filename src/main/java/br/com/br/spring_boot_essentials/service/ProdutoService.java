package br.com.br.spring_boot_essentials.service;

import br.com.br.spring_boot_essentials.database.model.ProdutoModel;
import br.com.br.spring_boot_essentials.dto.ProdutoDto;
import br.com.br.spring_boot_essentials.exception.NotFoundException;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;

@Service
public class ProdutoService {

    public static final List<ProdutoModel> produtos = new ArrayList<>();

    static {
        produtos.add(ProdutoModel.builder()
                .id(1)
                .nome("Notebook")
                .preco(new BigDecimal("5000"))
                .quantidade(10)
                .build());

        produtos.add(ProdutoModel.builder()
                .id(2)
                .nome("Iphone")
                .preco(new BigDecimal("7000"))
                .quantidade(10)
                .build());

        produtos.add(ProdutoModel.builder()
                .id(3)
                .nome("Mouse")
                .preco(new BigDecimal("500"))
                .quantidade(10)
                .build());
    }

    public List<ProdutoModel> findAll() {
        return new ArrayList<>(produtos);
    }

    public ProdutoModel createProduct(ProdutoDto produtoDto) {
        Integer identificador = produtos.stream()
                .mapToInt(ProdutoModel::getId)
                .max()
                .orElse(0) + 1;

        ProdutoModel novoProduto = ProdutoModel.builder()
                .id(identificador)
                .nome(produtoDto.getNome())
                .preco(produtoDto.getPreco())
                .quantidade(produtoDto.getQuantidade())
                .build();

        produtos.add(novoProduto);
        return novoProduto;
    }
    public ProdutoModel updateProduct(ProdutoDto produtoDto , Integer id) throws NotFoundException {

       ProdutoModel produto = produtos.stream()
                .filter(p -> p.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NotFoundException("Produto nao Encontrado"));
                produto.setNome(produtoDto.getNome());
                produto.setPreco(produtoDto.getPreco());
                produto.setQuantidade(produtoDto.getQuantidade());

        return produto;
    }
    public void deleteProduct(Integer id) {
        produtos.removeIf(p -> p.getId().equals(id));
    }
}