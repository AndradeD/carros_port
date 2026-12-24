package br.com.danielandrade.carros.repository;
import br.com.danielandrade.carros.domain.Brand;
import org.springframework.data.jpa.repository.JpaRepository;
public interface BrandRepository extends JpaRepository<Brand,Long>{}
