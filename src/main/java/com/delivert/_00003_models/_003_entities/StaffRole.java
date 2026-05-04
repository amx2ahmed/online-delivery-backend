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
@Table(name = "staff_role")
@NamedQueries({
    @NamedQuery(name = "StaffRole.findAll", query = "SELECT s FROM StaffRole s"),
    @NamedQuery(name = "StaffRole.findByStaffId", query = "SELECT s FROM StaffRole s WHERE s.staffRolePK.staffId = :staffId"),
    @NamedQuery(name = "StaffRole.findByRoleId", query = "SELECT s FROM StaffRole s WHERE s.staffRolePK.roleId = :roleId"),
    @NamedQuery(name = "StaffRole.findByAssignedDate", query = "SELECT s FROM StaffRole s WHERE s.staffRolePK.assignedDate = :assignedDate"),
    @NamedQuery(name = "StaffRole.findByCurrentSalary", query = "SELECT s FROM StaffRole s WHERE s.currentSalary = :currentSalary")})
public class StaffRole implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected StaffRolePK staffRolePK;
    // @Max(value=?)  @Min(value=?)//if you know range of your decimal fields consider using these annotations to enforce field validation
    @Basic(optional = false)
    @NotNull
    @Column(name = "current_salary")
    private BigDecimal currentSalary;
    @JoinColumn(name = "role_id", referencedColumnName = "role_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Roles roles;
    @JoinColumn(name = "staff_id", referencedColumnName = "staff_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Staff staff;
    @JoinColumn(name = "manager_staff_id", referencedColumnName = "staff_id")
    @ManyToOne
    private Staff managerStaffId;

    public StaffRole() {
    }

    public StaffRole(StaffRolePK staffRolePK) {
        this.staffRolePK = staffRolePK;
    }

    public StaffRole(StaffRolePK staffRolePK, BigDecimal currentSalary) {
        this.staffRolePK = staffRolePK;
        this.currentSalary = currentSalary;
    }

    public StaffRole(int staffId, int roleId, Date assignedDate) {
        this.staffRolePK = new StaffRolePK(staffId, roleId, assignedDate);
    }

    public StaffRolePK getStaffRolePK() {
        return staffRolePK;
    }

    public void setStaffRolePK(StaffRolePK staffRolePK) {
        this.staffRolePK = staffRolePK;
    }

    public BigDecimal getCurrentSalary() {
        return currentSalary;
    }

    public void setCurrentSalary(BigDecimal currentSalary) {
        this.currentSalary = currentSalary;
    }

    public Roles getRoles() {
        return roles;
    }

    public void setRoles(Roles roles) {
        this.roles = roles;
    }

    public Staff getStaff() {
        return staff;
    }

    public void setStaff(Staff staff) {
        this.staff = staff;
    }

    public Staff getManagerStaffId() {
        return managerStaffId;
    }

    public void setManagerStaffId(Staff managerStaffId) {
        this.managerStaffId = managerStaffId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (staffRolePK != null ? staffRolePK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof StaffRole)) {
            return false;
        }
        StaffRole other = (StaffRole) object;
        if ((this.staffRolePK == null && other.staffRolePK != null) || (this.staffRolePK != null && !this.staffRolePK.equals(other.staffRolePK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.StaffRole[ staffRolePK=" + staffRolePK + " ]";
    }
    
}
