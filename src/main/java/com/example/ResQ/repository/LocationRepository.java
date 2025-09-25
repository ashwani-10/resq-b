package com.example.ResQ.repository;

import com.example.ResQ.model.Location;
import org.locationtech.jts.geom.Point;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;
import java.util.UUID;

public interface LocationRepository extends JpaRepository<Location, UUID> {

    @Query(value = "SELECT * FROM location l " +
                    "WHERE ST_DWithin(l.geo_Point, :userCurrentGeoPoint, :radius)",nativeQuery = true )
    List<Location> findAllUserWithInRadius(Point userCurrentGeoPoint, double radius);
}
