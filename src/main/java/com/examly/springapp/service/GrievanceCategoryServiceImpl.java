package com.examly.springapp.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.GrievanceCategory;
import com.examly.springapp.repository.GrievanceCategoryRepository;

@Service
public class GrievanceCategoryServiceImpl implements GrievanceCategoryService {

    @Autowired
    private GrievanceCategoryRepository repository;

    @Override
    public GrievanceCategory addCategory(GrievanceCategory category) {
        return repository.save(category);
    }

    @Override
    public List<GrievanceCategory> getAllCategories() {
        return repository.findAll();
    }

    @Override
    public GrievanceCategory getCategoryById(Long id) {
        return repository.findById(id)
                .orElseThrow(NoSuchElementException::new);
    }

    @Override
    public GrievanceCategory updateCategory(Long id, GrievanceCategory category) {
        GrievanceCategory existing = getCategoryById(id);

        existing.setCategoryName(category.getCategoryName());
        existing.setDescription(category.getDescription());

        return repository.save(existing);
    }

    @Override
    public List<GrievanceCategory> searchCategories(String keyword) {
        return repository.findByCategoryNameContainingIgnoreCase(keyword);
    }
}
