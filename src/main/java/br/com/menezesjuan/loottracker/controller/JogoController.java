package br.com.menezesjuan.loottracker.controller;

import br.com.menezesjuan.loottracker.dto.JogoRequest;
import br.com.menezesjuan.loottracker.dto.JogoResponse;
import br.com.menezesjuan.loottracker.model.Jogo;
import br.com.menezesjuan.loottracker.repository.JogoRepository;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Endpoints de jogos.
 *
 * Hoje entram só criar e listar. Busca por id, edição e exclusão
 * são o Dia 4, e validação com tratamento de erros é o Dia 5 —
 * por enquanto, um corpo inválido ainda estoura como erro do
 * servidor, e eu sei disso.
 *
 * O repositório chega pelo construtor (injeção de dependência):
 * o Spring cria a implementação do JogoRepository e me entrega
 * pronta, sem eu instanciar nada na mão.
 */
@RestController
@RequestMapping("/jogos")
public class JogoController {

    private final JogoRepository repository;

    public JogoController(JogoRepository repository) {
        this.repository = repository;
    }

    /**
     * POST /jogos — cadastra um jogo.
     *
     * Respondo 201 Created (e não 200) porque um recurso novo
     * nasceu, e mando o endereço dele no cabeçalho Location:
     * é a convenção REST para "criei, ele mora aqui".
     */
    @PostMapping
    public ResponseEntity<JogoResponse> criar(@RequestBody JogoRequest request,
                                              UriComponentsBuilder uriBuilder) {
        Jogo salvo = repository.save(request.paraEntidade());
        URI location = uriBuilder.path("/jogos/{id}")
                .buildAndExpand(salvo.getId())
                .toUri();
        return ResponseEntity.created(location).body(JogoResponse.de(salvo));
    }

    /** GET /jogos — lista o catálogo inteiro, na ordem do banco. */
    @GetMapping
    public List<JogoResponse> listar() {
        return repository.findAll().stream()
                .map(JogoResponse::de)
                .toList();
    }
}
