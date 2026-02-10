package io.dighore.Journal.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import io.dighore.Journal.entity.JournalEntry;
import io.dighore.Journal.repository.JournalRepo;

import java.util.List;
import java.util.Optional;

@Service
public class JournalService {
    
    @Autowired
    private JournalRepo repo;

    public JournalEntry save(JournalEntry entry){
        return repo.save(entry);
    }
    public List<JournalEntry> findAll(){
        return repo.findAll();
    }
    public void deleteById(String id){
        repo.deleteById(id);
    }
    public Optional<JournalEntry> update(JournalEntry entry){
        return Optional.of(repo.save(entry));
    }
    public Optional<JournalEntry> findById(String id){
        return repo.findById(id);
    }

}
