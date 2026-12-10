package br.com.castelani.screenfrases.service;

import br.com.castelani.screenfrases.dto.FraseDTO;
import br.com.castelani.screenfrases.model.Frase;
import jakarta.persistence.EntityNotFoundException;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class FraseServiceTest {

    @Mock
    private FraseRepository repositorio;

    @InjectMocks
    private FraseService servico;

    @Test
    @DisplayName("Deve atualizar uma frase com sucesso quando o ID existir")
    void deveAtualizarFraseComSucesso() {
        // 1. ARRANGE (Preparação)
        Long id = 1L;
        Frase fraseExistente = new Frase();
        fraseExistente.setId(id);
        fraseExistente.setTitulo("Título Antigo");
        fraseExistente.setFrase("Frase Antiga");
        fraseExistente.setPersonagem("Personagem Antigo");
        fraseExistente.setPoster("https://link-antigo.com/img.jpg");

        FraseDTO novosDados = new FraseDTO(
                null,
                "O Padrinho",
                "Vou fazer-lhe uma oferta que ele não pode recusar.",
                "Don Vito Corleone",
                "https://image.tmdb.org/t/p/w500/poster.jpg"
        );

        // Ensina o Mock: quando o service chamar findById(1L), devolva a fraseExistente
        when(repositorio.findById(id)).thenReturn(Optional.of(fraseExistente));

        // 2. ACT (Ação)
        FraseDTO resultado = servico.atualizarFrase(id, novosDados);

        // 3. ASSERT (Verificação)
        assertNotNull(resultado);
        assertEquals(id, resultado.id());
        assertEquals("O Padrinho", resultado.titulo());
        assertEquals("Don Vito Corleone", resultado.personagem());

        // Confirma que o método save do repositório foi realmente chamado 1 vez
        verify(repositorio, times(1)).save(fraseExistente);
    }

    @Test
    @DisplayName("Deve lançar EntityNotFoundException ao tentar atualizar ID inexistente")
    void deveLancarExcecaoAoAtualizarIdInexistente() {
        // 1. ARRANGE
        Long idInexistente = 999L;
        FraseDTO dto = new FraseDTO(null, "Teste", "Frase", "Personagem", "https://site.com/img.jpg");

        // Ensina o Mock: quando buscar o ID 999, devolva vazio (como se não existisse no banco)
        when(repositorio.findById(idInexistente)).thenReturn(Optional.empty());

        // 2. ACT & 3. ASSERT
        // Verifica se a execução do método lança exatamente a exceção EntityNotFoundException
        assertThrows(EntityNotFoundException.class, () -> {
            servico.atualizarFrase(idInexistente, dto);
        });

        // Garante que o método save() NUNCA foi chamado, já que deu erro antes
        verify(repositorio, never()).save(any());
    }

    @Test
    @DisplayName("Deve realizar exclusão lógica alterando ativo para false sem apagar do banco")
    void deveRealizarExclusaoLogicaComSucesso() {
        // 1. ARRANGE (Preparação)
        Long id = 1L;
        Frase fraseAtiva = new Frase();
        fraseAtiva.setId(id);
        fraseAtiva.setTitulo("Matrix");
        fraseAtiva.setAtivo(true);

        // Ensina o Mock: quando o service buscar o ID 1, devolva a frase ativa
        when(repositorio.findById(id)).thenReturn(Optional.of(fraseAtiva));

        // 2. ACT (Ação)
        servico.deletarFrase(id);

        // 3. ASSERT (Verificação)
        // Confirma que o atributo 'ativo' mudou de true para false
        assertFalse(fraseAtiva.getAtivo());

        // Confirma que o service salvou a alteração no banco
        verify(repositorio, times(1)).save(fraseAtiva);

        // Garante que o registro NÃO foi apagado fisicamente do banco
        verify(repositorio, never()).deleteById(any());
        verify(repositorio, never()).delete(any());
    }

}