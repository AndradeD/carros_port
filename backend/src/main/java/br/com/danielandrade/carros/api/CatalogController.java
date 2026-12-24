package br.com.danielandrade.carros.api;

import java.math.BigDecimal;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import br.com.danielandrade.carros.domain.Brand;
import br.com.danielandrade.carros.domain.CarModel;
import br.com.danielandrade.carros.repository.BrandRepository;
import br.com.danielandrade.carros.repository.CarModelRepository;
import br.com.danielandrade.carros.service.PriceService;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "http://localhost:5173")
public class CatalogController {

    private final BrandRepository brands;
    private final CarModelRepository models;
    private final PriceService prices;

    public CatalogController(BrandRepository b, CarModelRepository m, PriceService p) {
        brands = b;
        models = m;
        prices = p;
    }

    @GetMapping("/brands")
    public List<Brand> brands() {
        return brands.findAll();
    }

    @GetMapping("/brands/{id}/models")
    public List<Map<String, Object>> models(@PathVariable Long id) {
        return models.findByBrandId(id).stream().map(this::dto).toList();
    }

    @GetMapping("/models/{id}")
    public ResponseEntity<Map<String, Object>> model(@PathVariable Long id) {
        return models.findById(id).map(m -> ResponseEntity.ok(dto(m))).orElse(ResponseEntity.notFound().build());
    }

    /**
     * priceBrl temporário até ligar FIPE por código/ano (próxima sessão).
     */
    @GetMapping("/models/{id}/price")
    public ResponseEntity<Map<String, Object>> price(@PathVariable Long id, @RequestParam BigDecimal priceBrl, @RequestParam(defaultValue = "USD") String preferred) {
        return models.findById(id).map(m -> ResponseEntity.ok(prices.converted(priceBrl, m.brand.originCurrency, preferred))).orElse(ResponseEntity.notFound().build());
    }

    private Map<String, Object> dto(CarModel m) {
        Map<String, Object> d = new LinkedHashMap<>();
        d.put("id", m.id);
        d.put("name", m.name);
        d.put("segment", m.segment);
        d.put("productionYears", m.productionYears);
        d.put("description", m.description);
        d.put("brand", m.brand.name);
        d.put("originCountry", m.brand.originCountry);
        d.put("originCurrency", m.brand.originCurrency);
        return d;
    }
}
