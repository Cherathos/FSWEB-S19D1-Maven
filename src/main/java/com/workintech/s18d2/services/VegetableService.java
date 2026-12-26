
package com.workintech.s18d2.services;

import com.workintech.s18d2.entity.Vegetable;
import java.util.List;
import java.util.Optional;

public interface VegetableService {

    List<Vegetable> findAll();

    Optional<Vegetable> findById(Long id);

    List<Vegetable> findAllByOrderByPriceAsc();

    List<Vegetable> findAllByOrderByPriceDesc();

    List<Vegetable> findByNameContaining(String name);

    Vegetable save(Vegetable vegetable);

    void deleteById(Long id);
}
