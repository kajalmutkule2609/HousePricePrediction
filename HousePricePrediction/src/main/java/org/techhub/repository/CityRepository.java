package org.techhub.repository;

import java.util.*;

import org.techhub.model.CityModel;
import org.techhub.model.StateModel;
import org.techhub.model.WardModel;

public interface CityRepository {
	public boolean addNewCity(CityModel model);

	public Set<CityModel> getAllCities(String distName);

	public int getCityIdByName(String cityName, int distId, int stateId);

	public boolean addWard(WardModel wardModel);

	public CityModel getCityName(String cityName);

	public boolean isDeleteCity(String cityName, int distId, int stateId);

	public List<WardModel> getAllWards(String CityName);

	public int getWardIdByName(String wardName, int cityId, String pinCode);

}
