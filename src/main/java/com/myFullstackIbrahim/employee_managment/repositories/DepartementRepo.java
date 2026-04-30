package com.myFullstackIbrahim.employee_managment.repositories;

import com.myFullstackIbrahim.employee_managment.entities.Departement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.UUID;

@Repository
public interface DepartementRepo extends JpaRepository<Departement, UUID> {
}
//👉 In JpaRepository<T, ID>:
//
//Generic	Meaning
//T	The Entity class
//ID	The type of the primary key
/*
🔥 The key idea
public interface EmployeeRepository extends JpaRepository<Employee, UUID>

👉 You did NOT implement anything
👉 BUT Spring creates the implementation for you at runtime

🧠 How does this work?

Spring uses:

        👉 Dynamic Proxy + Reflection

        At runtime, Spring does something like:

EmployeeRepository repo = new GeneratedClass(); // created by Spring

This generated class:

        implements your interface
already contains .save(), .findById(), etc.
        ✅ Where do .save() and .find() come from?

From:

JpaRepository<T, ID>

Which extends:

JpaRepository
   ↳ PagingAndSortingRepository
        ↳ CrudRepository


 */

/*
* 🔥 What is Hibernate?

👉 Hibernate is an ORM framework

ORM = Object Relational Mapping

🧠 Simple definition

👉 Hibernate lets you:

Work with Java objects instead of SQL tables
* */