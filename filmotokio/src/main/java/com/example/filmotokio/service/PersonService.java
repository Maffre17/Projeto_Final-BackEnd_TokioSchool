package com.example.filmotokio.service;

import com.example.filmotokio.domain.Person;
import com.example.filmotokio.repository.PersonRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional
public class PersonService {

    @Autowired
    private PersonRepository personRepository;

    public Person save(Person person) {
        return personRepository.save(person);
    }

    public Person findById(Long id) {
        return personRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Pessoa não encontrada: " + id));
    }

    public List<Person> findAll() {
        return personRepository.findAllByOrderByNameAsc();
    }

    public List<Person> search(String name) {
        return personRepository.findByNameContainingIgnoreCase(name);
    }
    public void  delete(Long id){
        personRepository.deleteById(id);
    }

}
