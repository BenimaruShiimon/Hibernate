package org.example.hibernate.controller;

import lombok.RequiredArgsConstructor;
import org.example.hibernate.entity.Person;
import org.example.hibernate.repository.PersonsRepository;
import org.springframework.web.bind.annotation.*;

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

    @PostMapping // добавил для тестирования!!!
    public Person createPerson(@RequestBody Person person) {
        return personsRepository.save(person);
    }
}
