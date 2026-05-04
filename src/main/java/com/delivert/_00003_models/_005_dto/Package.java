/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._005_dto;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

/**
 *
 * //author victus
 */
//Entity
//Table(name = "package")
//NamedQueries({
    //NamedQuery(name = "Package.findAll", query = "SELECT p FROM Package p")})
public class Package implements Serializable {

    private static final long serialVersionUID = 1L;
    //Id
    //GeneratedValue(strategy = GenerationType.IDENTITY)
    //Basic(optional = false)
    //Column(name = "package_id")
    private Integer packageId;
    //Size(max = 100)
    //Column(name = "dimension")
    private String dimension;
    //Size(max = 300)
    //Column(name = "content_description")
    private String contentDescription;
    // //Max(value=?)  //Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    //Basic(optional = false)
    //NotNull
    //Column(name = "weight")
    private BigDecimal weight;
    //OneToMany(cascade = CascadeType.ALL, mappedBy = "package1")
    private List<Delivery> deliveryList;
    //JoinColumn(name = "order_id", referencedColumnName = "order_id")
    //ManyToOne(optional = false)
    private Orders orders;
    //OneToMany(cascade = CascadeType.ALL, mappedBy = "package1")
    private List<PackageStatus> packageStatusList;
    //OneToMany(cascade = CascadeType.ALL, mappedBy = "package1")
    private List<Feedback> feedbackList;

    public Package() {
    }

    public Package(Integer packageId) {
        this.packageId = packageId;
    }

    public Package(Integer packageId, BigDecimal weight) {
        this.packageId = packageId;
        this.weight = weight;
    }

    public Integer getPackageId() {
        return packageId;
    }

    public void setPackageId(Integer packageId) {
        this.packageId = packageId;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getContentDescription() {
        return contentDescription;
    }

    public void setContentDescription(String contentDescription) {
        this.contentDescription = contentDescription;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    public List<Delivery> getDeliveryList() {
        return deliveryList;
    }

    public void setDeliveryList(List<Delivery> deliveryList) {
        this.deliveryList = deliveryList;
    }

    public Orders getOrders() {
        return orders;
    }

    public void setOrders(Orders orders) {
        this.orders = orders;
    }

    public List<PackageStatus> getPackageStatusList() {
        return packageStatusList;
    }

    public void setPackageStatusList(List<PackageStatus> packageStatusList) {
        this.packageStatusList = packageStatusList;
    }

    public List<Feedback> getFeedbackList() {
        return feedbackList;
    }

    public void setFeedbackList(List<Feedback> feedbackList) {
        this.feedbackList = feedbackList;
    }

    //Override
    public int hashCode() {
        int hash = 0;
        hash += (packageId != null ? packageId.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Package)) {
            return false;
        }
        Package other = (Package) object;
        if ((this.packageId == null && other.packageId != null) || (this.packageId != null && !this.packageId.equals(other.packageId))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.Package[ packageId=" + packageId + " ]";
    }
    
}
