package com.gerhotel.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerhotel.Entity.Reserva;

public interface ReservaRepository extends JpaRepository<Reserva, Long> {

}
