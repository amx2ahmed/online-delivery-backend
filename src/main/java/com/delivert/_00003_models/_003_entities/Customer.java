/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._003_entities;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "customer")
@NamedQueries({
    @NamedQuery(name = "Customer.findAll", query = "SELECT c FROM Customer c"),
    @NamedQuery(name = "Customer.findByCustomerId", query = "SELECT c FROM Customer c WHERE c.customerId = :customerId"),
    @NamedQuery(name = "Customer.findByCustFName", query = "SELECT c FROM Customer c WHERE c.custFName = :custFName"),
    @NamedQuery(name = "Customer.findByCustLName", query = "SELECT c FROM Customer c WHERE c.custLName = :custLName"),
    @NamedQuery(name = "Customer.findByCustEmail", query = "SELECT c FROM Customer c WHERE c.custEmail = :custEmail"),
    @NamedQuery(name = "Customer.findByCustPassword", query = "SELECT c FROM Customer c WHERE c.custPassword = :custPassword"),
    @NamedQuery(name = "Customer.findByCustAddressCity", query = "SELECT c FROM Customer c WHERE c.custAddressCity = :custAddressCity"),
    @NamedQuery(name = "Customer.findByCustAddressInfo", query = "SELECT c FROM Customer c WHERE c.custAddressInfo = :custAddressInfo")})
public class Customer implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "customer_id")
    private Integer customerId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "cust_f_name")
    private String custFName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "cust_l_name")
    private String custLName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "cust_email")
    private String custEmail;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "cust_password")
    private String custPassword;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 150)
    @Column(name = "cust_address_city")
    private String custAddressCity;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "cust_address_info")
    private String custAddressInfo;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "customer")
    private List<CustomerPhones> customerPhonesList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "customerId")
    private List<Feedback> feedbackList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "customerId")
    private List<Orders> ordersList;

    public Customer() {
    }

    public Customer(Integer customerId) {
        this.customerId = customerId;
    }

    public Customer(Integer customerId, String custFName, String custLName, String custEmail, String custPassword, String custAddressCity, String custAddressInfo) {
        this.customerId = customerId;
        this.custFName = custFName;
        this.custLName = custLName;
        this.custEmail = custEmail;
        this.custPassword = custPassword;
        this.custAddressCity = custAddressCity;
        this.custAddressInfo = custAddressInfo;
    }

    public Integer getCustomerId() {
        return customerId;
    }

    public void setCustomerId(Integer customerId) {
        this.customerId = customerId;
    }

    public String getCustFName() {
        return custFName;
    }

    public void setCustFName(String custFName) {
        this.custFName = custFName;
    }

    public String getCustLName() {
        return custLName;
    }

    public void setCustLName(String custLName) {
        this.custLName = custLName;
    }

    public String getCustEmail() {
        return custEmail;
    }

    public void setCustEmail(String custEmail) {
        this.custEmail = custEmail;
    }

    public String getCustPassword() {
        return custPassword;
    }

    public void setCustPassword(String custPassword) {
        this.custPassword = custPassword;
    }

    public String getCustAddressCity() {
        return custAddressCity;
    }

    public void setCustAddressCity(String custAddressCity) {
        this.custAddressCity = custAddressCity;
    }

    public String getCustAddressInfo() {
        return custAddressInfo;
    }

    public void setCustAddressInfo(String custAddressInfo) {
        this.custAddressInfo = custAddressInfo;
    }

    public List<CustomerPhones> getCustomerPhonesList() {
        return customerPhonesList;
    }

    public void setCustomerPhonesList(List<CustomerPhones> customerPhonesList) {
        this.customerPhonesList = customerPhonesList;
    }

    public List<Feedback> getFeedbackList() {
        return feedbackList;
    }

    public void setFeedbackList(List<Feedback> feedbackList) {
        this.feedbackList = feedbackList;
    }

    public List<Orders> getOrdersList() {
        return ordersList;
    }

    public void setOrdersList(List<Orders> ordersList) {
        this.ordersList = ordersList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (customerId != null ? customerId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Customer)) {
            return false;
        }
        Customer other = (Customer) object;
        if ((this.customerId == null && other.customerId != null) || (this.customerId != null && !this.customerId.equals(other.customerId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.Customer[ customerId=" + customerId + " ]";
    }
    
}
