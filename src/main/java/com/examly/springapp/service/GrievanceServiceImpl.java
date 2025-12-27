package com.examly.springapp.service;

import java.util.List;
import java.util.NoSuchElementException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.examly.springapp.model.Grievance;
import com.examly.springapp.repository.GrievanceRepository;

@Service
public class GrievanceServiceImpl implements GrievanceService {

    @Autowired
    private GrievanceRepository grievanceRepository;

    @Override
    public Grievance addGrievance(Grievance grievance) {
        return grievanceRepository.save(grievance);
    }

    @Override
    public List<Grievance> getAllGrievances() {
        return grievanceRepository.findAll();
    }

    @Override
    public Grievance getGrievanceById(Long id) {
        return grievanceRepository.findById(id)
                .orElseThrow(NoSuchElementException::new);
    }

    @Override
    public Grievance updateGrievance(Long id, Grievance grievance) {
        Grievance existing = getGrievanceById(id);

        existing.setTitle(grievance.getTitle());
        existing.setDescription(grievance.getDescription());
        existing.setPriority(grievance.getPriority());

        return grievanceRepository.save(existing);
    }

    @Override
    public void deleteGrievance(Long id) {
        grievanceRepository.deleteById(id);
    }
}
