package com.mazenscode.checkout.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;

public class CheckoutRequest {

    @NotBlank
    private String billingName;

    @Email
    private String billingEmail;

    @NotBlank
    private String billingPhone;

    @NotBlank
    private String billingAddress;

    @NotBlank
    private String shippingName;

    @NotBlank
    private String shippingPhone;

    @NotBlank
    private String shippingAddress;

    public @NotBlank String getBillingName() {
        return billingName;
    }

    public void setBillingName(@NotBlank String billingName) {
        this.billingName = billingName;
    }

    public @Email String getBillingEmail() {
        return billingEmail;
    }

    public void setBillingEmail(@Email String billingEmail) {
        this.billingEmail = billingEmail;
    }

    public @NotBlank String getBillingPhone() {
        return billingPhone;
    }

    public void setBillingPhone(@NotBlank String billingPhone) {
        this.billingPhone = billingPhone;
    }

    public @NotBlank String getBillingAddress() {
        return billingAddress;
    }

    public void setBillingAddress(@NotBlank String billingAddress) {
        this.billingAddress = billingAddress;
    }

    public @NotBlank String getShippingName() {
        return shippingName;
    }

    public void setShippingName(@NotBlank String shippingName) {
        this.shippingName = shippingName;
    }

    public @NotBlank String getShippingPhone() {
        return shippingPhone;
    }

    public void setShippingPhone(@NotBlank String shippingPhone) {
        this.shippingPhone = shippingPhone;
    }

    public @NotBlank String getShippingAddress() {
        return shippingAddress;
    }

    public void setShippingAddress(@NotBlank String shippingAddress) {
        this.shippingAddress = shippingAddress;
    }

}
