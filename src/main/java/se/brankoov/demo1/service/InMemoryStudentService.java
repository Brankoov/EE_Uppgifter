package se.brankoov.demo1.service;

import org.springframework.stereotype.Service;

@Service
public class InMemoryStudentService implements StudentService {
    @Override
    public String getStudentInfo (Long id) {
        return "Hello from InMemory (id = " + id + ")";
    }
}
