package dev.honcharov.routing.repository;

import dev.honcharov.routing.entity.Road;
import dev.honcharov.routing.entity.enums.OperatedCities;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RoadRepository extends JpaRepository<Road, Long> {
    List<Road> findByFromOrTo(OperatedCities from, OperatedCities to);
    List<Road> findByFrom(OperatedCities from);
}
