package com.example.demo.domain;

import com.example.demo.validators.ValidPartBounds;   // <-- added

import javax.persistence.*;
import javax.validation.constraints.Min;
import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

/**
 * Base class for Parts.
 * Includes minInv / maxInv for inventory bounds.
 */
@Entity
@ValidPartBounds
@Inheritance(strategy = InheritanceType.SINGLE_TABLE)
@DiscriminatorColumn(name = "part_type", discriminatorType = DiscriminatorType.INTEGER)
@Table(name = "Parts")
public abstract class Part implements Serializable {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO)
    private long id;

    private String name;

    @Min(value = 0, message = "Price value must be positive")
    private double price;

    // Use boxed Integers so nulls from DB won't crash; default to 0
    @Min(value = 0, message = "Inventory value must be positive")
    @Column(name = "inv")
    private Integer inv = 0;

    @Min(value = 0, message = "Min inventory must be positive")
    @Column(name = "min_inv")
    private Integer minInv = 0;

    @Min(value = 0, message = "Max inventory must be positive")
    @Column(name = "max_inv")
    private Integer maxInv = 0;

    @ManyToMany
    @JoinTable(
            name = "product_part",
            joinColumns = @JoinColumn(name = "part_id"),
            inverseJoinColumns = @JoinColumn(name = "product_id")
    )
    private Set<Product> products = new HashSet<>();

    public Part() { }

    public Part(String name, double price, int inv) {
        this.name = name;
        this.price = price;
        this.inv = inv;
    }

    public Part(String name, double price, int inv, int minInv, int maxInv) {
        this.name = name;
        this.price = price;
        this.inv = inv;
        this.minInv = minInv;
        this.maxInv = maxInv;
    }

    public Part(long id, String name, double price, int inv) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.inv = inv;
    }

    // --- getters & setters ---
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public Integer getInv() { return inv; }
    public void setInv(Integer inv) { this.inv = inv; }

    public Integer getMinInv() { return minInv; }
    public void setMinInv(Integer minInv) { this.minInv = minInv; }

    public Integer getMaxInv() { return maxInv; }
    public void setMaxInv(Integer maxInv) { this.maxInv = maxInv; }

    public Set<Product> getProducts() { return products; }
    public void setProducts(Set<Product> products) { this.products = products; }

    @Transient
    public boolean isInventoryBetweenMinMax() {
        // Defensive in case any are null
        int i = inv == null ? 0 : inv;
        int min = minInv == null ? 0 : minInv;
        int max = maxInv == null ? 0 : maxInv;
        return i >= min && i <= max;
    }

    @Override
    public String toString() { return this.name; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Part part = (Part) o;
        return id == part.id;
    }

    @Override
    public int hashCode() {
        return (int) (id ^ (id >>> 32));
    }
}
