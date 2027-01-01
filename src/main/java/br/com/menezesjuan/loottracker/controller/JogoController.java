package br.com.menezesjuan.loottracker.controller;

import br.com.menezesjuan.loottracker.dto.JogoRequest;
import br.com.menezesjuan.loottracker.dto.JogoResponse;
import br.com.menezesjuan.loottracker.model.Jogo;
import br.com.menezesjuan.loottracker.repository.JogoRepository;
import java.net.URI;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.util.UriComponentsBuilder;

/**
 * Endpoints de jogos.
 *
 * O CRUD está completo: criar, listar, buscar por id, editar e
 * excluir. Validação dos campos com tratamento de erros é o Dia 5 —
 * por enquanto, um corpo inválido ainda pode estourar como erro do
 * servidor, e eu sei disso. O que já trato aqui é o id que não
 * existe: respondo 404, porque "não achei" não é erro do servidor,
 * é o cliente pedindo algo que não está no catálogo.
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

    /**
     * GET /jogos/{id} — busca um jogo pelo id.
     *
     * O findById devolve um Optional, que é o Java me obrigando a
     * pensar no caso "e se não existir?": se existir, converto para
     * a resposta; se não, 404 sem corpo.
     */
    @GetMapping("/{id}")
    public ResponseEntity<JogoResponse> buscarPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(jogo -> ResponseEntity.ok(JogoResponse.de(jogo)))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * PUT /jogos/{id} — substitui os dados de um jogo.
     *
     * PUT é substituição completa: o corpo traz todos os campos,
     * como no POST, e eu aplico em cima da entidade que já está no
     * banco. Id inexistente responde 404 e nada é criado — quem
     * cria é o POST.
     */
    @PutMapping("/{id}")
    public ResponseEntity<JogoResponse> atualizar(@PathVariable Long id,
                                                  @RequestBody JogoRequest request) {
        return repository.findById(id)
                .map(jogo -> {
                    request.atualizar(jogo);
                    return ResponseEntity.ok(JogoResponse.de(repository.save(jogo)));
                })
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    /**
     * DELETE /jogos/{id} — exclui um jogo do catálogo.
     *
     * Sucesso responde 204 No Content: deu certo e não há nada para
     * devolver. Confiro a existência antes de excluir para poder
     * responder 404 quando o id não existe, em vez de fingir que
     * excluí algo que nunca esteve aqui.
     */
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> excluir(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
