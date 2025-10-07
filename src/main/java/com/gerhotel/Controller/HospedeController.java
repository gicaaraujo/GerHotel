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

import com.gerhotel.Entity.Hospede;
import com.gerhotel.Service.HospedeService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/hospede")
public class HospedeController {
	
private final HospedeService hospedeService;
	

	@Autowired
	public HospedeController(HospedeService hospedeService) {
		this.hospedeService = hospedeService;
	}
	
	@GetMapping
	public ResponseEntity<Hospede> getProductById(@PathVariable Long id){
		Hospede hospede = hospedeService.getHospedeById(id);
		if(hospede != null) {
			return ResponseEntity.ok(hospede);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Hospede>> getAllHospedes(){
		List<Hospede> hospedes = hospedeService.getAllHospedes();
		return ResponseEntity.ok(hospedes);
	}
	
	@PostMapping("/")
	public ResponseEntity<Hospede> criarHospede(@RequestBody @Valid Hospede hospede){
		Hospede criarHospede = hospedeService.salvarHospede(hospede);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarHospede);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Hospede> updateHospede(@PathVariable Long id, @RequestBody @Valid Hospede hospede){
		Hospede updatedHospede = hospedeService.updateHospede(id, hospede);
		if(updatedHospede != null) {
			return ResponseEntity.ok(updatedHospede);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Hospede> deleteHospede(@PathVariable Long id){
		boolean deleted = hospedeService.deleteHospede(id);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
			
		}
	}
}
