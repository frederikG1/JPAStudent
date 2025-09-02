package org.example.jpastudent.repositories;

import org.example.jpastudent.model.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
class StudentRepositoryTest {

    @Autowired
    StudentRepository studentRepository;

    @Test
    void testOneFrede() {
        List<Student> lst = studentRepository.findAllByName("Frede");
        assertEquals(1, lst.size());
    }

    @Test
    void testOnePeter() {
        Student s2 = new Student();
        s2.setName("Peter");
        s2.setBornDate(2015, 8, 15);
        studentRepository.save(s2);

        List<Student> lst = studentRepository.findAllByName("Peter");
        assertEquals(2, lst.size());
    }

}