package com.codigshuttle.project.airBnbApp.service;

import com.codigshuttle.project.airBnbApp.entity.Room;

public interface InventoryService {

    void initializeRoomForAYear(Room room);

    void deleteAllInventories(Room room);

}
