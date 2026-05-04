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
import java.util.Date;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "package_status")
@NamedQueries({
    @NamedQuery(name = "PackageStatus.findAll", query = "SELECT p FROM PackageStatus p"),
    @NamedQuery(name = "PackageStatus.findByPackageId", query = "SELECT p FROM PackageStatus p WHERE p.packageStatusPK.packageId = :packageId"),
    @NamedQuery(name = "PackageStatus.findByStatusId", query = "SELECT p FROM PackageStatus p WHERE p.packageStatusPK.statusId = :statusId"),
    @NamedQuery(name = "PackageStatus.findByUpdateDate", query = "SELECT p FROM PackageStatus p WHERE p.packageStatusPK.updateDate = :updateDate")})
public class PackageStatus implements Serializable {

    private static final long serialVersionUID = 1L;
    @EmbeddedId
    protected PackageStatusPK packageStatusPK;
    @JoinColumn(name = "package_id", referencedColumnName = "package_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Package package1;
    @JoinColumn(name = "status_id", referencedColumnName = "status_id", insertable = false, updatable = false)
    @ManyToOne(optional = false)
    private Status status;

    public PackageStatus() {
    }

    public PackageStatus(PackageStatusPK packageStatusPK) {
        this.packageStatusPK = packageStatusPK;
    }

    public PackageStatus(int packageId, int statusId, Date updateDate) {
        this.packageStatusPK = new PackageStatusPK(packageId, statusId, updateDate);
    }

    public PackageStatusPK getPackageStatusPK() {
        return packageStatusPK;
    }

    public void setPackageStatusPK(PackageStatusPK packageStatusPK) {
        this.packageStatusPK = packageStatusPK;
    }

    public Package getPackage1() {
        return package1;
    }

    public void setPackage1(Package package1) {
        this.package1 = package1;
    }

    public Status getStatus() {
        return status;
    }

    public void setStatus(Status status) {
        this.status = status;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (packageStatusPK != null ? packageStatusPK.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof PackageStatus)) {
            return false;
        }
        PackageStatus other = (PackageStatus) object;
        if ((this.packageStatusPK == null && other.packageStatusPK != null) || (this.packageStatusPK != null && !this.packageStatusPK.equals(other.packageStatusPK))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.PackageStatus[ packageStatusPK=" + packageStatusPK + " ]";
    }
    
}
