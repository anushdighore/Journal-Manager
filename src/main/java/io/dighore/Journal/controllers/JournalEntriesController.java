package io.dighore.Journal.controllers;

import io.dighore.Journal.entity.JournalEntry;
import io.dighore.Journal.service.JournalService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.GetMapping;


@RestController
@RequestMapping("/journal")
public class JournalEntriesController {

    @Autowired
    private JournalService service;

    @GetMapping("/entries")
    public ResponseEntity<List<JournalEntry>> findAll(){
        List<JournalEntry> list = service.findAll();
        return new ResponseEntity<>(list,HttpStatus.OK);
    }

    @PostMapping("/add")
    public ResponseEntity<JournalEntry> addEntry(@RequestBody JournalEntry entry) {
        JournalEntry saved = service.save(entry);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteEntity(@PathVariable String id){
        service.deleteById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> putMethodName(@PathVariable String id, @RequestBody JournalEntry entry) {
        //TODO: process PUT request
        entry.setId(id);
        Optional<JournalEntry> opt = service.update(entry);
        return new ResponseEntity<>(opt.get(), HttpStatus.OK);
    }
    @GetMapping("/entry/{id}")
    public ResponseEntity<?> getMethodName(@PathVariable String id) {
        Optional<JournalEntry> entry = service.findById(id);
        if(entry.isPresent()){
            return new ResponseEntity<>(entry,HttpStatus.OK);
        }
        return new ResponseEntity<>(HttpStatus.NOT_FOUND);
    }
}
