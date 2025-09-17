/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.pojo;

import com.fasterxml.jackson.annotation.JsonIgnore;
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
import java.io.Serializable;

/**
 *
 * @author LAPTOP
 */
@Entity
@Table(name = "exam_attempt")
@NamedQueries({
    @NamedQuery(name = "ExamAttempt.findAll", query = "SELECT e FROM ExamAttempt e"),
    @NamedQuery(name = "ExamAttempt.findById", query = "SELECT e FROM ExamAttempt e WHERE e.id = :id"),
    @NamedQuery(name = "ExamAttempt.findByExamName", query = "SELECT e FROM ExamAttempt e WHERE e.examName = :examName"),
    @NamedQuery(name = "ExamAttempt.findByCorrectCount", query = "SELECT e FROM ExamAttempt e WHERE e.correctCount = :correctCount"),
    @NamedQuery(name = "ExamAttempt.findByTotalQuestions", query = "SELECT e FROM ExamAttempt e WHERE e.totalQuestions = :totalQuestions")})
public class ExamAttempt implements Serializable {

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "exam_name")
    private String examName;
    @Column(name = "correct_count")
    private Integer correctCount;
    @Column(name = "total_questions")
    private Integer totalQuestions;
    @JoinColumn(name = "user_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    @JsonIgnore
    private User userId;

    public ExamAttempt() {
    }

    public ExamAttempt(Integer id) {
        this.id = id;
    }

    public ExamAttempt(Integer id, String examName) {
        this.id = id;
        this.examName = examName;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getExamName() {
        return examName;
    }

    public void setExamName(String examName) {
        this.examName = examName;
    }

    public Integer getCorrectCount() {
        return correctCount;
    }

    public void setCorrectCount(Integer correctCount) {
        this.correctCount = correctCount;
    }

    public Integer getTotalQuestions() {
        return totalQuestions;
    }

    public void setTotalQuestions(Integer totalQuestions) {
        this.totalQuestions = totalQuestions;
    }

    public User getUserId() {
        return userId;
    }

    public void setUserId(User userId) {
        this.userId = userId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        // TODO: Warning - this method won't work in the case the id fields are not set
        if (!(object instanceof ExamAttempt)) {
            return false;
        }
        ExamAttempt other = (ExamAttempt) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.lna.pojo.ExamAttempt[ id=" + id + " ]";
    }
    
}
