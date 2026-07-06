package com.example.projappcarmaint;

public class FuelCompany {
    private String companyName;
    private Double superPrice;
    private Double premium;
    private Double regular;
    private Double diesel;

    public FuelCompany(String companyName, Double superPrice, Double premium, Double regular, Double diesel) {
        setCompanyName(companyName);
        setSuperPrice(superPrice);
        setPremium(premium);
        setRegular(regular);
        setDiesel(diesel);
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public Double getSuperPrice() {
        return superPrice;
    }

    public void setSuperPrice(Double superPrice) {
        this.superPrice = superPrice;
    }

    public Double getPremium() {
        return premium;
    }

    public void setPremium(Double premium) {
        this.premium = premium;
    }

    public Double getRegular() {
        return regular;
    }

    public void setRegular(Double regular) {
        this.regular = regular;
    }

    public Double getDiesel() {
        return diesel;
    }

    public void setDiesel(Double diesel) {
        this.diesel = diesel;
    }
}