package org.projects.springboot.Controller;

import org.projects.springboot.Service.IOCService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class IOCController {

    @Autowired
    private IOCService iocService;

    public IOCController() {
        System.out.println("IOCController constructor called with hash : " + this.hashCode());
    }

    @GetMapping("/IOCcheck")
    public void IOCcheck() {
        System.out.println("IOCcheck called with hash : " + iocService.hashCode());
    }
}
