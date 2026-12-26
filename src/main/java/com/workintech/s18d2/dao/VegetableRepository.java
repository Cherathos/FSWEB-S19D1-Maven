
package com.workintech.s18d2.dao;

import com.workintech.s18d2.entity.Vegetable;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VegetableRepository extends JpaRepository<Vegetable, Long> {

    // Fiyatı artan sırada
    List<Vegetable> findAllByOrderByPriceAsc();

    // Fiyatı azalan sırada
    List<Vegetable> findAllByOrderByPriceDesc();

    // İsmi, gönderilen parametreyi içeren kayıtlar
    List<Vegetable> findByNameContaining(String name);
}
