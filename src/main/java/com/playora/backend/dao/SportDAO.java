package com.playora.backend.dao;

import com.playora.backend.entity.Sport;

import java.util.List;

public interface SportDAO {
    List<Sport> findAllSports();
    Sport findSportById(Long id);
}
