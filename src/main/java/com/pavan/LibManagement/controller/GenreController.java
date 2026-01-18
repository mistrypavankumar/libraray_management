package com.pavan.LibManagement.controller;

import com.pavan.LibManagement.modal.Genre;
import com.pavan.LibManagement.services.GenreService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/genres")
public class GenreController {

    @Autowired
    private GenreService genreService;

    @PostMapping("/create")
    public ResponseEntity<Genre> addGenre(@RequestBody Genre genre){
        Genre createGenre = genreService.createGenre(genre);
        return ResponseEntity.ok(createGenre);
    }
}
