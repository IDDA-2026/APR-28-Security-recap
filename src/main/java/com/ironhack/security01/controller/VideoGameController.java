package com.ironhack.security01.controller;

import com.ironhack.security01.model.VideoGame;
import com.ironhack.security01.repository.VideoGameRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/videogame")
public class VideoGameController {

    @Autowired
    private VideoGameRepository videoGameRepository;

    @GetMapping
    public List<VideoGame> getAllVideoGames() {
        return videoGameRepository.findAll();
    }

    @GetMapping("/{id}")
    public VideoGame getVideoGameById(@PathVariable Long id) {
        return videoGameRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Video game not found with id: " + id));
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public VideoGame createVideoGame(@RequestBody VideoGame videoGame) {
        return videoGameRepository.save(videoGame);
    }

    @PutMapping("/{id}")
    public VideoGame updateVideoGame(@PathVariable Long id, @RequestBody VideoGame videoGame) {
        videoGame.setId(id);
        return videoGameRepository.save(videoGame);
    }

    @DeleteMapping("/{id}")
    @PreAuthorize("hasRole('ADMIN')")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteVideoGame(@PathVariable Long id) {
        videoGameRepository.deleteById(id);
    }
}
