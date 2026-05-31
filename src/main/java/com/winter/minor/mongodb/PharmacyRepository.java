package com.winter.minor.mongodb;

import java.awt.Point;
import java.awt.Polygon;
import java.util.List;

import org.springframework.data.geo.Distance;

public interface PharmacyRepository extends MongoRepository<Pharmacy, String>{
   List<Pharmacy> findByLocationNear(Point point, Distance distance);
   List<Pharmacy> findByLocationWithin(Polygon polygon);
}
