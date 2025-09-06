package org.example.jpastudent.config;

import org.example.jpastudent.model.Student;
import org.example.jpastudent.model.UniCode;
import org.example.jpastudent.repositories.StudentRepository;
import org.example.jpastudent.repositories.UniCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import java.util.HashSet;
import java.util.Set;

@Component
public class InitData implements CommandLineRunner {

    @Autowired
    StudentRepository studentRepository;

    @Autowired
    UniCodeRepository uniCodeRepository;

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

        SaveUniCodeChar();
    }

    public void SaveUniCodeChar() {
        Set<Character> characters = new HashSet<>();

        //Tager Unicode fra 65-90 - credits til wikipedia
        for(char c = 'A'; c <= 'Z'; c++) {
            characters.add(c);
        }

        //Tager Unicode fra 97-122 - credits til wikipedia
        for(char c = 'a'; c <= 'z'; c++) {
            characters.add(c);
        }

        for(Character c : characters) {
            int unicode = (int)c;
            UniCode uniCode = new UniCode();
            uniCode.setDescription("I love this character");
            uniCode.setUnicode(unicode);
            uniCode.setBogstav(c);

            uniCodeRepository.save(uniCode);
        }
    }

}
