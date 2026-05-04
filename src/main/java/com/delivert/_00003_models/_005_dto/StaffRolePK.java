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
public class StaffRolePK implements Serializable {

    //Basic(optional = false)
    //NotNull
    //Column(name = "staff_id")
    private int staffId;
    //Basic(optional = false)
    //NotNull
    //Column(name = "role_id")
    private int roleId;
    //Basic(optional = false)
    //NotNull
    //Column(name = "assigned_date")
    //Temporal(TemporalType.DATE)
    private Date assignedDate;

    public StaffRolePK() {
    }

    public StaffRolePK(int staffId, int roleId, Date assignedDate) {
        this.staffId = staffId;
        this.roleId = roleId;
        this.assignedDate = assignedDate;
    }

    public int getStaffId() {
        return staffId;
    }

    public void setStaffId(int staffId) {
        this.staffId = staffId;
    }

    public int getRoleId() {
        return roleId;
    }

    public void setRoleId(int roleId) {
        this.roleId = roleId;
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
        hash += (int) staffId;
        hash += (int) roleId;
        hash += (assignedDate != null ? assignedDate.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof StaffRolePK)) {
            return false;
        }
        StaffRolePK other = (StaffRolePK) object;
        if (this.staffId != other.staffId) {
            return false;
        }
        if (this.roleId != other.roleId) {
            return false;
        }
        if ((this.assignedDate == null && other.assignedDate != null) || (this.assignedDate != null && !this.assignedDate.equals(other.assignedDate))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.StaffRolePK[ staffId=" + staffId + ", roleId=" + roleId + ", assignedDate=" + assignedDate + " ]";
    }
    
}
