
package com.workintech.s18d2.services;

import com.workintech.s18d2.dao.VegetableRepository;
import com.workintech.s18d2.entity.Vegetable;
import com.workintech.s18d2.exceptions.PlantException;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class VegetableServiceImpl implements VegetableService {

    private final VegetableRepository vegetableRepository;

    public VegetableServiceImpl(VegetableRepository vegetableRepository) {
        this.vegetableRepository = vegetableRepository;
    }

    @Override
    public List<Vegetable> findAll() {
        return vegetableRepository.findAll();
    }

    @Override
    public Optional<Vegetable> findById(Long id) {
        return vegetableRepository.findById(id);
    }

    @Override
    public List<Vegetable> findAllByOrderByPriceAsc() {
        return vegetableRepository.findAllByOrderByPriceAsc();
    }

    @Override
    public List<Vegetable> findAllByOrderByPriceDesc() {
        return vegetableRepository.findAllByOrderByPriceDesc();
    }

    @Override
    public List<Vegetable> findByNameContaining(String name) {
        return vegetableRepository.findByNameContaining(name);
    }

    @Override
    public Vegetable save(Vegetable vegetable) {
        if (vegetable.getId() != null) {
            vegetableRepository.findById(vegetable.getId())
                    .orElseThrow(() ->
                            new PlantException(
                                    "Vegetable not found with id: " + vegetable.getId()
                            ));
        }

        return vegetableRepository.save(vegetable);
    }

    @Override
    public void deleteById(Long id) {
        vegetableRepository.deleteById(id);
    }
}
