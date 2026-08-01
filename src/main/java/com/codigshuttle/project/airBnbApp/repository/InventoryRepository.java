package com.codigshuttle.project.airBnbApp.repository;

import com.codigshuttle.project.airBnbApp.entity.Inventory;
import com.codigshuttle.project.airBnbApp.entity.Room;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;

public interface InventoryRepository extends JpaRepository<Inventory,Long> {

void deleteByRoom( Room room);

}
