package com.mrmuffinman.fragrance_api;
import jakarta.persistence.*;

@Entity
@Table(name="fragrances")
public class Fragrance {

  private String name;
  private String brand;
  private Double rating;
  private String PersonalOpinion;

  public Fragrance() {}

  public Fragrance(String name, String brand, Double rating, String PersonalOpinion ){
    this.name = name;
    this.brand = brand;
    this.rating = rating;
    this.PersonalOpinion = PersonalOpinion;
  }

  public String getName(){ return name; }
  public void setName(String name){ this.name = name; }

  public String getBrand(){ return brand; }
  public void setBrand(String brand){ this.brand = brand; }

  public Double getRating(){ return rating; }
  public void setRating(Double rating){ this.rating = rating; }

  public String getOpinion(){ return PersonalOpinion; }
  public void setOpinion(String opinion){ this.PersonalOpinion = opinion; }

}
