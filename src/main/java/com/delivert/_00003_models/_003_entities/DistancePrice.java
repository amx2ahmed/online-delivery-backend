/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._003_entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.Date;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "distance_price")
@NamedQueries({
    @NamedQuery(name = "DistancePrice.findAll", query = "SELECT d FROM DistancePrice d"),
    @NamedQuery(name = "DistancePrice.findByDistanceId", query = "SELECT d FROM DistancePrice d WHERE d.distancePricePK.distanceId = :distanceId"),
    @NamedQuery(name = "DistancePrice.findByEffectiveDate", query = "SELECT d FROM DistancePrice d WHERE d.distancePricePK.effectiveDate = :effectiveDate"),
    @NamedQuery(name = "DistancePrice.findByPrice", query = "SELECT d FROM DistancePrice d WHERE d.price = :price")})
public class DistancePrice implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected DistancePricePK distancePricePK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "price")
    private BigDecimal price;
    @JoinColumn(name = "distance_id", referencedColumnName = "distance_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Distance distance;

    public DistancePrice() {
    }

    public DistancePrice(DistancePricePK distancePricePK) {
        this.distancePricePK = distancePricePK;
    }

    public DistancePrice(DistancePricePK distancePricePK, BigDecimal price) {
        this.distancePricePK = distancePricePK;
        this.price = price;
    }

    public DistancePrice(int distanceId, Date effectiveDate) {
        this.distancePricePK = new DistancePricePK(distanceId, effectiveDate);
    }

    public DistancePricePK getDistancePricePK() {
        return distancePricePK;
    }

    public void setDistancePricePK(DistancePricePK distancePricePK) {
        this.distancePricePK = distancePricePK;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public Distance getDistance() {
        return distance;
    }

    public void setDistance(Distance distance) {
        this.distance = distance;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (distancePricePK != null ? distancePricePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DistancePrice)) {
            return false;
        }
        DistancePrice other = (DistancePrice) object;
        if ((this.distancePricePK == null && other.distancePricePK != null) || (this.distancePricePK != null && !this.distancePricePK.equals(other.distancePricePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.DistancePrice[ distancePricePK=" + distancePricePK + " ]";
    }
    
}
