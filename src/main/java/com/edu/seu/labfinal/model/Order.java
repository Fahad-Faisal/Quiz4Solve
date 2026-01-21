package com.edu.seu.labfinal.model;

import lombok.*;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDateTime;

@Document
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Order {
    @Id
    private String id;
    private String customerName;
    private String productItem;
    private int quantity;
    private int total;
    private String status;
    @CreatedDate
    private LocalDateTime dateTime;

}
