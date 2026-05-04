/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.delivert._00003_models._003_entities;

import jakarta.persistence.Basic;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.validation.constraints.Size;
import java.io.Serializable;
import java.util.Date;

/**
 *
 * @author victus
 */
@Entity
@Table(name = "feedback_control")
@NamedQueries({
    @NamedQuery(name = "FeedbackControl.findAll", query = "SELECT f FROM FeedbackControl f"),
    @NamedQuery(name = "FeedbackControl.findByFeedbackControlId", query = "SELECT f FROM FeedbackControl f WHERE f.feedbackControlId = :feedbackControlId"),
    @NamedQuery(name = "FeedbackControl.findByActionDate", query = "SELECT f FROM FeedbackControl f WHERE f.actionDate = :actionDate"),
    @NamedQuery(name = "FeedbackControl.findByCommentText", query = "SELECT f FROM FeedbackControl f WHERE f.commentText = :commentText")})
public class FeedbackControl implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "feedback_control_id")
    private Integer feedbackControlId;
    @Column(name = "action_date")
    @Temporal(TemporalType.TIMESTAMP)
    private Date actionDate;
    @Size(max = 300)
    @Column(name = "comment_text")
    private String commentText;
    @JoinColumn(name = "feedback_id", referencedColumnName = "feedback_id")
    @ManyToOne(optional = false)
    private Feedback feedbackId;
    @JoinColumn(name = "staff_id", referencedColumnName = "staff_id")
    @ManyToOne(optional = false)
    private Staff staffId;

    public FeedbackControl() {
    }

    public FeedbackControl(Integer feedbackControlId) {
        this.feedbackControlId = feedbackControlId;
    }

    public Integer getFeedbackControlId() {
        return feedbackControlId;
    }

    public void setFeedbackControlId(Integer feedbackControlId) {
        this.feedbackControlId = feedbackControlId;
    }

    public Date getActionDate() {
        return actionDate;
    }

    public void setActionDate(Date actionDate) {
        this.actionDate = actionDate;
    }

    public String getCommentText() {
        return commentText;
    }

    public void setCommentText(String commentText) {
        this.commentText = commentText;
    }

    public Feedback getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(Feedback feedbackId) {
        this.feedbackId = feedbackId;
    }

    public Staff getStaffId() {
        return staffId;
    }

    public void setStaffId(Staff staffId) {
        this.staffId = staffId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (feedbackControlId != null ? feedbackControlId.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof FeedbackControl)) {
            return false;
        }
        FeedbackControl other = (FeedbackControl) object;
        if ((this.feedbackControlId == null && other.feedbackControlId != null) || (this.feedbackControlId != null && !this.feedbackControlId.equals(other.feedbackControlId))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.delivert._00003_models._003_entities.FeedbackControl[ feedbackControlId=" + feedbackControlId + " ]";
    }
    
}
