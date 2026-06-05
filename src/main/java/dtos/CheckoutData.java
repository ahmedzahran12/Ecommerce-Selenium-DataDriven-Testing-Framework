package dtos;

import com.fasterxml.jackson.annotation.JsonInclude;

@JsonInclude(JsonInclude.Include.NON_NULL)
public class CheckoutData {

        private String email;
        private String password;
        private String product;
        private String country;

        public String getEmail() { return email; }
        public String getPassword() { return password; }
        public String getProduct() { return product; }
        public String getCountry() { return country; }

        public void setEmail(String email) { this.email = email; }
        public void setPassword(String password) { this.password = password; }
        public void setProduct(String product) { this.product = product; }
        public void setCountry(String country) { this.country = country; }

}
