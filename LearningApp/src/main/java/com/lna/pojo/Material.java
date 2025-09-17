/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lna.pojo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.Basic;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.Lob;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.NamedQueries;
import jakarta.persistence.NamedQuery;
import jakarta.persistence.OneToMany;
import jakarta.persistence.PrePersist;
import jakarta.persistence.Table;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import jakarta.persistence.Transient;
import jakarta.xml.bind.annotation.XmlTransient;
import java.io.Serializable;
import java.util.Collection;
import java.util.Date;
import org.springframework.web.multipart.MultipartFile;

/**
 *
 * @author LAPTOP
 */
@Entity
@Table(name = "material")
@NamedQueries({
    @NamedQuery(name = "Material.findAll", query = "SELECT m FROM Material m"),
    @NamedQuery(name = "Material.findById", query = "SELECT m FROM Material m WHERE m.id = :id"),
    @NamedQuery(name = "Material.findByName", query = "SELECT m FROM Material m WHERE m.name = :name"),
    @NamedQuery(name = "Material.findByType", query = "SELECT m FROM Material m WHERE m.type = :type"),
    @NamedQuery(name = "Material.findByFileUrl", query = "SELECT m FROM Material m WHERE m.fileUrl = :fileUrl"),
    @NamedQuery(name = "Material.findByUploadedAt", query = "SELECT m FROM Material m WHERE m.uploadedAt = :uploadedAt"),
    @NamedQuery(name = "Material.findByUpdatedAt", query = "SELECT m FROM Material m WHERE m.updatedAt = :updatedAt"),
    @NamedQuery(name = "Material.findByStatus", query = "SELECT m FROM Material m WHERE m.status = :status")})
public class Material implements Serializable {

    @OneToMany(cascade = CascadeType.ALL, mappedBy = "materialId")
    @JsonIgnore
    private Collection<MaterialFeedback> materialFeedbackCollection;

    private static final long serialVersionUID = 1L;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;
    @Basic(optional = false)
    @Column(name = "name")
    private String name;
    @Basic(optional = false)
    @Column(name = "type")
    private String type="reference";
    @Basic(optional = false)
    @Column(name = "file_url")
    private String fileUrl;
    @Lob
    @Column(name = "description")
    private String description;
    @Column(name = "uploaded_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date uploadedAt;
    @Column(name = "updated_at")
    @Temporal(TemporalType.TIMESTAMP)
    private Date updatedAt;
    @Basic(optional = false)
    @Column(name = "status")
    private String status= "public";
    @JoinColumn(name = "level_id", referencedColumnName = "id")
    @ManyToOne
    @JsonIgnore
    private LearningLevel levelId;
    @JoinColumn(name = "topic_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    @JsonIgnore
    private Topic topicId;
    @JoinColumn(name = "uploader_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private User uploaderId;
    @PrePersist
public void setDefaultUploader() {
    if (this.uploaderId == null) {
        User defaultUser = new User();
        defaultUser.setId(1);
        this.uploaderId = defaultUser;
    }
}
    
    @Transient
    private MultipartFile file;

    public Material() {
    }

    public Material(Integer id) {
        this.id = id;
    }

    public Material(Integer id, String name, String type, String fileUrl, String status) {
        this.id = id;
        this.name = name;
        this.type = type;
        this.fileUrl = fileUrl;
        this.status = status;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getFileUrl() {
        return fileUrl;
    }

    public void setFileUrl(String fileUrl) {
        this.fileUrl = fileUrl;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public Date getUploadedAt() {
        return uploadedAt;
    }

    public void setUploadedAt(Date uploadedAt) {
        this.uploadedAt = uploadedAt;
    }

    public Date getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(Date updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public LearningLevel getLevelId() {
        return levelId;
    }

    public void setLevelId(LearningLevel levelId) {
        this.levelId = levelId;
    }

    public Topic getTopicId() {
        return topicId;
    }

    public void setTopicId(Topic topicId) {
        this.topicId = topicId;
    }

    public User getUploaderId() {
        return uploaderId;
    }

    public void setUploaderId(User uploaderId) {
        this.uploaderId = uploaderId;
    }

    @Override
    public int hashCode() {
        int hash = 0;
        hash += (id != null ? id.hashCode() : 0);
        return hash;
    }

    @Override
    public boolean equals(Object object) {
        
        if (!(object instanceof Material)) {
            return false;
        }
        Material other = (Material) object;
        if ((this.id == null && other.id != null) || (this.id != null && !this.id.equals(other.id))) {
            return false;
        }
        return true;
    }

    @Override
    public String toString() {
        return "com.lna.pojo.Material[ id=" + id + " ]";
    }

    /**
     * @return the file
     */
    public MultipartFile getFile() {
        return file;
    }

    /**
     * @param file the file to set
     */
    public void setFile(MultipartFile file) {
        this.file = file;
    }

    @XmlTransient
    public Collection<MaterialFeedback> getMaterialFeedbackCollection() {
        return materialFeedbackCollection;
    }

    public void setMaterialFeedbackCollection(Collection<MaterialFeedback> materialFeedbackCollection) {
        this.materialFeedbackCollection = materialFeedbackCollection;
    }
    
}
