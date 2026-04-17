package org.example.studentapi.service;

import org.example.studentapi.entity.Student;
import org.springframework.stereotype.Service;

public class StudentService {package org.example.student.StudentService;

import org.example.studentapi.DAO.Students;
import org.example.studentapi.StudentRepo.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

    @Service
    public class StudentService {

        @Autowired
        private StudentRepo repo;

        // GET all students
        public List<Student> getAllStudents() {
            return repo.findAll();
        }

        // CREATE student
        public Students createStudent(Students s) {
            return repo.save(s);
        }

        // DELETE student
        public String deleteStudent(int id) {
            repo.deleteById(id);
            return "Student deleted successfully";
        }

        // UPDATE student
        public Students updateStudent(Students s, int id) {
            Students existing = repo.findById(id).orElse(null);

            if (existing != null) {
                existing.setFirstname(s.getFirstname());
                existing.setLastname(s.getLastname());
                existing.setResult(s.getResult());

                return repo.save(existing);  // ✅ correct object
            } else {
                return null;
            }
        }
    }

    service
}
