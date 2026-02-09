package com.example.cursosdisciplinas.service;

import com.example.cursosdisciplinas.dto.CursoCreateUpdateDTO;
import com.example.cursosdisciplinas.dto.CursoDTO;
import com.example.cursosdisciplinas.dto.CursoSimplesDTO;
import com.example.cursosdisciplinas.dto.DisciplinaResumoDTO;
import com.example.cursosdisciplinas.entity.Curso;
import com.example.cursosdisciplinas.entity.Disciplina;
import com.example.cursosdisciplinas.repository.CursoRepository;
import com.example.cursosdisciplinas.repository.DisciplinaRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
public class CursoService {

    private final CursoRepository cursoRepository;
    private final DisciplinaRepository disciplinaRepository;

    public CursoService(CursoRepository cursoRepository,
                        DisciplinaRepository disciplinaRepository) {
        this.cursoRepository = cursoRepository;
        this.disciplinaRepository = disciplinaRepository;
    }

    public List<CursoSimplesDTO> findAllNormal() {
        return cursoRepository.findAll().stream().map(c -> {
            CursoSimplesDTO dto = new CursoSimplesDTO();
            dto.setId(c.getId());
            dto.setNome(c.getNome());
            dto.setDuracao(c.getDuracao());
            return dto;
        }).toList();
    }

    public List<CursoDTO> findAll() {
        return cursoRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public CursoDTO findById(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso nao encontrado"));
        return toDTO(curso);
    }

    public CursoDTO create(CursoCreateUpdateDTO dto) {
        Curso curso = new Curso();
        copyDtoToEntity(dto, curso);
        return toDTO(cursoRepository.save(curso));
    }

    public CursoDTO update(Long id, CursoCreateUpdateDTO dto) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso nao encontrado"));

        copyDtoToEntity(dto, curso);
        return toDTO(cursoRepository.save(curso));
    }

    @Transactional
    public void delete(Long id) {
        Curso curso = cursoRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Curso nao encontrado"));

        if (curso.getDisciplinas() != null) {
            curso.getDisciplinas().forEach(d -> d.getCursos().remove(curso));
            curso.getDisciplinas().clear();
        }

        cursoRepository.delete(curso);
    }

    private void copyDtoToEntity(CursoCreateUpdateDTO dto, Curso curso) {
        curso.setNome(dto.getNome());
        curso.setDuracao(dto.getDuracao());

        if (dto.getDisciplinasIds() != null) {
            List<Disciplina> disciplinas = disciplinaRepository.findAllById(dto.getDisciplinasIds());
            disciplinas.forEach(d -> {
                if (d.getCursos() == null) {
                    d.setCursos(new ArrayList<>());
                }
                if (!d.getCursos().contains(curso)) {
                    d.getCursos().add(curso);
                }
            });
            curso.setDisciplinas(disciplinas);
        }
    }

    private CursoDTO toDTO(Curso curso) {
        CursoDTO dto = new CursoDTO();
        dto.setId(curso.getId());
        dto.setNome(curso.getNome());
        dto.setDuracao(curso.getDuracao());

        if (curso.getDisciplinas() != null) {
            List<DisciplinaResumoDTO> disciplinas = curso.getDisciplinas().stream().map(d -> {
                DisciplinaResumoDTO dr = new DisciplinaResumoDTO();
                dr.setId(d.getId());
                dr.setNome(d.getNome());
                dr.setDuracao(d.getDuracao());
                return dr;
            }).toList();

            dto.setDisciplinas(disciplinas);
        }

        return dto;
    }
}
