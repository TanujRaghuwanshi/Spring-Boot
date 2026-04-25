package com.example.springmvc.dao;
import java.util.*;
import com.example.springmvc.model.Alien;
import jakarta.persistence.EntityManager;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

@Component
public class AlienDao {
    
    @Autowired
    private EntityManager entityManager;

    @Transactional
    public List<Alien> getAlien(){
        List<Alien> aliens = entityManager.createQuery("from Alien", Alien.class).getResultList();
        return aliens;
    }

    @Transactional
    public void addAlien(Alien a){
        entityManager.persist(a);
    }
}
