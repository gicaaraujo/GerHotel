package com.gerhotel.Repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.gerhotel.Entity.Hospede;

public interface HospedeRepository extends JpaRepository<Hospede, Long> {

}
