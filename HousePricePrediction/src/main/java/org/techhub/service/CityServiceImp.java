package org.techhub.service;

import java.util.List;
import java.util.Set;

import org.techhub.model.CityModel;
import org.techhub.model.WardModel;
import org.techhub.repository.CityRepositoryImp;

public class CityServiceImp implements CityService {
	CityRepositoryImp cityRepository = new CityRepositoryImp();

	@Override
	public boolean addNewCity(CityModel model) {
		return cityRepository.addNewCity(model);
	}

	@Override
	public Set<CityModel> getAllCities(String distName) {
		return cityRepository.getAllCities(distName);
	}

	@Override
	public boolean addWard(WardModel wardModel) {
		return cityRepository.addWard(wardModel);
	}

	@Override
	public int getCityIdByName(String cityName, int distId, int stateId) {

		return cityRepository.getCityIdByName(cityName, distId, stateId);
	}

	public CityModel getCityName(String cityName) {
		return cityRepository.getCityName(cityName);
	}

	public boolean isDeleteCity(String cityName, int distId, int stateId) {
		return cityRepository.isDeleteCity(cityName, distId, stateId);
	}

	@Override
	public List<WardModel> getAllWards(String CityName) {
		return cityRepository.getAllWards(CityName);
	}

	@Override
	public int getWardIdByName(String wardName, int cityId, String pinCode) {
		return cityRepository.getWardIdByName(wardName, cityId, pinCode);
	}
}
