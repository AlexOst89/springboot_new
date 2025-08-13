package com.kata.springboot.springboot_new.dao;

import com.kata.springboot.springboot_new.model.User;
import jakarta.persistence.EntityManager;
import jakarta.persistence.PersistenceContext;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Repository
public class UserDaoImp implements UserDao {

   @PersistenceContext
   private EntityManager entityManager;

   @Transactional
   @Override
   public List<User> getAllUsers() {
      return entityManager.createQuery("from User", User.class).getResultList();
   }

   @Transactional
   @Override
   public void saveUser(User user) {
      entityManager.merge(user);  // Используйте merge вместо saveOrUpdate
   }

   @Transactional
   @Override
   public User getUser(int id) {
      return entityManager.find(User.class, id);
   }

   @Transactional
   @Override
   public void deleteUser(int id) {
      User deleteUser = entityManager.find(User.class, id);
      entityManager.remove(deleteUser);
   }
}
