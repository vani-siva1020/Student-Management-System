
package org.example.studentapi.repository;

import org.example.studentapi.entity.Student;
import org.springframework.data.jpa.repository.JpaRepository;

    public interface StudentRepository extends JpaRepository<Student, Long>{

    }


