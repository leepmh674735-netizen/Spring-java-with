package com.winter.minor.mongodb;

import org.springframework.boot.ApplicationArguments;
import org.springframework.boot.ApplicationRunner;
import org.springframework.data.geo.Distance;
import org.springframework.data.geo.Metrics;
import org.springframework.data.geo.Polygon;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.stereotype.Component;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

@Component
@RequiredArgsConstructor
@Slf4j
public class PharmacyApplication implements ApplicationRunner {

    private final PharmacyRepository pharmacyRepository;
   
    @Override
    public void run(ApplicationArguments args) throws Exception {
	   
        // 126.9776214 (경도/X), 37.5637072 (위도/Y)
        var point = new GeoJsonPoint(126.9776214, 37.5637072);
        var distance = new Distance(2.0, Metrics.KILOMETERS);
        
        var pharmaciesNear = pharmacyRepository.findByLocationNear(point, distance);
        log.info("find {} pharmacies: near", pharmaciesNear.size());
        log.info("{}", pharmaciesNear);
	   
        var pharmaciesWithin = pharmacyRepository.findByLocationWithin(new Polygon(
            new GeoJsonPoint(126.734086, 37.715133),
            new GeoJsonPoint(127.269311, 37.715133),
            new GeoJsonPoint(127.269311, 37.413294),
            new GeoJsonPoint(126.734086, 37.413294)
        ));
        log.info("find {} pharmacies within", pharmaciesWithin.size());
        log.info("{}", pharmaciesWithin);
    }
}