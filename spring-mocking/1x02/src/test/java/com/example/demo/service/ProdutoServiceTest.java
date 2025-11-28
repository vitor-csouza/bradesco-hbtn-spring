package com.example.demo.service;

import com.example.demo.model.Produto;
import com.example.demo.repository.ProdutoRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

@ExtendWith(MockitoExtension.class)
class ProdutoServiceTest {

    @Mock
    private ProdutoRepository produtoRepository;

    @InjectMocks
    private ProdutoService produtoService;

    @Test
    void deveRetornarProdutoQuandoIdExistir() {
        // Arrange (cenário)
        Long id = 1L;
        Produto produtoEsperado = new Produto(id, "Notebook", 3500.0);

        // Configura o mock para retornar o produto quando buscar pelo ID
        Mockito.when(produtoRepository.findById(id))
                .thenReturn(Optional.of(produtoEsperado));

        // Act (ação)
        Produto produtoRetornado = produtoService.buscarPorId(id);

        // Assert (verificações)
        assertNotNull(produtoRetornado);
        assertEquals(id, produtoRetornado.getId());
        assertEquals("Notebook", produtoRetornado.getNome());
        assertEquals(3500.0, produtoRetornado.getPreco());

        // Verifica se o repositório foi chamado corretamente
        Mockito.verify(produtoRepository).findById(id);
    }

    @Test
    void deveLancarExcecaoQuandoProdutoNaoExistir() {
        // Arrange
        Long id = 2L;

        // Configura o mock para retornar vazio
        Mockito.when(produtoRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act + Assert: espera que a chamada lance RuntimeException
        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> produtoService.buscarPorId(id)
        );

        assertEquals("Produto não encontrado", ex.getMessage());

        // Verifica se o repositório foi chamado
        Mockito.verify(produtoRepository).findById(id);
    }
}
