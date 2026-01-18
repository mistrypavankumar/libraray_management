package com.pavan.LibManagement.services.impl;


import com.pavan.LibManagement.modal.Genre;
import com.pavan.LibManagement.repository.GenreRepository;
import com.pavan.LibManagement.services.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class GenreServiceImpl implements GenreService {

    @Autowired
    private GenreRepository genreRepository;

    @Override
    public Genre createGenre(Genre genre) {
        return genreRepository.save(genre);
    }
}
