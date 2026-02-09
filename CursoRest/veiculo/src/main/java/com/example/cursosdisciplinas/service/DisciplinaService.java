package com.example.cursosdisciplinas.service;

import com.example.cursosdisciplinas.dto.CursoResumoDTO;
import com.example.cursosdisciplinas.dto.DisciplinaCreateUpdateDTO;
import com.example.cursosdisciplinas.dto.DisciplinaDTO;
import com.example.cursosdisciplinas.dto.DisciplinaSimplesDTO;
import com.example.cursosdisciplinas.entity.Curso;
import com.example.cursosdisciplinas.entity.Disciplina;
import com.example.cursosdisciplinas.repository.CursoRepository;
import com.example.cursosdisciplinas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class DisciplinaService {

    private final DisciplinaRepository disciplinaRepository;
    private final CursoRepository cursoRepository;

    public DisciplinaService(DisciplinaRepository disciplinaRepository,
                             CursoRepository cursoRepository) {
        this.disciplinaRepository = disciplinaRepository;
        this.cursoRepository = cursoRepository;
    }

    public List<DisciplinaSimplesDTO> findAllNormal() {
        return disciplinaRepository.findAll().stream().map(d -> {
            DisciplinaSimplesDTO dto = new DisciplinaSimplesDTO();
            dto.setId(d.getId());
            dto.setNome(d.getNome());
            dto.setDuracao(d.getDuracao());
            return dto;
        }).toList();
    }

    public List<DisciplinaDTO> findAll() {
        return disciplinaRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public DisciplinaDTO findById(Long id) {
        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina nao encontrada"));
        return toDTO(disciplina);
    }

    public DisciplinaDTO create(DisciplinaCreateUpdateDTO dto) {
        Disciplina disciplina = new Disciplina();
        copyDtoToEntity(dto, disciplina);
        return toDTO(disciplinaRepository.save(disciplina));
    }

    public DisciplinaDTO update(Long id, DisciplinaCreateUpdateDTO dto) {
        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina nao encontrada"));

        copyDtoToEntity(dto, disciplina);
        return toDTO(disciplinaRepository.save(disciplina));
    }

    @Transactional
    public void delete(Long id) {
        Disciplina disciplina = disciplinaRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Disciplina nao encontrada"));

        if (disciplina.getCursos() != null) {
            disciplina.getCursos().forEach(c -> c.getDisciplinas().remove(disciplina));
            disciplina.getCursos().clear();
        }

        disciplinaRepository.delete(disciplina);
    }

    private void copyDtoToEntity(DisciplinaCreateUpdateDTO dto, Disciplina disciplina) {
        disciplina.setNome(dto.getNome());
        disciplina.setDuracao(dto.getDuracao());

        if (dto.getCursosIds() != null) {
            List<Curso> cursos = cursoRepository.findAllById(dto.getCursosIds());
            disciplina.setCursos(cursos);

            cursos.forEach(c -> {
                if (c.getDisciplinas() == null) {
                    c.setDisciplinas(new ArrayList<>());
                }
                if (!c.getDisciplinas().contains(disciplina)) {
                    c.getDisciplinas().add(disciplina);
                }
            });
        }
    }

    private DisciplinaDTO toDTO(Disciplina disciplina) {
        DisciplinaDTO dto = new DisciplinaDTO();
        dto.setId(disciplina.getId());
        dto.setNome(disciplina.getNome());
        dto.setDuracao(disciplina.getDuracao());

        if (disciplina.getCursos() != null) {
            List<CursoResumoDTO> cursos = disciplina.getCursos().stream().map(c -> {
                CursoResumoDTO cr = new CursoResumoDTO();
                cr.setId(c.getId());
                cr.setNome(c.getNome());
                cr.setDuracao(c.getDuracao());
                return cr;
            }).toList();

            dto.setCursos(cursos);
        }

        return dto;
    }
}
