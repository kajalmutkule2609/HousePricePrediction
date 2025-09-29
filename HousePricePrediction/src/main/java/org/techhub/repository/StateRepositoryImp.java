package org.techhub.repository;

import java.io.BufferedReader;
import java.io.FileReader;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

import org.apache.log4j.Logger;
import org.techhub.CustomException.StateException;
import org.techhub.model.DistrictModel;
import org.techhub.model.StateModel;

public class StateRepositoryImp extends DBState implements StateRepository {
	Set<StateModel> set = new HashSet<StateModel>();
	Set<DistrictModel> dist = new HashSet<DistrictModel>();
	Logger logger = Logger.getLogger(StateRepositoryImp.class);

	@Override
	public boolean isAddNewState(StateModel model) {

		try {
			stmt = conn.prepareStatement("insert into StateMaster values('0',?)");
			stmt.setString(1, model.getStateName());
			int value = stmt.executeUpdate();
			return value > 0 ? true : false;
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex);
		}
		return false;
	}

	@Override
	public Optional<Set<StateModel>> getAllStates() {

		set.clear();
		String query = "Select * from StateMaster";
		try {
			stmt = conn.prepareStatement(query);
			rs = stmt.executeQuery();
			while (rs.next()) {
				set.add((new StateModel(rs.getInt(1), rs.getString(2))));
			}
			return Optional.ofNullable(set);
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex);
		}
		return Optional.empty();
	}

	@Override
	public boolean isDeleteState(String stateName) {

		try {
			int stateId = this.getStateIdByStateName(stateName);
			if (stateId != -1) {
				stmt = conn.prepareStatement("delete from StateMaster where stateId=?");
				stmt.setInt(1, stateId);
				int value = stmt.executeUpdate();
				set.clear();
				getAllStates();
				return value > 0 ? true : false;
			} else {
				return false;
			}
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
		}
		return false;
	}

	public StateModel getStateName(String stateName) {

		try {
			stmt = conn.prepareStatement(Query.getStateByName);
			stmt.setString(1, stateName);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return new StateModel(rs.getInt(1), rs.getString(2));
			}
		} catch (StateException s) {
			logger.error("State not found:" + s.getErrorMessage());
		} catch (SQLException e) {
			logger.error("Error is: " + e);
		}
		return null;
	}

	@Override
	public int getStateIdByStateName(String stateName) {

		try {
			stmt = conn.prepareStatement("select stateid from statemaster where statename=?");
			stmt.setString(1, stateName);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return -1;
			}
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
			return -1;
		}
	}

	@Override
	public boolean isUpdateState(String currentName, String newName) {

		try {
			int stateId = this.getStateIdByStateName(currentName);
			stmt = conn.prepareStatement("update statemaster set statename=? where stateId=?");
			stmt.setString(1, newName);
			stmt.setInt(2, stateId);
			int value = stmt.executeUpdate();
			set.clear();
			getAllStates();
			return value > 0;
		} catch (Exception e) {
			logger.fatal("Error In Updating state:" + e);
			return false;
		}
	}

	@Override
	public boolean isAssociateDistToState(String stateName, String distName) {
		try {
			cstmt = conn.prepareCall(("call saveDistrict(?,?)"));
			cstmt.setString(1, stateName);
			cstmt.setString(2, distName);
			int result = cstmt.executeUpdate();
			return result > 0;
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
			return false;
		}
	}

	@Override
	public boolean isAddBulkDistrict(String stateName, String fileName) {
		try {
			String state = stateName + ".csv";
			BufferedReader br = new BufferedReader(new FileReader(fileName));
			String distName;
			int result = 0;
			if (state.equals(fileName)) {
				while ((distName = br.readLine()) != null) {
					cstmt = conn.prepareCall("{call saveDistrict(?,?)}");
					cstmt.setString(1, stateName);
					cstmt.setString(2, distName);
					result = cstmt.executeUpdate();
				}
				return result > 0;
			} else {
				System.out.println("State Name does not match with FileName");
				return false;
			}
		} catch (Exception e) {
			logger.error("Error is:" + e);
			return false;
		}
	}

	@Override
	public Set<DistrictModel> getAllDistricts(String stateName) {
		String query = "Select d.distId, d.distName from Districtmaster d "
				+ "inner join StateDistrictJoin stj on d.distId = stj.distId "
				+ "inner join StateMaster sm on sm.stateId = stj.stateId " + "where sm.stateName = ?";

		Set<DistrictModel> districts = new HashSet<>();

		try {
			stmt = conn.prepareStatement(query);
			stmt.setString(1, stateName);
			try (ResultSet rs = stmt.executeQuery()) {
				while (rs.next()) {
					DistrictModel model = new DistrictModel(rs.getInt(1), rs.getString(2));
					districts.add(model);
				}
			}
		} catch (Exception ex) {
			logger.fatal("Error fetching districts: " + ex.getMessage());
		}
		return districts;
	}

	@Override
	public int getDistIdByDistName(String distName) {
		try {
			stmt = conn.prepareStatement("select distid from DistrictMaster where distname=?");
			stmt.setString(1, distName);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return -1;
			}
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
			return -1;
		}
	}

	@Override
	public DistrictModel getDistrictByName(String distName) {
		try {
			stmt = conn.prepareStatement(Query.getDistrictByName);
			stmt.setString(1, distName);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return new DistrictModel(rs.getInt(1), rs.getString(2));
			} else {
				throw new StateException("State Not Found:" + distName);
			}
		} catch (Exception e) {
			logger.fatal("Error is:" + e);
			return null;
		}
	}

	public boolean isDeleteDistrict(String distName) {
		try {
			int distId = this.getDistIdByDistName(distName);
			if (distId != -1) {
				stmt = conn.prepareStatement("delete from DistrictMaster where distId=?");
				stmt.setInt(1, distId);
				int value = stmt.executeUpdate();
				set.clear();
				getAllStates();
				return value > 0 ? true : false;
			} else {
				return false;
			}
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
		}
		return false;
	}

	public boolean isUpdateDistrict(String stateName, String currentName, String newName) {
		try {
			DistrictModel dist = getDistrictByName(currentName);
			if (dist != null) {
				stmt = conn.prepareStatement("update Districtmaster set Distname=? where DistId=?");
				stmt.setString(1, newName);
				stmt.setInt(2, dist.getDistId());
				int value = stmt.executeUpdate();
				set.clear();
				getAllDistricts(stateName);
				return value > 0;
			} else {
				return false;
			}
		} catch (Exception e) {
			logger.fatal("Error: " + e.getMessage());
			return false;
		}
	}

}
