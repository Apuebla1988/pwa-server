package com.puebla.compras.repository;
import com.puebla.compras.clases.Compra;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductoRepositorio extends JpaRepository<Compra, Long> {
}
