package com.example.cursosdisciplinas.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class CursoCreateUpdateDTO {

    private String nome;
    private Integer duracao;

    private List<Long> disciplinasIds;
}
