package br.com.castelani.screenfrases.controller;

import br.com.castelani.screenfrases.dto.FraseDTO;
import br.com.castelani.screenfrases.service.FraseService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;


@RestController
@RequestMapping("/series/frases")
@Tag(name = "Frases", description = "Endpoints para gerenciamento e sorteio de frases")
public class FraseController {

    @Autowired
    private FraseService servico;

    @GetMapping
    @Operation(summary = "Sortear frase aleatória", description = "Retorna uma única frase ativa sorteada aleatoriamente.")
    public ResponseEntity<FraseDTO> obterFraseAleatoria() {
        return ResponseEntity.ok(servico.obterFraseAleatoria()); // Devolve 200 OK
    }

    @GetMapping("/todas")
    @Operation(summary = "Listar todas as frases", description = "Retorna a lista completa de frases ativas cadastradas.")
    public ResponseEntity<List<FraseDTO>> obterTodasAsFrases() {
        return ResponseEntity.ok(servico.obterTodasAsFrases());
    }

    @PostMapping
    @Operation(summary = "Cadastrar nova frase", description = "Adiciona uma nova frase validada ao banco de dados.")
    public ResponseEntity<FraseDTO> adicionarFrase(@RequestBody @Valid FraseDTO fraseDTO) {
        FraseDTO novaFrase = servico.salvarFrase(fraseDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(novaFrase); // Devolve 201 CREATED
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar frase", description = "Atualiza os dados de uma frase existente pelo ID.")
    public ResponseEntity<FraseDTO> atualizarFrase(@PathVariable Long id, @RequestBody @Valid FraseDTO fraseDTO) {
        FraseDTO fraseAtualizada = servico.atualizarFrase(id, fraseDTO);
        return ResponseEntity.ok(fraseAtualizada); // Devolve 200 OK
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Excluir frase (lógica)", description = "Desativa uma frase definindo ativo = false sem removê-la do banco.")
    public ResponseEntity<Void> deletarFrase(@PathVariable Long id) {
        servico.deletarFrase(id);
        return ResponseEntity.noContent().build(); // Devolve 204 NO CONTENT (sucesso, sem corpo na resposta)
    }


}
