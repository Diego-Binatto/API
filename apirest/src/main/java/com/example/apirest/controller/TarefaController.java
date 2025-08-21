package com.example.apirest.controller;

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

import com.example.apirest.model.Tarefa;
import com.example.apirest.repository.TarefaRepository;

@RestController
@RequestMapping({ "/tarefas" })
public class TarefaController {
	private TarefaRepository tarefaRepository;

	public TarefaController(TarefaRepository tarefaRepository) {
		this.tarefaRepository = tarefaRepository;
	}

	@GetMapping
	public List<Tarefa> findAll() {
		return tarefaRepository.findAll();
	}

	@GetMapping(path = { "/{id}" })
	public ResponseEntity<Tarefa> findById(@PathVariable long id) {
		return tarefaRepository.findById(id).map(tarefa -> ResponseEntity.ok().body(tarefa))
				.orElse(ResponseEntity.notFound().build());
	}

	@PostMapping
	public Tarefa criarTarefa(@RequestBody Tarefa tarefa) {
		return tarefaRepository.save(tarefa);
	}

	@PutMapping(value = "/{id}")
	public ResponseEntity<?> update(@PathVariable("id") long id, @RequestBody Tarefa tarefaAtualizada) {
		return tarefaRepository.findById(id).map(tarefa -> {
			tarefa.setNome(tarefaAtualizada.getNome());
			tarefa.setDataEntrega(tarefaAtualizada.getDataEntrega());
			tarefa.setResponsavel(tarefaAtualizada.getResponsavel());
			

			Tarefa updated = tarefaRepository.save(tarefa);
			return ResponseEntity.ok().body(updated);
		}).orElse(ResponseEntity.notFound().build());
	}

	@DeleteMapping(path = { "/{id}" })
	public ResponseEntity<?> deletarTarefa(@PathVariable long id) {
		return tarefaRepository.findById(id).map(tarefa -> {
			tarefaRepository.deleteById(id);
			return ResponseEntity.ok().build();
		}).orElse(ResponseEntity.notFound().build());
	}

}