package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
    }

    @GetMapping("/nome")
    public String nome() {
        return "Matheus Proensa";
    }

    @GetMapping("/cpf")
    public String cpf() {
        return "123.456.789-00";
    }

    @GetMapping("/endereco")
    public String endereco() {
        return "Matheus Proensa - Rua das Flores, 123";
    }

    @GetMapping("/soma")
    public String soma(@RequestParam int a, @RequestParam int b) {
        return "Resultado: " + (a + b);
    }
    
    @GetMapping("/hello")
    public String hello(@RequestParam(value = "name", defaultValue = "Matheus") String name) {
        return String.format("Hello %s!", name);
    }

    // Exercício 1
@GetMapping("/aluno")
public String aluno() {
    return "Nome: João da Silva\nCurso: Sistemas de Informação";
}

// Exercício 2
@GetMapping("/professor")
public String professor() {
    return "Professor: Ana Paula Canal\nDisciplina: Sistemas Operacionais";
}

// Exercício 3
@GetMapping("/calculadora")
public String calculadora(
        @RequestParam double a,
        @RequestParam double b,
        @RequestParam String operacao) {

    double resultado;

    switch (operacao.toLowerCase()) {

        case "soma":
            resultado = a + b;
            break;

        case "subtracao":
            resultado = a - b;
            break;

        case "multiplicacao":
            resultado = a * b;
            break;

        case "divisao":
            resultado = a / b;
            break;

        default:
            return "Operação inválida!";
    }

    return "Resultado: " + resultado;
}

}