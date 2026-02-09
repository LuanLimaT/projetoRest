package com.example.cursosdisciplinas.dto;

import lombok.Getter;
import lombok.Setter;

import java.util.List;

@Getter
@Setter
public class DisciplinaCreateUpdateDTO {

    private String nome;
    private Integer duracao;

    private List<Long> cursosIds;
}
