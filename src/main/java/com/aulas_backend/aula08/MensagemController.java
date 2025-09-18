package com.aulas_backend.aula08;

import org.springframework.web.bind.annotation.*;
import java.util.ArrayList;
import java.util.List;
import com.aulas_backend.aula08.MensagemDTO;

@RestController
@RequestMapping("/mensagens")
public class MensagemController {

    private List<String> mensagens = new ArrayList<>();

    @GetMapping
    public List<String> listar() {
        return mensagens;
    }

    @PostMapping
    public String adicionar(@RequestBody MensagemDTO dto) {
        mensagens.add(dto.id, dto.mensagem);
        return "Mensagem adicionada com sucesso";
    }

    @DeleteMapping
    public String remover(@RequestBody MensagemDTO dto) {
        mensagens.remove(dto.id);
        return "Mensagem removida com sucesso";
    }

    @PutMapping
    public String atualizar(@RequestBody MensagemDTO dto) {
        mensagens.set(dto.id, dto.mensagem);
        return "Mensagem atualizada com sucesso";
    }
}
