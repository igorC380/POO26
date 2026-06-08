package com.adopet.adopetbackend.repository;

import com.adopet.adopetbackend.model.Animal;
import com.adopet.adopetbackend.model.StatusAnimal;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface AnimalRepository extends JpaRepository<Animal, UUID> {
    Optional<Animal> findByNome(String nome);
    List<Animal> findByStatus(StatusAnimal status);
    List<Animal> findByNomeContainingIgnoreCaseAndEspecieContainingIgnoreCaseAndStatus(
        String nome, String especie, StatusAnimal status);
}
