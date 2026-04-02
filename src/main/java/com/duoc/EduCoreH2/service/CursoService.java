package com.duoc.EduCoreH2.service;

import com.duoc.EduCoreH2.model.Curso;
import com.duoc.EduCoreH2.repository.CursoRepository;
import org.springframework.stereotype.Service;
import java.util.List;
import java.util.Optional;

@Service
public class CursoService {
    private final CursoRepository cursoRepository;

    public CursoService(CursoRepository cursoRepository) {
        this.cursoRepository = cursoRepository;
    }

    // GET
    public List<Curso> obtenerCursos() {
        return cursoRepository.findAll();
    }

    // BUSCAR POR ID
    public Curso buscarPorId(Integer id) {
        Optional<Curso> curso = cursoRepository.findById(id);
        return curso.orElse(null);
    }

    public Curso guardarCurso(Curso curso) {
        return cursoRepository.save(curso);
    }

    public Curso updateCurso(Curso curso){
        return cursoRepository.save(curso);
    }

    public boolean existePorId(Integer id) {
        return cursoRepository.existsById(id);
    }

    // Eliminar
    public void eliminarCurso(Integer id) {
        cursoRepository.deleteById(id);
    }
}
