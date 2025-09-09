package org.example;

import org.example.jpa_hibernate.entity.User;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SessionHibernateExample {

    private void saveUser() {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();

        Transaction transaction = null;
        try (Session session = sessionFactory.openSession()) {
            // Начало транзакции
            transaction = session.beginTransaction();

            // Операции с базой данных
            User newUser = new User();
            newUser.setFirstName("John");
            newUser.setLastName("Doe");

            // Сохраняем объект
            session.persist(newUser);

            // Подтверждаем транзакцию
            transaction.commit();
        } catch (Exception e) {
            if (transaction != null) {
                transaction.rollback(); // Откат транзакции в случае ошибки
            }
            e.printStackTrace();
        }// Закрытие сессии
    }

    private void firstLevelCache() {
        SessionFactory sessionFactory = new Configuration().configure().buildSessionFactory();
        Session session = sessionFactory.openSession();

        // Первый запрос: Hibernate загрузит данные из базы
        User user1 = session.get(User.class, 1L);

        // Второй запрос: данные будут взяты из кеша
        User user1Again = session.get(User.class, 1L);

        // Закрываем сессию: кеш очищается
        session.close();
    }


}
