package com.examly.springapp.controller;

import com.examly.springapp.model.Rating;
import com.examly.springapp.repository.RatingRepo;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/api/ratings")
public class RatingController {

    private final RatingRepo ratingRepo;

    public RatingController(RatingRepo ratingRepo) {
        this.ratingRepo = ratingRepo;
    }

    @PostMapping
    public ResponseEntity<Rating> createRating(@RequestBody Rating rating) {
        return new ResponseEntity<>(ratingRepo.save(rating), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<Rating>> getAllRatings() {
        return ResponseEntity.ok(ratingRepo.findAll());
    }
}
