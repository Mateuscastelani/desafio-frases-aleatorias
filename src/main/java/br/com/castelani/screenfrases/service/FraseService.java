package br.com.castelani.screenfrases.service;

import br.com.castelani.screenfrases.dto.FraseDTO;
import br.com.castelani.screenfrases.model.Frase;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class FraseService {


    @Autowired
    private FraseRepository repositorio;
    public FraseDTO obterFraseAleatoria() {
        Optional<Frase> frase = repositorio.encontrarFraseAleatoriaAtiva();
        return new FraseDTO(frase.get().getId(),  frase.get().getTitulo(), frase.get().getFrase(), frase.get().getPersonagem(), frase.get().getPoster());
    }

    public List<FraseDTO> obterTodasAsFrases() {
        return repositorio.findAllByAtivoTrue().stream()
                .map(f -> new FraseDTO(f.getId(), f.getTitulo(), f.getFrase(), f.getPersonagem(), f.getPoster()))
                .collect(Collectors.toList());
    }


    // CREATE (POST)
    public FraseDTO salvarFrase(FraseDTO dto) {
        // Converte o DTO que chegou da web numa Entidade do banco de dados
        Frase novaFrase = new Frase();
        novaFrase.setTitulo(dto.titulo());
        novaFrase.setFrase(dto.frase());
        novaFrase.setPersonagem(dto.personagem());
        novaFrase.setPoster(dto.poster());

        repositorio.save(novaFrase);
        return dto;
    }

    // UPDATE (PUT)
    public FraseDTO atualizarFrase(Long id, FraseDTO dto) {
        Frase fraseAtualizada = repositorio.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Frase não encontrada!"));

        fraseAtualizada.setTitulo(dto.titulo());
        fraseAtualizada.setFrase(dto.frase());
        fraseAtualizada.setPersonagem(dto.personagem());
        fraseAtualizada.setPoster(dto.poster());

        repositorio.save(fraseAtualizada);

        return new FraseDTO(
                fraseAtualizada.getId(),
                fraseAtualizada.getTitulo(),
                fraseAtualizada.getFrase(),
                fraseAtualizada.getPersonagem(),
                fraseAtualizada.getPoster()
        );
    }

    // DELETE (Exclusão lógica)
    public void deletarFrase(Long id) {

        repositorio.findById(id).ifPresent(frase->{
            frase.setAtivo(false);
            repositorio.save(frase);
        });
    }
}
