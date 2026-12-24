package br.com.danielandrade.carros.domain;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "brand")
public class Brand {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    public Long id;
    public String name;
    @Column(name = "origin_country")
    public String originCountry;
    @Column(name = "origin_currency")
    public String originCurrency;
    @Column(name = "founded_year")
    public Integer foundedYear;
    public String history;
    @Column(name = "fipe_code")
    public String fipeCode;
}
