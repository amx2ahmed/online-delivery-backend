/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._003_entities;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "staff_vehicle")
@NamedQueries({
    @NamedQuery(name = "StaffVehicle.findAll", query = "SELECT s FROM StaffVehicle s"),
    @NamedQuery(name = "StaffVehicle.findByPlateNumber", query = "SELECT s FROM StaffVehicle s WHERE s.staffVehiclePK.plateNumber = :plateNumber"),
    @NamedQuery(name = "StaffVehicle.findByStaffId", query = "SELECT s FROM StaffVehicle s WHERE s.staffVehiclePK.staffId = :staffId"),
    @NamedQuery(name = "StaffVehicle.findByAssignedDate", query = "SELECT s FROM StaffVehicle s WHERE s.staffVehiclePK.assignedDate = :assignedDate"),
    @NamedQuery(name = "StaffVehicle.findByLicenseNumber", query = "SELECT s FROM StaffVehicle s WHERE s.licenseNumber = :licenseNumber"),
    @NamedQuery(name = "StaffVehicle.findByModel", query = "SELECT s FROM StaffVehicle s WHERE s.model = :model")})
public class StaffVehicle implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected StaffVehiclePK staffVehiclePK;
    @Size(max = 50)
    @Column(name = "license_number")
    private String licenseNumber;
    @Size(max = 100)
    @Column(name = "model")
    private String model;
    @JoinColumn(name = "staff_id", referencedColumnName = "staff_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Staff staff;
    @JoinColumn(name = "plate_number", referencedColumnName = "plate_number", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Vehicle vehicle;

    public StaffVehicle() {
    }

    public StaffVehicle(StaffVehiclePK staffVehiclePK) {
        this.staffVehiclePK = staffVehiclePK;
    }

    public StaffVehicle(String plateNumber, int staffId, Date assignedDate) {
        this.staffVehiclePK = new StaffVehiclePK(plateNumber, staffId, assignedDate);
    }

    public StaffVehiclePK getStaffVehiclePK() {
        return staffVehiclePK;
    }

    public void setStaffVehiclePK(StaffVehiclePK staffVehiclePK) {
        this.staffVehiclePK = staffVehiclePK;
    }

    public String getLicenseNumber() {
        return licenseNumber;
    }

    public void setLicenseNumber(String licenseNumber) {
        this.licenseNumber = licenseNumber;
    }

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    public Vehicle getVehicle() {
        return vehicle;
    }

    public void setVehicle(Vehicle vehicle) {
        this.vehicle = vehicle;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (staffVehiclePK != null ? staffVehiclePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof StaffVehicle)) {
            return false;
        }
        StaffVehicle other = (StaffVehicle) object;
        if ((this.staffVehiclePK == null && other.staffVehiclePK != null) || (this.staffVehiclePK != null && !this.staffVehiclePK.equals(other.staffVehiclePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.StaffVehicle[ staffVehiclePK=" + staffVehiclePK + " ]";
    }
    
}
