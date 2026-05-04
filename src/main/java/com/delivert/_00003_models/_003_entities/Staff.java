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
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "staff")
@NamedQueries({
    @NamedQuery(name = "Staff.findAll", query = "SELECT s FROM Staff s"),
    @NamedQuery(name = "Staff.findByStaffId", query = "SELECT s FROM Staff s WHERE s.staffId = :staffId"),
    @NamedQuery(name = "Staff.findByStaffFName", query = "SELECT s FROM Staff s WHERE s.staffFName = :staffFName"),
    @NamedQuery(name = "Staff.findByStaffLName", query = "SELECT s FROM Staff s WHERE s.staffLName = :staffLName"),
    @NamedQuery(name = "Staff.findByStaffEmail", query = "SELECT s FROM Staff s WHERE s.staffEmail = :staffEmail"),
    @NamedQuery(name = "Staff.findByStaffPassword", query = "SELECT s FROM Staff s WHERE s.staffPassword = :staffPassword")})
public class Staff implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "staff_id")
    private Integer staffId;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "staff_f_name")
    private String staffFName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 100)
    @Column(name = "staff_l_name")
    private String staffLName;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 200)
    @Column(name = "staff_email")
    private String staffEmail;
    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "staff_password")
    private String staffPassword;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "staffId")
    private List<Delivery> deliveryList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "staffId")
    private List<FeedbackControl> feedbackControlList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "staff")
    private List<StaffVehicle> staffVehicleList;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "staff")
    private List<StaffRole> staffRoleList;
    @OneToMany(mappedBy = "managerStaffId")
    private List<StaffRole> staffRoleList1;
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "staff")
    private List<StaffPhones> staffPhonesList;

    public Staff() {
    }

    public Staff(Integer staffId) {
        this.staffId = staffId;
    }

    public Staff(Integer staffId, String staffFName, String staffLName, String staffEmail, String staffPassword) {
        this.staffId = staffId;
        this.staffFName = staffFName;
        this.staffLName = staffLName;
        this.staffEmail = staffEmail;
        this.staffPassword = staffPassword;
    }

    public Integer getStaffId() {
        return staffId;
    }

    public void setStaffId(Integer staffId) {
        this.staffId = staffId;
    }

    public String getStaffFName() {
        return staffFName;
    }

    public void setStaffFName(String staffFName) {
        this.staffFName = staffFName;
    }

    public String getStaffLName() {
        return staffLName;
    }

    public void setStaffLName(String staffLName) {
        this.staffLName = staffLName;
    }

    public String getStaffEmail() {
        return staffEmail;
    }

    public void setStaffEmail(String staffEmail) {
        this.staffEmail = staffEmail;
    }

    public String getStaffPassword() {
        return staffPassword;
    }

    public void setStaffPassword(String staffPassword) {
        this.staffPassword = staffPassword;
    }

    public List<Delivery> getDeliveryList() {
        return deliveryList;
    }

    public void setDeliveryList(List<Delivery> deliveryList) {
        this.deliveryList = deliveryList;
    }

    public List<FeedbackControl> getFeedbackControlList() {
        return feedbackControlList;
    }

    public void setFeedbackControlList(List<FeedbackControl> feedbackControlList) {
        this.feedbackControlList = feedbackControlList;
    }

    public List<StaffVehicle> getStaffVehicleList() {
        return staffVehicleList;
    }

    public void setStaffVehicleList(List<StaffVehicle> staffVehicleList) {
        this.staffVehicleList = staffVehicleList;
    }

    public List<StaffRole> getStaffRoleList() {
        return staffRoleList;
    }

    public void setStaffRoleList(List<StaffRole> staffRoleList) {
        this.staffRoleList = staffRoleList;
    }

    public List<StaffRole> getStaffRoleList1() {
        return staffRoleList1;
    }

    public void setStaffRoleList1(List<StaffRole> staffRoleList1) {
        this.staffRoleList1 = staffRoleList1;
    }

    public List<StaffPhones> getStaffPhonesList() {
        return staffPhonesList;
    }

    public void setStaffPhonesList(List<StaffPhones> staffPhonesList) {
        this.staffPhonesList = staffPhonesList;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (staffId != null ? staffId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Staff)) {
            return false;
        }
        Staff other = (Staff) object;
        if ((this.staffId == null && other.staffId != null) || (this.staffId != null && !this.staffId.equals(other.staffId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.Staff[ staffId=" + staffId + " ]";
    }
    
}
