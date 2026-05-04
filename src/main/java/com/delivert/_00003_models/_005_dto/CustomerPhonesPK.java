/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._005_dto;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;

/**
 *
 * //author victus
 */
//Embeddable
public class CustomerPhonesPK implements Serializable {

    //Basic(optional = false)
    //NotNull
    //Column(name = "customer_id")
    private int customerId;
    //Basic(optional = false)
    //NotNull
    //Size(min = 1, max = 30)
    //Column(name = "phone_number")
    private String phoneNumber;

    public CustomerPhonesPK() {
    }

    public CustomerPhonesPK(int customerId, String phoneNumber) {
        this.customerId = customerId;
        this.phoneNumber = phoneNumber;
    }

    public int getCustomerId() {
        return customerId;
    }

    public void setCustomerId(int customerId) {
        this.customerId = customerId;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }

    //Override
    public int hashCode() {
        int hash = 0;
        hash += (int) customerId;
        hash += (phoneNumber != null ? phoneNumber.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CustomerPhonesPK)) {
            return false;
        }
        CustomerPhonesPK other = (CustomerPhonesPK) object;
        if (this.customerId != other.customerId) {
            return false;
        }
        if ((this.phoneNumber == null && other.phoneNumber != null) || (this.phoneNumber != null && !this.phoneNumber.equals(other.phoneNumber))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.CustomerPhonesPK[ customerId=" + customerId + ", phoneNumber=" + phoneNumber + " ]";
    }
    
}
