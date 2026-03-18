package br.senac.tads.dsw.exemplo0;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ExemploController {

    @GetMapping
    public String gerarJson() {
        Exemplo ex = new Exemplo(1, "Ciclano de Souza", "ciclano@email.com");
        String json = """
                {
                    "id': %d,
                    "nome": "%s",
                    "email": "%s"
                }
                """.formatted(ex.getId(), ex.getNome(), ex.getEmail());

        return json;
    }

    @GetMapping("/v3")
    public Exemplo gerarJsonV3() {
        return new Exemplo(3, "Beltrana dos Santos", "beltrana@email.com");
    }
    
}