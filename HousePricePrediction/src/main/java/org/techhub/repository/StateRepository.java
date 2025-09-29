package org.techhub.repository;

import java.util.Optional;
import java.util.Set;

import org.techhub.model.DistrictModel;
import org.techhub.model.StateModel;

public interface StateRepository {
	public boolean isAddNewState(StateModel model);

	public Optional<Set<StateModel>> getAllStates();

	public boolean isDeleteState(String stateName);

	public int getStateIdByStateName(String stateName);

	public boolean isUpdateState(String currentName, String newName);

	public boolean isAssociateDistToState(String stateName, String distName);

	public boolean isAddBulkDistrict(String stateName, String fileName);

	public Set<DistrictModel> getAllDistricts(String stateName);

	public int getDistIdByDistName(String distName);

	public StateModel getStateName(String stateName);

	public DistrictModel getDistrictByName(String distName);

	public boolean isDeleteDistrict(String distName);

	public boolean isUpdateDistrict(String stateName, String currentName, String newName);
}
