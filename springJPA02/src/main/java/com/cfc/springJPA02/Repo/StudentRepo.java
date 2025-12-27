package com.cfc.springJPA02.Repo;

import com.cfc.springJPA02.entity.Laptop;
import com.cfc.springJPA02.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

public interface StudentRepo extends JpaRepository<Student,Long > {
}
