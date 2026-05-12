package org.example.hibernate.controller;

import lombok.RequiredArgsConstructor;
import org.example.hibernate.entity.Person;
import org.example.hibernate.repository.PersonsRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/persons")
@RequiredArgsConstructor
public class PersonController {
    private final PersonsRepository personsRepository;

    @GetMapping("/by-city")
    public List<Person> getPersonByCityOfLiving(@RequestParam String city) {
        return personsRepository.findByCityOfLiving(city);
    }

    @GetMapping("/by-name")
    public ResponseEntity<Person> getByNameEndSurname(@RequestParam String name, @RequestParam String surname) {
        return personsRepository.findByNameAndSurname(name, surname)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/by-age")
    public List<Person> getYoungerPerson(@RequestParam Integer age){
        return personsRepository.findByAgeLessThanOrderByAgeAsc(age);
    }
}
