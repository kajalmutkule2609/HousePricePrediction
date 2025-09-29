package org.techhub.service;

import java.util.List;
import java.util.Set;

import org.techhub.model.CityModel;
import org.techhub.model.WardModel;

public interface CityService {
	public boolean addNewCity(CityModel model);

	public Set<CityModel> getAllCities(String distName);

	public int getCityIdByName(String cityName, int distId, int stateId);

	public boolean addWard(WardModel wardModel);

	public CityModel getCityName(String cityName);

	public boolean isDeleteCity(String cityName, int distId, int stateId);

	public List<WardModel> getAllWards(String CityName);

	public int getWardIdByName(String wardName, int stateId, String pinCode);
}
