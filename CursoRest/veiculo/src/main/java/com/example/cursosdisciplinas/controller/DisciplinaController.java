package com.example.cursosdisciplinas.controller;

import com.example.cursosdisciplinas.dto.DisciplinaCreateUpdateDTO;
import com.example.cursosdisciplinas.dto.DisciplinaDTO;
import com.example.cursosdisciplinas.dto.DisciplinaSimplesDTO;
import com.example.cursosdisciplinas.service.DisciplinaService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("disciplinas")
public class DisciplinaController {

    private final DisciplinaService disciplinaService;

    public DisciplinaController(DisciplinaService disciplinaService) {
        this.disciplinaService = disciplinaService;
    }

    @GetMapping("/normal")
    public List<DisciplinaSimplesDTO> allNormal() {
        return disciplinaService.findAllNormal();
    }

    @GetMapping
    public List<DisciplinaDTO> all() {
        return disciplinaService.findAll();
    }

    @GetMapping("/{id}")
    public DisciplinaDTO getById(@PathVariable Long id) {
        return disciplinaService.findById(id);
    }

    @PostMapping
    public DisciplinaDTO create(@RequestBody DisciplinaCreateUpdateDTO dto) {
        return disciplinaService.create(dto);
    }

    @PutMapping("/{id}")
    public DisciplinaDTO update(
            @PathVariable Long id,
            @RequestBody DisciplinaCreateUpdateDTO dto) {
        return disciplinaService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        disciplinaService.delete(id);
    }
}
