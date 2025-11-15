package com.examly.springapp.services;
import java.util.List;
import java.util.Optional;import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Sort;
import com.examly.springapp.entities.Language;
import com.examly.springapp.repositories.LanguageRepository;
@Service
public class LanguageService{  
        @Autowired    
        private LanguageRepository languageRepository;        
        public List<Language> getAllLanguages()    
        {        
                return languageRepository.findAll();    
        }    
        public Language createLanguage(Language language)    
        {        
                return languageRepository.save(language);    
        }    
        public Language getLanguageById(Long id)    
        {        
                return languageRepository.findById(id).orElse(null);    
        }    public Language updateLanguage(Long id,Language langdetails)    {        Optional<Language> optionalLang=languageRepository.findById(id);        if(optionalLang.isPresent())        {            Language language=optionalLang.get();            language.setName(langdetails.getName());            language.setCode(langdetails.getCode());            language.setDescription(langdetails.getDescription());                       return languageRepository.save(language);        }        return null;    }    public boolean deleteLanguage(Long id)    {       if(languageRepository.existsById(id))       {        languageRepository.deleteById(id);        return true;       }       return false;    }    
   public List<Language> getLanguagesSorted(String sortBy,String direction)    {        Sort sort=Sort.by(sortBy);        if("desc".equalsIgnoreCase(direction)){            sort=Sort.by(Sort.Order.desc(sortBy));        }        else{            sort=Sort.by(Sort.Order.asc(sortBy));        }        return languageRepository.findAll(sort);    }    }