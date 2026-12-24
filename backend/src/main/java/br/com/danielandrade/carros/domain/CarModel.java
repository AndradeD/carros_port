package br.com.danielandrade.carros.domain;
import jakarta.persistence.*;
@Entity @Table(name="car_model") public class CarModel{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; @ManyToOne(fetch=FetchType.LAZY) @JoinColumn(name="brand_id") public Brand brand; public String name; public String segment; @Column(name="production_years") public String productionYears; public String description; @Column(name="fipe_brand_code") public String fipeBrandCode; @Column(name="fipe_model_code") public String fipeModelCode;}
