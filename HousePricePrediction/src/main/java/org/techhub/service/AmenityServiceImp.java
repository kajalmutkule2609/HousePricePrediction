package org.techhub.service;

import java.util.List;

import org.techhub.model.*;
import org.techhub.repository.*;

public class AmenityServiceImp implements AmenityService {
	AmenityRepository ameRepository = new AmenityRepositoryImp();

	@Override
	public boolean addNewAmenity(AmenityModel model) {
		return ameRepository.addNewAmenity(model);
	}

	@Override
	public boolean addNewProperty(PropertyModel model) {
		return ameRepository.addNewProperty(model);
	}

	@Override
	public int getAmenityIdByname(String amenity) {
		return ameRepository.getAmenityIdByname(amenity);
	}

	@Override
	public List<AmenityModel> getAllAmenities() {
		return ameRepository.getAllAmenities();
	}

}
