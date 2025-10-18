package br.com.cassio.tarefa_api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import br.com.cassio.tarefa_api.model.Tarefa;
import br.com.cassio.tarefa_api.repository.TarefaRepository;

import java.util.List;
import java.util.Optional;

@RestController // Define classe REST Controller
@RequestMapping("/tarefas") // Requisições iniciadas com "/tarefas" devem vir para cá
public class TarefaController {

    // Injeção de Dependência:
    // Pede ao Spring para instanciar o repositório
    @Autowired
    private TarefaRepository tarefaRepository;

    // --- ENDPOINT 1: Criar Tarefa (POST /tarefas) ---
    // @PostMapping diz que este método responde a requisições POST
    // @RequestBody diz que o objeto "tarefa" virá no corpo da requisição JSON
    @PostMapping
    public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
        // Usa o repository para salvar a tarefa recebida no banco
        return tarefaRepository.save(tarefa);
    }

    // --- ENDPOINT 2: Listar Todas (GET /tarefas) ---
    // @GetMapping diz que este método responde a requisições GET
    @GetMapping
    public List<Tarefa> listarTarefas() {
        // Usa o repository para buscar todas as tarefas no banco
        return tarefaRepository.findAll();
    }

    // --- ENDPOINT 3: Buscar por ID (GET /tarefas/{id}) ---
    // {id} é uma variável na URL.
    // @PathVariable("id") pega esse valor da URL e joga na variável "id" do método
    @GetMapping("/{id}")
    public Optional<Tarefa> buscarTarefaPorId(@PathVariable Long id) {
        // Usa o repository para buscar uma tarefa específica pelo ID
        return tarefaRepository.findById(id);
        // Retorna Optional<> pois a tarefa pode não existir
    }

    // --- ENDPOINT 4: Atualizar Tarefa (PUT /tarefas/{id}) ---
    // @PutMapping também usa @PathVariable e @RequestBody
    @PutMapping("/{id}")
    public Tarefa atualizarTarefa(@PathVariable Long id, @RequestBody Tarefa tarefaAtualizada) {
        // 1. Seta o ID da URL no objeto recebido (garantia)
        tarefaAtualizada.setId(id);
        // Método save():
        // Se o objeto tem um ID que já existe no banco, ele atualiza.
        // Se o ID não existe (ou é nulo), ele cria.
        return tarefaRepository.save(tarefaAtualizada);
    }

    // --- ENDPOINT 5: Deletar Tarefa (DELETE /tarefas/{id}) ---
    @DeleteMapping("/{id}")
    public void deletarTarefa(@PathVariable Long id) {
        // Usa o repository para deletar a tarefa por ID
        tarefaRepository.deleteById(id);
        // Não retorna nada (só um status 200 OK ou 204 No Content)
    }
}