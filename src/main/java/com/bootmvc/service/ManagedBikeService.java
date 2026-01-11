package com.bootmvc.service;

import com.bootmvc.entities.Bike;
import com.bootmvc.repositories.BikeRepository;
import jakarta.transaction.Transactional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ManagedBikeService {
    @Autowired
    private BikeRepository bikeRepository;

    @Transactional
    public List<Bike> getBikes() {
        return bikeRepository.findAll();
    }
}
