package br.com.danielandrade.carros.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table(name = "car_model")
public class CarModel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "brand_id")
    public Brand brand;
    public String name;
    public String segment;
    @Column(name = "production_years")
    public String productionYears;
    public String description;
    @Column(name = "fipe_brand_code")
    public String fipeBrandCode;
    @Column(name = "fipe_model_code")
    public String fipeModelCode;
}
