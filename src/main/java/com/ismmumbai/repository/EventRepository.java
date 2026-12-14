package com.ismmumbai.repository;

import com.ismmumbai.entity.Event;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface EventRepository extends JpaRepository<Event, Long> {

    List<Event> findAllByOrderByDisplayOrderAsc();

    List<Event> findAllByOrderByEventDateDesc();
}
