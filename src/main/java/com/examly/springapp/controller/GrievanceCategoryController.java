package com.examly.springapp.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.service.GrievanceCategoryService;

@RestController
@RequestMapping("/api/grievance-categories")
public class GrievanceCategoryController {

    @Autowired
    private GrievanceCategoryService categoryService;

    @PostMapping
    public ResponseEntity<GrievanceCategory> addCategory(
            @RequestBody GrievanceCategory category) {

        return new ResponseEntity<>(
                categoryService.addCategory(category),
                HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GrievanceCategory>> getAllCategories() {
        return ResponseEntity.ok(
                categoryService.getAllCategories());
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<GrievanceCategory> getCategoryById(
            @PathVariable Long id) {

        return ResponseEntity.ok(
                categoryService.getCategoryById(id));
    }

    @PutMapping("/{id}")
    public ResponseEntity<GrievanceCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody GrievanceCategory category) {

        return ResponseEntity.ok(
                categoryService.updateCategory(id, category));
    }

    
    @GetMapping("/search/{keyword}")
    public ResponseEntity<List<GrievanceCategory>> search(
            @PathVariable String keyword) {

        return ResponseEntity.ok(
                categoryService.searchCategories(keyword));
    }
}
