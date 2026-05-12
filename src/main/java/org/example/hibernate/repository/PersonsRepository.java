package org.example.hibernate.repository;

import org.example.hibernate.entity.Person;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface PersonsRepository extends JpaRepository<Person, Long> {
    @Query("select P from Person p where p.cityOfLiving = :city")
    List<Person> findByCityOfLiving(String cityOfLiving);

    @Query("select p from Person p where p.age < :age order by p.age asc")
    List<Person> findByAgeLessThanOrderByAgeAsc(Integer age);

    @Query("select p from Person p where p.name = :name and p.surname = :surname")
    Optional<Person> findByNameAndSurname(String name, String surname);
}
