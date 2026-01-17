package com.example.inventorysystem.model;


import jakarta.persistence.*;
import java.time.LocalDateTime;
import com.example.inventorysystem.enums.TransactionType;

@Entity
@Table(name = "stock_transaction")
public class StockTransaction {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long transactionId;

    @Enumerated(EnumType.STRING)
    @Column(nullable = false)
    private TransactionType type; // IN / OUT / EXPIRED

    @Column(nullable = false)
    private int quantity;

    @Column(nullable = false)
    private LocalDateTime transactionDate;


    @ManyToOne(optional = false)
    @JoinColumn(name = "product_id")
    private Product product;

    @ManyToOne(optional = false)
    @JoinColumn(name = "user_id")
    private User user;


    public StockTransaction() {}

    public StockTransaction(TransactionType type, int quantity,
                            Product product, User user) {
        this.type = type;
        this.quantity = quantity;
        this.product = product;
        this.user = user;
        this.transactionDate = LocalDateTime.now();
    }


    public Long getTransactionId() {
        return transactionId;
    }

    public TransactionType getType() {
        return type;
    }

    public void setType(TransactionType type) {
        this.type = type;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public Product getProduct() {
        return product;
    }

    public User getUser() {
        return user;
    }
}

