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
public class PackageStatusPK implements Serializable {

    //Basic(optional = false)
    //NotNull
    //Column(name = "package_id")
    private int packageId;
    //Basic(optional = false)
    //NotNull
    //Column(name = "status_id")
    private int statusId;
    //Basic(optional = false)
    //NotNull
    //Column(name = "update_date")
    //Temporal(TemporalType.DATE)
    private Date updateDate;

    public PackageStatusPK() {
    }

    public PackageStatusPK(int packageId, int statusId, Date updateDate) {
        this.packageId = packageId;
        this.statusId = statusId;
        this.updateDate = updateDate;
    }

    public int getPackageId() {
        return packageId;
    }

    public void setPackageId(int packageId) {
        this.packageId = packageId;
    }

    public int getStatusId() {
        return statusId;
    }

    public void setStatusId(int statusId) {
        this.statusId = statusId;
    }

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    //Override
    public int hashCode() {
        int hash = 0;
        hash += (int) packageId;
        hash += (int) statusId;
        hash += (updateDate != null ? updateDate.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PackageStatusPK)) {
            return false;
        }
        PackageStatusPK other = (PackageStatusPK) object;
        if (this.packageId != other.packageId) {
            return false;
        }
        if (this.statusId != other.statusId) {
            return false;
        }
        if ((this.updateDate == null && other.updateDate != null) || (this.updateDate != null && !this.updateDate.equals(other.updateDate))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.PackageStatusPK[ packageId=" + packageId + ", statusId=" + statusId + ", updateDate=" + updateDate + " ]";
    }
    
}
