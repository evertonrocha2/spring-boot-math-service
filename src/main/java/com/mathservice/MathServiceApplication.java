package com.mathservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Ponto de entrada da aplicação.
 *
 * @SpringBootApplication combina três anotações:
 *   - @Configuration: marca a classe como fonte de beans
 *   - @EnableAutoConfiguration: ativa a autoconfiguração do Spring Boot
 *   - @ComponentScan: escaneia os componentes no pacote atual e subpacotes
 *
 * A autoconfiguração detecta spring-boot-starter-web no classpath e configura
 * automaticamente: DispatcherServlet, servidor Tomcat embutido, conversão JSON
 * (Jackson), tratamento de erros e muito mais — sem nenhum XML ou código extra.
 */
@SpringBootApplication
public class MathServiceApplication {

    public static void main(String[] args) {
        SpringApplication.run(MathServiceApplication.class, args);
    }
}
