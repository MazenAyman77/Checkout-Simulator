package com.mazenscode.checkout.entity;

import jakarta.persistence.Entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BillingShipping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String billingName;
    private String billingEmail;
    private String billingPhone;
    private String billingAddress;

    private String shippingName;
    private String shippingPhone;
    private String shippingAddress;

    private String deliveryMethod;

    @OneToOne
    @JoinColumn(name = "order_id")
    private Order order;
}
