package ism.mae.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@Builder
public class Produit {
      private int id;
      private String name;
      private double qteStock;
      private double pu;
      private  Categorie categorie;
      

}
