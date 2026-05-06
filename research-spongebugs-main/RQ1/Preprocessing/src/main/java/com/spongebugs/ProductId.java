package com.sorald;
// Remove the @IdClass annoatation from here
public class ProductId implements java.io.Serializable {

    private Integer prodId;
    private Integer categoryId; // The property name should match

    public ProductId() {
    }

    public ProductId(Integer prodId, Integer categoryId) {
        this.prodId = prodId;
        this.categoryId = categoryId;
    }

    public Integer getProdId() {
        return this.prodId;
    }

    public void setProdId(Integer prodId) {
        this.prodId = prodId;
    }

    public Integer getCategoryId() {
        return categoryId;
    }

    public void setCategoryId(Integer categoryId) {
        this.categoryId = categoryId;
    }

    public boolean equals(Object other) {
        if ((this == other))
            return true;
        if ((other == null))
            return false;
        if (!(other instanceof ProductId))
            return false;
        ProductId castOther = (ProductId) other;

        return (this.getProdId() == castOther.getProdId())
                && (this.getCategoryId() == castOther.getCategoryId());
    }

    public int hashCode() {
        int result = 17;

        result = 37 * result + this.getProdId();
        result = 37 * result + this.getCategoryId();
        return result;
    }

}

