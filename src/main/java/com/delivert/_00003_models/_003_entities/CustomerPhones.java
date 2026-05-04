/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._003_entities;

import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import java.io.Serializable;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "customer_phones")
@NamedQueries({
    @NamedQuery(name = "CustomerPhones.findAll", query = "SELECT c FROM CustomerPhones c"),
    @NamedQuery(name = "CustomerPhones.findByCustomerId", query = "SELECT c FROM CustomerPhones c WHERE c.customerPhonesPK.customerId = :customerId"),
    @NamedQuery(name = "CustomerPhones.findByPhoneNumber", query = "SELECT c FROM CustomerPhones c WHERE c.customerPhonesPK.phoneNumber = :phoneNumber")})
public class CustomerPhones implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected CustomerPhonesPK customerPhonesPK;
    @JoinColumn(name = "customer_id", referencedColumnName = "customer_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Customer customer;

    public CustomerPhones() {
    }

    public CustomerPhones(CustomerPhonesPK customerPhonesPK) {
        this.customerPhonesPK = customerPhonesPK;
    }

    public CustomerPhones(int customerId, String phoneNumber) {
        this.customerPhonesPK = new CustomerPhonesPK(customerId, phoneNumber);
    }

    public CustomerPhonesPK getCustomerPhonesPK() {
        return customerPhonesPK;
    }

    public void setCustomerPhonesPK(CustomerPhonesPK customerPhonesPK) {
        this.customerPhonesPK = customerPhonesPK;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (customerPhonesPK != null ? customerPhonesPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof CustomerPhones)) {
            return false;
        }
        CustomerPhones other = (CustomerPhones) object;
        if ((this.customerPhonesPK == null && other.customerPhonesPK != null) || (this.customerPhonesPK != null && !this.customerPhonesPK.equals(other.customerPhonesPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.CustomerPhones[ customerPhonesPK=" + customerPhonesPK + " ]";
    }
    
}
