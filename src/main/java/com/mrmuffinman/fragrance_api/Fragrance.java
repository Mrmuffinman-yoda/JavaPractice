package com.mrmuffinman.fragrance_api;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name="fragrances")
@Getter
@Setter
public class Fragrance {

  private String name;
  private String brand;
  private Double rating;
  private String personalOpinion;

  public Fragrance() {}

  public Fragrance(String name, String brand, Double rating, String personalOpinion ){
    this.name = name;
    this.brand = brand;
    this.rating = rating;
    this.personalOpinion = personalOpinion;
  }

}
