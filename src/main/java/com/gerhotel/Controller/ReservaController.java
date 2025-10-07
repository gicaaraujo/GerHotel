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

import com.gerhotel.Entity.Reserva;
import com.gerhotel.Service.ReservaService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/reserva")
public class ReservaController {

private final ReservaService reservaService;
	

	@Autowired
	public ReservaController(ReservaService reservaService) {
		this.reservaService = reservaService;
	}
	
	@GetMapping
	public ResponseEntity<Reserva> getProductById(@PathVariable Long id){
		Reserva reserva = reservaService.getReservaById(id);
		if(reserva != null) {
			return ResponseEntity.ok(reserva);
		} else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@GetMapping("/")
	public ResponseEntity<List<Reserva>> getAllReservas(){
		List<Reserva> reservas = reservaService.getAllReservas();
		return ResponseEntity.ok(reservas);
	}
	
	@PostMapping("/")
	public ResponseEntity<Reserva> criarReserva(@RequestBody @Valid Reserva reserva){
		Reserva criarReserva = reservaService.salvarReserva(reserva);
		return ResponseEntity.status(HttpStatus.CREATED).body(criarReserva);
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Reserva> updateReserva(@PathVariable Long id, @RequestBody @Valid Reserva reserva){
		Reserva updatedReserva = reservaService.updateReserva(id, reserva);
		if(updatedReserva != null) {
			return ResponseEntity.ok(updatedReserva);
		}else {
			return ResponseEntity.notFound().build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Reserva> deleteReserva(@PathVariable Long id){
		boolean deleted = reservaService.deleteReserva(id);
		if(deleted) {
			return ResponseEntity.status(HttpStatus.NO_CONTENT).build();
		}else {
			return ResponseEntity.notFound().build();
			
		}
	}
}
