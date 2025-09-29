package org.techhub.service;

import java.util.Optional;
import java.util.Set;

import org.techhub.model.DistrictModel;
import org.techhub.model.StateModel;
import org.techhub.repository.Query;
import org.techhub.repository.StateRepositoryImp;

public class StateServiceImp implements StateService {

	StateRepositoryImp stateRepository = new StateRepositoryImp();

	public boolean isAddNewState(StateModel model) {
		return stateRepository.isAddNewState(model);
	}

	@Override
	public Optional<Set<StateModel>> getAllStates() {
		return stateRepository.getAllStates();
	}

	@Override
	public String getStateByName(String stateName) {
		return Query.getStateByName;
	}

	@Override
	public boolean isDeleteState(String stateName) {
		return stateRepository.isDeleteState(stateName);
	}

	@Override
	public boolean isUpdateState(String currName, String newName) {
		return stateRepository.isUpdateState(currName, newName);
	}

	@Override
	public boolean isAssociateDistToState(String stateName, String distName) {
		return stateRepository.isAssociateDistToState(stateName, distName);
	}

	@Override
	public boolean isAddBulkDistrict(String stateName, String fileName) {
		return stateRepository.isAddBulkDistrict(stateName, fileName);
	}

	@Override
	public Set<DistrictModel> getAllDistricts(String stateName) {
		return stateRepository.getAllDistricts(stateName);
	}

	@Override
	public int getDistIdByDistName(String distName) {
		return stateRepository.getDistIdByDistName(distName);
	}

	@Override
	public StateModel getStateName(String stateName) {
		return stateRepository.getStateName(stateName);
	}

	@Override
	public DistrictModel getDistrictByName(String distName) {
		return stateRepository.getDistrictByName(distName);
	}

	@Override
	public int getStateIdByStateName(String statename) {
		return stateRepository.getStateIdByStateName(statename);
	}

	@Override
	public boolean isDeleteDistrict(String distName) {
		return stateRepository.isDeleteDistrict(distName);
	}

	@Override
	public boolean isUpdateDistrict(String stateName, String currentName, String newName) {
		return stateRepository.isUpdateDistrict(stateName, currentName, newName);
	}
}
