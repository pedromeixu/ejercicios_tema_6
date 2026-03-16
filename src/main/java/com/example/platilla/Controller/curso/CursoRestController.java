package com.example.platilla.Controller.curso;

import java.util.List;
import java.util.stream.Collectors;

import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import com.example.platilla.DTO.CursoDTO;
import com.example.platilla.Model.curso.Curso;
import com.example.platilla.Service.cursos.CursosOnlineService;

@RestController
@RequestMapping("/api/cursos")
public class CursoRestController {

    @Autowired
    private CursosOnlineService cursoService;

    @Autowired
    private ModelMapper modelMapper;

    @GetMapping
    public List<CursoDTO> getCursos() {
        return cursoService.getAllCursos()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    @PostMapping
    public CursoDTO crearCurso(@RequestBody CursoDTO dto) {
        Curso curso = convertToEntity(dto);
        cursoService.nuevoCurso(curso);
        return convertToDTO(curso);
    }

    private CursoDTO convertToDTO(Curso curso) {
        CursoDTO dto = modelMapper.map(curso, CursoDTO.class);
        dto.setNombreAutor(curso.getAutor().getNombre());
        return dto;
    }

    private Curso convertToEntity(CursoDTO dto) {
        Curso curso = modelMapper.map(dto, Curso.class);

        // Asignar autor por defecto o por ID si lo añades al DTO
        curso.setAutor(cursoService.getAutorPorDefecto());

        return curso;
    }
}
