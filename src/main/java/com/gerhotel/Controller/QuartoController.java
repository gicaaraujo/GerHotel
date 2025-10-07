package com.gerhotel.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.gerhotel.Entity.Quarto;
import com.gerhotel.Service.QuartoService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/quarto")
public class QuartoController {

private final QuartoService quartoService;
	

	@Autowired
	public QuartoController(QuartoService quartoService) {
		this.quartoService = quartoService;
	}
	
	@GetMapping
	public ResponseEntity<Quarto> getProductById(@PathVariable Long id){
		Quarto quarto = quartoService.getQuartoById(id);
		if(quarto != null) {
			return ResponseEntity.ok(quarto);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Quarto>> getAllQuartos(){
		List<Quarto> quartos = quartoService.getAllQuartos();
		return ResponseEntity.ok(quartos);
	}
	
	@PostMapping("/")
	public ResponseEntity<Quarto> criarQuarto(@RequestBody @Valid Quarto quarto){
		Quarto criarQuarto = quartoService.salvarQuarto(quarto);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarQuarto);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Quarto> updateQuarto(@PathVariable Long id, @RequestBody @Valid Quarto quarto){
		Quarto updatedQuarto = quartoService.updateQuarto(id, quarto);
		if(updatedQuarto != null) {
			return ResponseEntity.ok(updatedQuarto);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Quarto> deleteQuarto(@PathVariable Long id){
		boolean deleted = quartoService.deleteQuarto(id);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
			
		}
	}
}
