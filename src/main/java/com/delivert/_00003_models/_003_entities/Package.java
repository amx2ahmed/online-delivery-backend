package com.delivert._00003_models._003_entities;

import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.math.BigDecimal;
import java.util.List;

@Entity
@Table(name = "package")
@NamedQueries({
    @NamedQuery(name = "Package.findAll", query = "SELECT p FROM Package p"),
    @NamedQuery(name = "Package.findByPackageId", query = "SELECT p FROM Package p WHERE p.packageId = :packageId"),
    @NamedQuery(name = "Package.findByDimension", query = "SELECT p FROM Package p WHERE p.dimension = :dimension"),
    @NamedQuery(name = "Package.findByContentDescription", query = "SELECT p FROM Package p WHERE p.contentDescription = :contentDescription"),
    @NamedQuery(name = "Package.findByWeight", query = "SELECT p FROM Package p WHERE p.weight = :weight")
})
public class Package implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "package_id")
    private Integer packageId;

    @Size(max = 100)
    @Column(name = "dimension")
    private String dimension;

    @Size(max = 300)
    @Column(name = "content_description")
    private String contentDescription;

    @Basic(optional = false)
    @NotNull
    @Column(name = "weight")
    private BigDecimal weight;

    // ================= NEW FIELDS (FROM / TO) =================
    @Size(max = 255)
    @Column(name = "pickup_address")
    private String pickupAddress;

    @Size(max = 255)
    @Column(name = "delivery_address")
    private String deliveryAddress;

    // ================= RELATIONS =================
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private List<Delivery> deliveryList;

    @JoinColumn(name = "order_id", referencedColumnName = "order_id")
    @ManyToOne(optional = false)
    private Orders orderId;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "package1")
    private List<PackageStatus> packageStatusList;

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "packageId")
    private List<Feedback> feedbackList;

    // ================= CONSTRUCTORS =================
    public Package() {}

    public Package(Integer packageId) {
        this.packageId = packageId;
    }

    public Package(Integer packageId, BigDecimal weight) {
        this.packageId = packageId;
        this.weight = weight;
    }

    // ================= GETTERS & SETTERS =================
    public Integer getPackageId() {
        return packageId;
    }

    public void setPackageId(Integer packageId) {
        this.packageId = packageId;
    }

    public String getDimension() {
        return dimension;
    }

    public void setDimension(String dimension) {
        this.dimension = dimension;
    }

    public String getContentDescription() {
        return contentDescription;
    }

    public void setContentDescription(String contentDescription) {
        this.contentDescription = contentDescription;
    }

    public BigDecimal getWeight() {
        return weight;
    }

    public void setWeight(BigDecimal weight) {
        this.weight = weight;
    }

    // ===== FROM =====
    public String getPickupAddress() {
        return pickupAddress;
    }

    public void setPickupAddress(String pickupAddress) {
        this.pickupAddress = pickupAddress;
    }

    // ===== TO =====
    public String getDeliveryAddress() {
        return deliveryAddress;
    }

    public void setDeliveryAddress(String deliveryAddress) {
        this.deliveryAddress = deliveryAddress;
    }

    public List<Delivery> getDeliveryList() {
        return deliveryList;
    }

    public void setDeliveryList(List<Delivery> deliveryList) {
        this.deliveryList = deliveryList;
    }

    public Orders getOrderId() {
        return orderId;
    }

    public void setOrderId(Orders orderId) {
        this.orderId = orderId;
    }

    public List<PackageStatus> getPackageStatusList() {
        return packageStatusList;
    }

    public void setPackageStatusList(List<PackageStatus> packageStatusList) {
        this.packageStatusList = packageStatusList;
    }

    public List<Feedback> getFeedbackList() {
        return feedbackList;
    }

    public void setFeedbackList(List<Feedback> feedbackList) {
        this.feedbackList = feedbackList;
    }

    // ================= HASH & EQUALS =================
    @Override
    public int hashCode() {
        int hash = 0;
        hash += (packageId != null ? packageId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Package)) {
            return false;
        }
        Package other = (Package) object;
        return !((this.packageId == null && other.packageId != null) ||
                (this.packageId != null && !this.packageId.equals(other.packageId)));
    }

    @Override
    public String toString() {
        return "Package[id=" + packageId + "]";
    }
}