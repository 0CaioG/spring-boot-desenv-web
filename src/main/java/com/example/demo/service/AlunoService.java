package com.example.demo.service;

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

    private List<Aluno> buscaTodosAlunos(){
        return alunorepository.findAll();
    }

    // Optional indica que o retorno pode ser nulo, pois o id pode não existir
    private Optional<Aluno> encontrarAlunoPorId(Long id){
        return  alunorepository.findById(id);
    }

    private Aluno criarAluno(Aluno aluno){
        return alunorepository.save(aluno);
    }

    private void deletarAluno(Long id){
        alunorepository.deleteById(id);
    }

    private Aluno atualizarAluno( Long id, Aluno alunoAtualizado){
        return alunorepository.findById(id)
                .map(aluno -> {
                    aluno.setNome(alunoAtualizado.getNome());
                    aluno.setDataNasc(alunoAtualizado.getDataNasc());
                    aluno.setEmail(alunoAtualizado.getEmail());
                    aluno.setSenha(alunoAtualizado.getSenha());
                    return alunorepository.save(aluno);
                }).orElseThrow(() -> new RuntimeException("Aluno não existe"));
    }
}
