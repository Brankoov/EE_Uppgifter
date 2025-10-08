package se.brankoov.demo1.service;

import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Service;

@Primary
@Service
public class JpaStudentService implements StudentService

    //Uppgift 6 kördes denna eftersom den är annoterad med @Primary!
{
    @Override
    public String getStudentInfo (Long id) {
        return "Hello from JPA (id = " + id + ")";
    }
}

