package br.dev.maxandriani.spring_bootcamp.rest.v1;

import org.springframework.web.bind.annotation.RequestParam;

import java.util.Optional;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/v1/hello")
public class HelloController {
    
    @GetMapping
    public String getHello(@RequestParam Optional<String> world) {
        return "Hello " + world.orElse("World") + "!";
    }
    
}