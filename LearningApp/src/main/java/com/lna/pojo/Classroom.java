package com.lna.pojo;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlTransient;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.util.Collection;

@Entity
@Table(name = "classroom")
@XmlRootElement
@NamedQueries({
    @NamedQuery(name = "Classroom.findAll", query = "SELECT c FROM Classroom c"),
    @NamedQuery(name = "Classroom.findById", query = "SELECT c FROM Classroom c WHERE c.id = :id"),
    @NamedQuery(name = "Classroom.findByName", query = "SELECT c FROM Classroom c WHERE c.name = :name"),
    @NamedQuery(name = "Classroom.findByStartTime", query = "SELECT c FROM Classroom c WHERE c.startTime = :startTime"),
    @NamedQuery(name = "Classroom.findByEndTime", query = "SELECT c FROM Classroom c WHERE c.endTime = :endTime"),
    @NamedQuery(name = "Classroom.findByCreatedAt", query = "SELECT c FROM Classroom c WHERE c.createdAt = :createdAt"),
    @NamedQuery(name = "Classroom.findByPrice", query = "SELECT c FROM Classroom c WHERE c.price = :price")
})
public class Classroom implements Serializable {

    private static final long serialVersionUID = 1L;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Basic(optional = false)
    @Column(name = "id")
    private Integer id;

    @Basic(optional = false)
    @NotNull
    @Size(min = 1, max = 255)
    @Column(name = "name")
    private String name;

    @Lob
    @Size(max = 65535)
    @Column(name = "description")
    private String description;

    @Column(name = "start_time")
    private LocalTime startTime;

    @Column(name = "end_time")
    private LocalTime endTime;

    @Column(name = "price", precision = 12, scale = 2, nullable = false)
    private BigDecimal price;

    @Column(name = "created_at")
    private LocalDateTime createdAt;

    @JoinColumn(name = "teacher_id", referencedColumnName = "id")
    @ManyToOne(optional = false)
    private User teacherId;
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "classroomId")
    private Collection<ChatMessage> chatMessageCollection;
    @JsonIgnore
    @OneToMany(cascade = CascadeType.ALL, mappedBy = "classroomId")
    private Collection<Enrollment> enrollmentCollection;

    public Classroom() {
    }

    public Classroom(Integer id, String name, BigDecimal price) {
        this.id = id;
        this.name = name;
        this.price = price;
    }

    // Getters & setters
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

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalTime getStartTime() {
        return startTime;
    }

    public void setStartTime(LocalTime startTime) {
        this.startTime = startTime;
    }

    public LocalTime getEndTime() {
        return endTime;
    }

    public void setEndTime(LocalTime endTime) {
        this.endTime = endTime;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price) {
        this.price = price;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    public User getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(User teacherId) {
        this.teacherId = teacherId;
    }
    @JsonIgnore
    @XmlTransient
    public Collection<ChatMessage> getChatMessageCollection() {
        return chatMessageCollection;
    }
    @JsonIgnore
    public void setChatMessageCollection(Collection<ChatMessage> chatMessageCollection) {
        this.chatMessageCollection = chatMessageCollection;
    }

    @XmlTransient
    @JsonIgnore
    public Collection<Enrollment> getEnrollmentCollection() {
        return enrollmentCollection;
    }
    @JsonIgnore
    public void setEnrollmentCollection(Collection<Enrollment> enrollmentCollection) {
        this.enrollmentCollection = enrollmentCollection;
    }

    @Override
    public int hashCode() {
        return (id != null ? id.hashCode() : 0);
    }

    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Classroom)) {
            return false;
        }
        Classroom other = (Classroom) object;
        return (this.id != null || other.id == null) &&
               (this.id == null || this.id.equals(other.id));
    }

    @Override
    public String toString() {
        return "com.lna.pojo.Classroom[ id=" + id + " ]";
    }
}
