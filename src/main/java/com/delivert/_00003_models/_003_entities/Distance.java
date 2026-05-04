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
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "distance")
@NamedQueries({
    @NamedQuery(name = "Distance.findAll", query = "SELECT d FROM Distance d"),
    @NamedQuery(name = "Distance.findByDistanceId", query = "SELECT d FROM Distance d WHERE d.distanceId = :distanceId"),
    @NamedQuery(name = "Distance.findByDistanceKm", query = "SELECT d FROM Distance d WHERE d.distanceKm = :distanceKm")})
public class Distance implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "distance_id")
    private Integer distanceId;
    @Basic(optional = false)
    @NotNull
    @Column(name = "distance_km")
    private int distanceKm;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "distanceId")
    private List<Delivery> deliveryList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "distance")
    private List<DistancePrice> distancePriceList;

    public Distance() {
    }

    public Distance(Integer distanceId) {
        this.distanceId = distanceId;
    }

    public Distance(Integer distanceId, int distanceKm) {
        this.distanceId = distanceId;
        this.distanceKm = distanceKm;
    }

    public Integer getDistanceId() {
        return distanceId;
    }

    public void setDistanceId(Integer distanceId) {
        this.distanceId = distanceId;
    }

    public int getDistanceKm() {
        return distanceKm;
    }

    public void setDistanceKm(int distanceKm) {
        this.distanceKm = distanceKm;
    }

    public List<Delivery> getDeliveryList() {
        return deliveryList;
    }

    public void setDeliveryList(List<Delivery> deliveryList) {
        this.deliveryList = deliveryList;
    }

    public List<DistancePrice> getDistancePriceList() {
        return distancePriceList;
    }

    public void setDistancePriceList(List<DistancePrice> distancePriceList) {
        this.distancePriceList = distancePriceList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (distanceId != null ? distanceId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Distance)) {
            return false;
        }
        Distance other = (Distance) object;
        if ((this.distanceId == null && other.distanceId != null) || (this.distanceId != null && !this.distanceId.equals(other.distanceId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.Distance[ distanceId=" + distanceId + " ]";
    }
    
}
