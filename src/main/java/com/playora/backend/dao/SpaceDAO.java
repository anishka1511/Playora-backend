package com.playora.backend.dao;

import com.playora.backend.entity.Space;

import java.util.List;

public interface SpaceDAO {
    void addSpace(Space space);
    Space findSpaceById(Long id);

    List<Space> findSpacesBYVenue(Long venueId);

    void updateSpace(Space space);

    void deleteSpaceById(Long id);
}
