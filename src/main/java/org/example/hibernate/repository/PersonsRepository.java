package org.example.hibernate.repository;

import org.example.hibernate.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonsRepository extends JpaRepository<Person, Long> {
    List<Person> findByCityOfLiving(String cityOfLiving);
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);
    Optional<Person> findByNameAndSurname(String name, String surname);
}
