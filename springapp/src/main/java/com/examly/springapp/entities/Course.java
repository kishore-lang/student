package com.examly.springapp.entities
;import java.util.List;
import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data
@Entity
@NoArgsConstructor
@AllArgsConstructor 
public class Course {     
      @Id
             @GeneratedValue(strategy = GenerationType.IDENTITY)      
              private Long id;      
               private String title;       
               private String description;      
                private String level;       
                @ManyToOne      
                 @JoinColumn(name = "language_id")       
                 private Language language;       
                 @OneToMany(mappedBy = "course",cascade = CascadeType.ALL,orphanRemoval = true)      
                  private List<Enrollment> enrolledUsers;
                }