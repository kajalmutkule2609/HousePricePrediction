package org.techhub.repository;

import java.util.*;

import org.techhub.model.*;

public interface AmenityRepository {
	public boolean addNewAmenity(AmenityModel model);

	public boolean addNewProperty(PropertyModel model);

	public int getAmenityIdByname(String amenity);

	public List<AmenityModel> getAllAmenities();

}
