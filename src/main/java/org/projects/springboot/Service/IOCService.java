package org.projects.springboot.Service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;

@Service
public class IOCService {

    //constructor
    public IOCService() {
        System.out.println("IOCService constructor called with hash : " + this.hashCode());
    }
}
