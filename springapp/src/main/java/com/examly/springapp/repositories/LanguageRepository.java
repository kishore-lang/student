package com.examly.springapp.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import com.examly.springapp.entities.Language;

@Repository
public interface LanguageRepository extends JpaRepository<Language, Long> {
}
