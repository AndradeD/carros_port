package br.com.danielandrade.carros.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import br.com.danielandrade.carros.domain.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {

    java.util.Optional<Brand> findByFipeCode(String fipeCode);

    java.util.Optional<Brand> findByNameIgnoreCase(String name);
}
