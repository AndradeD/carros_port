package br.com.danielandrade.carros.repository;
import br.com.danielandrade.carros.domain.CarModel;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
public interface CarModelRepository extends JpaRepository<CarModel,Long>{List<CarModel> findByBrandId(Long brandId);}
