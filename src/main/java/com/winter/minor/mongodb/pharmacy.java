package com.winter.minor.mongodb;

import lombok.Builder;
import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.geo.GeoJsonPoint;
import org.springframework.data.mongodb.core.index.GeoSpatialIndexed;
import org.springframework.data.mongodb.core.mapping.Document;

@Document(collection = "pharmacy")
@Data
@Builder
public class Pharmacy {
    @Id
    private String id;
    private String name;
    private String phone;
    private String address;

    @GeoSpatialIndexed
    private GeoJsonPoint location;
}