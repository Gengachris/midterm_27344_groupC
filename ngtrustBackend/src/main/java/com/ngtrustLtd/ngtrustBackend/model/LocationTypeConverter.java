package com.ngtrustLtd.ngtrustBackend.model;

import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

@Converter(autoApply = false)
public class LocationTypeConverter implements AttributeConverter<LocationType, String> {

    @Override
    public String convertToDatabaseColumn(LocationType attribute) {
        return attribute == null ? null : attribute.name();
    }

    @Override
    public LocationType convertToEntityAttribute(String dbData) {
        if (dbData == null || dbData.trim().isEmpty()) {
            return null;
        }
        return LocationType.valueOf(dbData.trim().toUpperCase());
    }
}
