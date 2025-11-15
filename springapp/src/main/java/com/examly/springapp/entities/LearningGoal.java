package com.examly.springapp.entities;
import java.sql.Date;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Temporal;
import jakarta.persistence.TemporalType;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
@Data@Entity@NoArgsConstructor@AllArgsConstructor
public class LearningGoal {   
     @Id    @GeneratedValue
     (strategy = GenerationType.IDENTITY)   
      private Long id;  
        private String goalName;    @Temporal(TemporalType.DATE)   
         private Date targetCompletionDate;  
           @ManyToOne    @JoinColumn(name = "user_id")  
             private User user;    }