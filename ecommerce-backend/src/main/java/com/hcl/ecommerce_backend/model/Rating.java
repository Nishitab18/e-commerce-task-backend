package com.hcl.ecommerce_backend.model;

import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.*;

@Embeddable
public class Rating {

    @NotNull(message = "rating rate is required")
    @DecimalMin(value = "0.0", message = "rating cannot be below 0")
    @DecimalMax(value = "5.0", message = "rating cannot exceed 5")
    private Double rate;

    @NotNull(message = "rating count is required")
    @Min(value = 0, message = "count cannot be negative")
    private Integer count;

    public Rating() {
    }

    public Rating(Double rate, Integer count) {
        this.rate = rate;
        this.count = count;
    }

    public Double getRate() {
        return rate;
    }

    public void setRate(Double rate) {
        this.rate = rate;
    }

    public Integer getCount() {
        return count;
    }

    public void setCount(Integer count) {
        this.count = count;
    }
}
