package com.example.mobileappsignin;

public class LCarriers {
    private String CarrierID, CompanyName;

    public LCarriers(String carrierID, String companyName)
    {
        this.CarrierID = carrierID;
        this.CompanyName = companyName;
    }
    public String getCarrierID(){return CarrierID;}
    public String getCompanyName(){return CompanyName;}
}
