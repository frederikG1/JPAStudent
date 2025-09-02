package org.example.jpastudent.config;

import org.example.jpastudent.model.Student;
import org.example.jpastudent.repositories.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class InitData implements CommandLineRunner {

    @Autowired
    StudentRepository studentRepository;

    @Override
    public void run(String... args) throws Exception {
        Student s1 = new Student();
        Student s2 = new Student();
        s1.setName("Frede");
        s1.setBornDate(2010, 11, 12);
        s1.setBornTime(10, 11, 12);
        studentRepository.save(s1);

        s2.setName("Peter");
        s2.setBornDate(2015, 8, 15);
        s2.setBornTime(10, 18, 12);
        studentRepository.save(s2);


    }
}
