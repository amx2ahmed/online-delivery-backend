/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._005_dto;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.NotNull;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * //author victus
 */
//Embeddable
public class DistancePricePK implements Serializable {

    //Basic(optional = false)
    //NotNull
    //Column(name = "distance_id")
    private int distanceId;
    //Basic(optional = false)
    //NotNull
    //Column(name = "effective_date")
    //Temporal(TemporalType.DATE)
    private Date effectiveDate;

    public DistancePricePK() {
    }

    public DistancePricePK(int distanceId, Date effectiveDate) {
        this.distanceId = distanceId;
        this.effectiveDate = effectiveDate;
    }

    public int getDistanceId() {
        return distanceId;
    }

    public void setDistanceId(int distanceId) {
        this.distanceId = distanceId;
    }

    public Date getEffectiveDate() {
        return effectiveDate;
    }

    public void setEffectiveDate(Date effectiveDate) {
        this.effectiveDate = effectiveDate;
    }

    //Override
    public int hashCode() {
        int hash = 0;
        hash += (int) distanceId;
        hash += (effectiveDate != null ? effectiveDate.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof DistancePricePK)) {
            return false;
        }
        DistancePricePK other = (DistancePricePK) object;
        if (this.distanceId != other.distanceId) {
            return false;
        }
        if ((this.effectiveDate == null && other.effectiveDate != null) || (this.effectiveDate != null && !this.effectiveDate.equals(other.effectiveDate))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.DistancePricePK[ distanceId=" + distanceId + ", effectiveDate=" + effectiveDate + " ]";
    }
    
}
