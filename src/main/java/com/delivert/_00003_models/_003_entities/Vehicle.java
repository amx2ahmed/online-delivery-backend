package com.delivert._00003_models._003_entities;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "vehicle")
@NamedQueries({
    @NamedQuery(name = "Vehicle.findAll", query = "SELECT v FROM Vehicle v"),
    @NamedQuery(name = "Vehicle.findByPlateNumber", query = "SELECT v FROM Vehicle v WHERE v.plateNumber = :plateNumber"),
    @NamedQuery(name = "Vehicle.findByType", query = "SELECT v FROM Vehicle v WHERE v.type = :type"),
    @NamedQuery(name = "Vehicle.findByCapacity", query = "SELECT v FROM Vehicle v WHERE v.capacity = :capacity"),
    
    // 🔥 الجديد
    @NamedQuery(name = "Vehicle.findPending", query = "SELECT v FROM Vehicle v WHERE v.approved = false")
})
public class Vehicle implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 20)
    @Column(name = "plate_number")
    private String plateNumber;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 50)
    @Column(name = "type")
    private String type;

    @Basic(optional = false)
    @NotNull
    @Column(name = "capacity")
    private int capacity;

    // 🔥 الجديد
    @Column(name = "approved")
    private boolean approved = false;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "plateNumber")
    private List<Delivery> deliveryList;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "vehicle")
    private List<StaffVehicle> staffVehicleList;

    public Vehicle() {
    }

    public Vehicle(String plateNumber) {
        this.plateNumber = plateNumber;
        this.approved = false;
    }

    public Vehicle(String plateNumber, String type, int capacity) {
        this.plateNumber = plateNumber;
        this.type = type;
        this.capacity = capacity;
        this.approved = false; // 🔥 مهم
    }

    public String getPlateNumber() {
        return plateNumber;
    }

    public void setPlateNumber(String plateNumber) {
        this.plateNumber = plateNumber;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public int getCapacity() {
        return capacity;
    }

    public void setCapacity(int capacity) {
        this.capacity = capacity;
    }

    // 🔥 الجديد
    public boolean isApproved() {
        return approved;
    }

    public void setApproved(boolean approved) {
        this.approved = approved;
    }

    public List<Delivery> getDeliveryList() {
        return deliveryList;
    }

    public void setDeliveryList(List<Delivery> deliveryList) {
        this.deliveryList = deliveryList;
    }

    public List<StaffVehicle> getStaffVehicleList() {
        return staffVehicleList;
    }

    public void setStaffVehicleList(List<StaffVehicle> staffVehicleList) {
        this.staffVehicleList = staffVehicleList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (plateNumber != null ? plateNumber.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Vehicle)) {
            return false;
        }
        Vehicle other = (Vehicle) object;
        if ((this.plateNumber == null && other.plateNumber != null) || 
            (this.plateNumber != null && !this.plateNumber.equals(other.plateNumber))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "Vehicle[ plateNumber=" + plateNumber + ", approved=" + approved + " ]";
    }
}