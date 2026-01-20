package br.dev.maxandriani.spring_bootcamp.rest.v1;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import br.dev.maxandriani.spring_bootcamp.produtos.CreateUpdateProductBody;
import br.dev.maxandriani.spring_bootcamp.produtos.ProdutoResponse;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PutMapping;


@RestController
@RequestMapping("/v1/produtos")
public class ProdutosController {

    private static List<ProdutoResponse> PRODUTOS;
    private static Long NEXT_ID;

    static {
        var produto1 = new ProdutoResponse(1L, "Produto A", 10.0);
        var produto2 = new ProdutoResponse(2L, "Produto B", 20.0);

        PRODUTOS = new ArrayList<>(List.of(produto1, produto2));
        NEXT_ID = 3L;
    }
    
    @GetMapping
    public List<ProdutoResponse> getProductCollectio() {
        return PRODUTOS;
    }

    @PostMapping()
    public ProdutoResponse createProduto(@RequestBody CreateUpdateProductBody body) {
        PRODUTOS.add(new ProdutoResponse(NEXT_ID++, body.nome(), body.preco()));
        
        return PRODUTOS.getLast();
    }

    @GetMapping("{productId}")
    public ProdutoResponse getProdutoById(@PathVariable Long productId) {
        return PRODUTOS.stream()
            .filter(produto -> produto.id().equals(productId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));
    }

    @PutMapping("{productId}")
    public ProdutoResponse updateProdutoById(@PathVariable Long productId, @RequestBody CreateUpdateProductBody body) {
        var entity = PRODUTOS.stream()
            .filter(produto -> produto.id().equals(productId))
            .findFirst()
            .orElseThrow(() -> new RuntimeException("Produto não encontrado"));

        var updatedEntity = new ProdutoResponse(entity.id(), body.nome(), body.preco());

        PRODUTOS.remove(entity);
        PRODUTOS.add(updatedEntity);    
        
        return updatedEntity;
    }

    @DeleteMapping("{productId}")
    public void deleteProduto(@PathVariable Long productId) {
        PRODUTOS.removeIf(produto -> produto.id().equals(productId));
    }
    
}
