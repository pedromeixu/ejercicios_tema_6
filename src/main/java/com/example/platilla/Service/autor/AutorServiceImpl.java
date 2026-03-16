package com.example.platilla.Service.autor;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.platilla.Model.autor.Autor;
import com.example.platilla.Repository.autor.AutorRepository;

@Service
public class AutorServiceImpl implements AutorService {

    @Autowired
    private AutorRepository autorRepository;

    @Override
    public List<Autor> getAllAutores() {
        return autorRepository.findAll();
    }

    @Override
    public Autor getAutorById(Long id) {
        return autorRepository.findById(id).orElse(null);
    }

    @Override
    public void guardarAutor(Autor autor) {
        autorRepository.save(autor);
    }

    @Override
    public void eliminarAutor(Long id) {
        autorRepository.deleteById(id);
    }
}
