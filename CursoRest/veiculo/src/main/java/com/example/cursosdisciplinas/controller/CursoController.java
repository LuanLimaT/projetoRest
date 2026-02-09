package com.example.cursosdisciplinas.controller;

import com.example.cursosdisciplinas.dto.CursoCreateUpdateDTO;
import com.example.cursosdisciplinas.dto.CursoDTO;
import com.example.cursosdisciplinas.dto.CursoSimplesDTO;
import com.example.cursosdisciplinas.service.CursoService;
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
@RequestMapping("cursos")
public class CursoController {

    private final CursoService cursoService;

    public CursoController(CursoService cursoService) {
        this.cursoService = cursoService;
    }

    @GetMapping("/normal")
    public List<CursoSimplesDTO> allNormal() {
        return cursoService.findAllNormal();
    }

    @GetMapping
    public List<CursoDTO> all() {
        return cursoService.findAll();
    }

    @GetMapping("/{id}")
    public CursoDTO getById(@PathVariable Long id) {
        return cursoService.findById(id);
    }

    @PostMapping
    public CursoDTO create(@RequestBody CursoCreateUpdateDTO dto) {
        return cursoService.create(dto);
    }

    @PutMapping("/{id}")
    public CursoDTO update(
            @PathVariable Long id,
            @RequestBody CursoCreateUpdateDTO dto) {
        return cursoService.update(id, dto);
    }

    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        cursoService.delete(id);
    }
}
