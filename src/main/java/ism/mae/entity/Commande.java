package ism.mae.entity;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;
import java.util.ArrayList;
import java.util.List;


@Getter
@Setter
@Builder
@ToString
public class Commande {
  

   private int id;
   private double montantTotal;

   @Builder.Default
   private List<LigneCommande> lignes = new ArrayList<>();

}
