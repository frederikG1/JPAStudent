package org.example.jpastudent.controller;

import org.example.jpastudent.model.UniCode;
import org.example.jpastudent.repositories.UniCodeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class UniRestController {

    @Autowired
    UniCodeRepository uniCodeRepository;

    @GetMapping("/unicode/{i}")
    public String unicodeToChar(@PathVariable int i) {

        char c = (char)i;

        return "unicode=" + i + " char=" + c;
    }

    @GetMapping("/char/{c}")
    public String charToUnicode(@PathVariable char c) {

        int i = (int)c;

        return "char=" + c + " unicode=" + i;
    }//http://localhost:8080/char/a - ændrer man til b.. c.. osv */

    @GetMapping("/char/")
    public List<UniCode> uniCodeList() {
        List<UniCode> uniCodeList = uniCodeRepository.findAll();
        return uniCodeList;
    }//http://localhost:8080/char/ - viser listen med unicode-chars (samme tabel som i MySql
}
