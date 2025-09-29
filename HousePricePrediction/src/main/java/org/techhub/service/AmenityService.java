package org.techhub.service;

import java.util.List;

import org.techhub.model.*;

public interface AmenityService {
	public boolean addNewAmenity(AmenityModel model);

	public boolean addNewProperty(PropertyModel model);

	public int getAmenityIdByname(String amenity);

	public List<AmenityModel> getAllAmenities();
}
