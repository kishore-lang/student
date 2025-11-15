package com.examly.springapp.entities;
import java.util.List;
import jakarta.persistence.CascadeType;import jakarta.persistence.Entity;import jakarta.persistence.GeneratedValue;import jakarta.persistence.GenerationType;import jakarta.persistence.Id;import jakarta.persistence.OneToMany;import lombok.Data;@Data
@Entity
public class Language {    @Id    @GeneratedValue(strategy = GenerationType.IDENTITY)    private Long id;    private String name;    private String code;    private String description;   
   @OneToMany(mappedBy = "language", cascade = CascadeType.ALL, orphanRemoval = true)    private List<Course> courses;    public Language() {}    public Language(Long id, String name, String code, String description) {        this.id = id;        this.name = name;        this.code = code;        this.description = description;    }}