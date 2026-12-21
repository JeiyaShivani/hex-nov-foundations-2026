package com.model;
import com.model.Product;
public class Review3 {

    int id;
    int rating;
    String rating_text;
    Product product;

    @Override
    public String toString() {
        return "Review3{" +
                "id=" + id +
                ", rating=" + rating +
                ", rating_text='" + rating_text + '\'' +
                ", product=" + product +
                '}';
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public int getRating() {
        return rating;
    }

    public void setRating(int rating) {
        this.rating = rating;
    }

    public String getRating_text() {
        return rating_text;
    }

    public void setRating_text(String rating_text) {
        this.rating_text = rating_text;
    }

    public Product getProduct() {
        return product;
    }

    public void setProduct(Product product) {
        this.product = product;
    }
}
