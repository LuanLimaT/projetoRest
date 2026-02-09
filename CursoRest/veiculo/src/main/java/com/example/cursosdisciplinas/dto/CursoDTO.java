package com.example.cursosdisciplinas.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CursoDTO {
    private Long id;
    private String nome;
    private Integer duracao;
    private List<DisciplinaResumoDTO> disciplinas;
}
