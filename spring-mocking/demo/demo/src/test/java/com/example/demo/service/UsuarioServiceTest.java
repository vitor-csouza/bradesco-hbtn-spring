package com.example.demo.service;

import com.example.demo.model.Usuario;
import com.example.demo.repository.UsuarioRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;

class UsuarioServiceTest {

    @Mock
    private UsuarioRepository usuarioRepository;

    @InjectMocks
    private UsuarioService usuarioService;

    @BeforeEach
    void setUp() {
        MockitoAnnotations.openMocks(this); // inicializa os @Mock e @InjectMocks
    }

    @Test
    void deveRetornarUsuarioQuandoIdExistir() {
        // Arrange
        Long id = 1L;
        Usuario usuarioEsperado = new Usuario(id, "João Silva", "joao.silva@example.com");

        Mockito.when(usuarioRepository.findById(id))
                .thenReturn(Optional.of(usuarioEsperado));

        // Act
        Usuario usuarioRetornado = usuarioService.buscarUsuarioPorId(id);

        // Assert
        assertNotNull(usuarioRetornado);
        assertEquals(id, usuarioRetornado.getId());
        assertEquals("João Silva", usuarioRetornado.getNome());
        assertEquals("joao.silva@example.com", usuarioRetornado.getEmail());

        Mockito.verify(usuarioRepository).findById(id);
    }

    @Test
    void deveLancarExcecaoQuandoUsuarioNaoExistir() {
        // Arrange
        Long id = 99L;

        Mockito.when(usuarioRepository.findById(id))
                .thenReturn(Optional.empty());

        // Act + Assert
        RuntimeException ex = assertThrows(
                RuntimeException.class,
                () -> usuarioService.buscarUsuarioPorId(id)
        );

        assertEquals("Usuário não encontrado", ex.getMessage());
        Mockito.verify(usuarioRepository).findById(id);
    }

    @Test
    void deveSalvarUsuarioComSucesso() {
        // Arrange
        Usuario usuarioParaSalvar = new Usuario(null, "Maria Souza", "maria.souza@example.com");
        Usuario usuarioSalvo = new Usuario(1L, "Maria Souza", "maria.souza@example.com");

        Mockito.when(usuarioRepository.save(usuarioParaSalvar))
                .thenReturn(usuarioSalvo);

        // Act
        Usuario resultado = usuarioService.salvarUsuario(usuarioParaSalvar);

        // Assert
        assertNotNull(resultado);
        assertEquals(1L, resultado.getId());
        assertEquals("Maria Souza", resultado.getNome());
        assertEquals("maria.souza@example.com", resultado.getEmail());

        Mockito.verify(usuarioRepository).save(usuarioParaSalvar);
    }
}
