package br.com.danielandrade.carros.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.danielandrade.carros.domain.CarModel;

public interface CarModelRepository extends JpaRepository<CarModel, Long> {

    List<CarModel> findByBrandId(Long brandId);

    List<CarModel> findByFipeBrandCode(String fipeBrandCode);

    java.util.Optional<CarModel> findByFipeBrandCodeAndFipeModelCode(String b, String m);
}
