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
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * //author victus
 */
//Embeddable
public class StaffVehiclePK implements Serializable {

    //Basic(optional = false)
    //NotNull
    //Size(min = 1, max = 20)
    //Column(name = "plate_number")
    private String plateNumber;
    //Basic(optional = false)
    //NotNull
    //Column(name = "staff_id")
    private int staffId;
    //Basic(optional = false)
    //NotNull
    //Column(name = "assigned_date")
    //Temporal(TemporalType.DATE)
    private Date assignedDate;

    public StaffVehiclePK() {
    }

    public StaffVehiclePK(String plateNumber, int staffId, Date assignedDate) {
        this.plateNumber = plateNumber;
        this.staffId = staffId;
        this.assignedDate = assignedDate;
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public Date getAssignedDate() {
        return assignedDate;
    }

    public void setAssignedDate(Date assignedDate) {
        this.assignedDate = assignedDate;
    }

    //Override
    public int hashCode() {
        int hash = 0;
        hash += (plateNumber != null ? plateNumber.hashCode() : 0);
        hash += (int) staffId;
        hash += (assignedDate != null ? assignedDate.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof StaffVehiclePK)) {
            return false;
        }
        StaffVehiclePK other = (StaffVehiclePK) object;
        if ((this.plateNumber == null && other.plateNumber != null) || (this.plateNumber != null && !this.plateNumber.equals(other.plateNumber))) {
            return false;
        }
        if (this.staffId != other.staffId) {
            return false;
        }
        if ((this.assignedDate == null && other.assignedDate != null) || (this.assignedDate != null && !this.assignedDate.equals(other.assignedDate))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.StaffVehiclePK[ plateNumber=" + plateNumber + ", staffId=" + staffId + ", assignedDate=" + assignedDate + " ]";
    }
    
}
