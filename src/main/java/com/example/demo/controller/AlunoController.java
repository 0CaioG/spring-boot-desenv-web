package com.example.demo.controller;

import com.example.demo.dto.AlunoDTO;
import com.example.demo.entity.Aluno;
import com.example.demo.service.AlunoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("aluno")
public class AlunoController {
    @Autowired
    private AlunoService alunoService;

    @GetMapping
    private List<AlunoDTO> buscarTodosAlunos(){
        return alunoService.buscaTodosAlunos();
    }
    @GetMapping("/{id}")
    private ResponseEntity<AlunoDTO> encontrarAlunoPorId(@PathVariable Long id ){
        return  alunoService.encontrarAlunoPorId(id)
                .map(aluno -> new ResponseEntity<>(aluno, HttpStatus.OK))
                .orElse(new ResponseEntity<>(HttpStatus.NOT_FOUND));
    }
    @PostMapping
    private AlunoDTO criarAluno(@RequestBody Aluno novoAluno){
        return alunoService.criarAluno(novoAluno);
    }
    @PutMapping("/{id}")
    private AlunoDTO atualizarAluno(@PathVariable Long id, @RequestBody Aluno alunoEditado){
        return alunoService.atualizarAluno(id, alunoEditado);
    }
    @DeleteMapping("/{id}")
    private ResponseEntity<Void> deletarAluno(@PathVariable Long id){
        alunoService.deletarAluno(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

}
