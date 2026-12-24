package br.com.danielandrade.carros.domain;
import jakarta.persistence.*;
@Entity @Table(name="brand") public class Brand{@Id @GeneratedValue(strategy=GenerationType.IDENTITY) public Long id; public String name; @Column(name="origin_country") public String originCountry; @Column(name="origin_currency") public String originCurrency; @Column(name="founded_year") public Integer foundedYear; public String history;}
