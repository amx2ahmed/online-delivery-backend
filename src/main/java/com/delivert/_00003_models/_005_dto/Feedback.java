/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._005_dto;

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
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.List;

/**
 *
 * //author victus
 */
//Entity
//Table(name = "feedback")
//NamedQueries({
    //NamedQuery(name = "Feedback.findAll", query = "SELECT f FROM Feedback f")})
public class Feedback implements Serializable {

    private static final long serialVersionUID = 1L;
    //Id
    //GeneratedValue(strategy = GenerationType.IDENTITY)
    //Basic(optional = false)
    //Column(name = "feedback_id")
    private Integer feedbackId;
    //Size(max = 300)
    //Column(name = "issue")
    private String issue;
    //OneToMany(cascade = CascadeType.ALL, mappedBy = "feedback")
    private List<FeedbackControl> feedbackControlList;
    //JoinColumn(name = "customer_id", referencedColumnName = "customer_id")
    //ManyToOne(optional = false)
    private Customer customer;
    //JoinColumn(name = "package_id", referencedColumnName = "package_id")
    //ManyToOne(optional = false)
    private Package package1;

    public Feedback() {
    }

    public Feedback(Integer feedbackId) {
        this.feedbackId = feedbackId;
    }

    public Integer getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(Integer feedbackId) {
        this.feedbackId = feedbackId;
    }

    public String getIssue() {
        return issue;
    }

    public void setIssue(String issue) {
        this.issue = issue;
    }

    public List<FeedbackControl> getFeedbackControlList() {
        return feedbackControlList;
    }

    public void setFeedbackControlList(List<FeedbackControl> feedbackControlList) {
        this.feedbackControlList = feedbackControlList;
    }

    public Customer getCustomer() {
        return customer;
    }

    public void setCustomer(Customer customer) {
        this.customer = customer;
    }

    public Package getPackage1() {
        return package1;
    }

    public void setPackage1(Package package1) {
        this.package1 = package1;
    }

    //Override
    public int hashCode() {
        int hash = 0;
        hash += (feedbackId != null ? feedbackId.hashCode() : 0);
        return hash;
    }

    //Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof Feedback)) {
            return false;
        }
        Feedback other = (Feedback) object;
        if ((this.feedbackId == null && other.feedbackId != null) || (this.feedbackId != null && !this.feedbackId.equals(other.feedbackId))) {
            return false;
        }
        return true;
    }

    //Override
    public String toString() {
        return "com.delivert._00003_models._005_dto.Feedback[ feedbackId=" + feedbackId + " ]";
    }
    
}
