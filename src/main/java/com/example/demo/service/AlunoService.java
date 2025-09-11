package com.example.demo.service;

import com.example.demo.dto.AlunoDTO;
import com.example.demo.entity.Aluno;
import com.example.demo.repository.AlunoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class AlunoService {

    @Autowired
    private AlunoRepository alunorepository;

    //TODO: analisar a implementação do DTO
    public List<AlunoDTO> buscaTodosAlunos(){
        return alunorepository.findAll()
                .stream()
                .map(this::toDTO)
                .toList();
    }

    // Optional indica que o retorno pode ser nulo, pois o id pode não existir

    //TODO: analisar a implementação do DTO
    public Optional<AlunoDTO> encontrarAlunoPorId(Long id){
        return  alunorepository.findById(id)
                .map(this::toDTO);
    }

    public AlunoDTO criarAluno(Aluno aluno){
        Aluno alunoSalvo = alunorepository.save(aluno);
        return toDTO(alunoSalvo);
    }

    public void deletarAluno(Long id){
        alunorepository.deleteById(id);
    }

    public AlunoDTO atualizarAluno( Long id, Aluno alunoAtualizado){
        return alunorepository.findById(id)
                .map(aluno -> {
                    aluno.setNome(alunoAtualizado.getNome());
                    aluno.setDataNasc(alunoAtualizado.getDataNasc());
                    aluno.setEmail(alunoAtualizado.getEmail());
                    aluno.setSenha(alunoAtualizado.getSenha());

                    Aluno alunoSalvo = alunorepository.save(aluno);
                    return toDTO(alunoSalvo);
                }).orElseThrow(() -> new RuntimeException("Aluno não existe"));
    }

    private AlunoDTO toDTO(Aluno aluno){
        return new AlunoDTO(aluno.getId(), aluno.getNome(), aluno.getEmail());
    }
}
