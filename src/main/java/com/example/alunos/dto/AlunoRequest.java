package com.example.alunos.dto;

import java.time.LocalDate;
import java.util.List;

public record AlunoRequest(
        String nome,
        LocalDate dataNascimento,
        String telefone,
        List<MatriculaDTO> matriculas
) {}
