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
@Table(name = "staff_phones")
@NamedQueries({
    @NamedQuery(name = "StaffPhones.findAll", query = "SELECT s FROM StaffPhones s"),
    @NamedQuery(name = "StaffPhones.findByStaffId", query = "SELECT s FROM StaffPhones s WHERE s.staffPhonesPK.staffId = :staffId"),
    @NamedQuery(name = "StaffPhones.findByPhoneNumber", query = "SELECT s FROM StaffPhones s WHERE s.staffPhonesPK.phoneNumber = :phoneNumber")})
public class StaffPhones implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected StaffPhonesPK staffPhonesPK;
    @JoinColumn(name = "staff_id", referencedColumnName = "staff_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Staff staff;

    public StaffPhones() {
    }

    public StaffPhones(StaffPhonesPK staffPhonesPK) {
        this.staffPhonesPK = staffPhonesPK;
    }

    public StaffPhones(int staffId, String phoneNumber) {
        this.staffPhonesPK = new StaffPhonesPK(staffId, phoneNumber);
    }

    public StaffPhonesPK getStaffPhonesPK() {
        return staffPhonesPK;
    }

    public void setStaffPhonesPK(StaffPhonesPK staffPhonesPK) {
        this.staffPhonesPK = staffPhonesPK;
    }

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (staffPhonesPK != null ? staffPhonesPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof StaffPhones)) {
            return false;
        }
        StaffPhones other = (StaffPhones) object;
        if ((this.staffPhonesPK == null && other.staffPhonesPK != null) || (this.staffPhonesPK != null && !this.staffPhonesPK.equals(other.staffPhonesPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.StaffPhones[ staffPhonesPK=" + staffPhonesPK + " ]";
    }
    
}
