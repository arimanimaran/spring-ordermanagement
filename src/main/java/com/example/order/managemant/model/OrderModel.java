package com.example.order.managemant.model;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
@Entity
public class OrderModel {
                
      private Long costumerId;

    private Long productId;

     private Integer quantity;

       private String Status;
}
