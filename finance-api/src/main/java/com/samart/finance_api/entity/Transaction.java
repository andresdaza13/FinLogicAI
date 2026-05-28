package com.samart.finance_api.entity;


import java.math.BigDecimal;
import java.time.LocalDate;

import jakarta.persistence.Entity;
import jakarta.persistence.Enumerated;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "transactions")
@AllArgsConstructor
@NoArgsConstructor
@Data
public class Transaction {
    //quiero un id para cada transaccion, una descripcion, un tipo (ingreso o gasto), un monto, una categoria y una fecha
    //en la tabla va a ser una llave primaria el id, el sistema asigna un id unico a cada transaccion, la descripcion es un texto, el tipo es un enum (ingreso o gasto), el monto es un numero decimal, la categoria es un texto y la fecha es un string con formato yyyy-MM-dd
   @Id
@GeneratedValue(strategy = GenerationType.IDENTITY)
   
    private Long id;

    private String description;
    @Enumerated(jakarta.persistence.EnumType.STRING)
    private TransactionType type;
    private BigDecimal amount;
    @ManyToOne
    @JoinColumn(name = "category_id")
    private Category category;
    private LocalDate    date;

    
}
