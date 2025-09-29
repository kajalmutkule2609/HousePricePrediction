package org.techhub.repository;

import java.util.*;

import org.apache.log4j.*;
import org.techhub.CustomException.StateException;
import org.techhub.model.*;

public class CityRepositoryImp extends DBState implements CityRepository {
	Set<StateModel> set = new HashSet<StateModel>();
	Set<DistrictModel> dist = new HashSet<DistrictModel>();
	Logger logger = Logger.getLogger(CityRepositoryImp.class);

	@Override
	public boolean addNewCity(CityModel model) {

		try {
			cstmt = conn.prepareCall(("call saveCity(?,?,?)"));
			cstmt.setString(1, model.getCityName());
			cstmt.setInt(2, model.getDistId());
			cstmt.setInt(3, model.getStateId());
			int result = cstmt.executeUpdate();
			return result > 0;
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
			return false;
		}
	}

	@Override
	public Set<CityModel> getAllCities(String distName) {

		String query = "Select c.cityId, c.cityName from CityMaster c "
				+ "inner join CityDistrictJoin cdj on c.cityId = cdj.cityId "
				+ "inner join DistrictMaster dm on dm.distId = cdj.distId " + "where dm.distName = ?";

		Set<CityModel> city = new HashSet<>();

		try {
			stmt = conn.prepareStatement(query);
			stmt.setString(1, distName);
			rs = stmt.executeQuery();
			while (rs.next()) {
				CityModel model = new CityModel(rs.getInt(1), rs.getString(2));
				city.add(model);
			}
		} catch (Exception ex) {
			logger.fatal("Error fetching cities: " + ex.getMessage());
		}
		return city;
	}

	public int getCityIdByName(String cityName, int distId, int stateId) {

		String query = "SELECT cm.cityId FROM citymaster cm "
				+ "INNER JOIN cityDistrictjoin cdj ON cm.cityId = cdj.cityId"
				+ " INNER JOIN districtmaster dm ON cdj.distid = dm.distId "
				+ "INNER JOIN statemaster sm ON sm.stateId = cdj.stateId "
				+ "WHERE cm.cityName = ? AND dm.distId = ? AND sm.stateId = ?";
		try {
			stmt = conn.prepareStatement(query);
			stmt.setString(1, cityName);
			stmt.setInt(2, distId);
			stmt.setInt(3, stateId);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (Exception e) {
			logger.fatal("Error is:" + e.getMessage());
		}
		return -1;
	}

	@Override
	public boolean addWard(WardModel wardModel) {

		try {
			cstmt = conn.prepareCall("{call saveWard(?,?,?)}");
			cstmt.setString(1, wardModel.getWardName());
			cstmt.setString(2, wardModel.getPinCode());
			cstmt.setInt(3, wardModel.getCityId());
			boolean b = cstmt.execute();
			return !b;
		} catch (Exception e) {
			logger.fatal("Error is:" + e.getMessage());
		}
		return false;
	}

	@Override
	public CityModel getCityName(String cityName) {
		try {
			stmt = conn.prepareStatement(Query.getCityByName);
			stmt.setString(1, cityName);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return new CityModel(rs.getInt(1), rs.getString(2));
			} else {
				throw new StateException("State Not Found:" + cityName);
			}
		} catch (Exception e) {
			logger.fatal("Error is:" + e);
			return null;
		}

	}

	@Override
	public boolean isDeleteCity(String cityName, int distId, int stateId) {
		try {
			int cityId = this.getCityIdByName(cityName, distId, stateId);
			if (cityId != -1) {
				stmt = conn.prepareStatement("delete from CityMaster where cityId=?");
				stmt.setInt(1, cityId);
				int value = stmt.executeUpdate();
				return value > 0 ? true : false;
			} else {
				return false;
			}
		} catch (Exception ex) {
			logger.fatal("Error is:" + ex.getMessage());
		}
		return false;
	}

	@Override
	public List<WardModel> getAllWards(String cityName) {

		String query = "Select w.wardId, w.wardName,cwj.pinCode from WardMaster w "
				+ "inner join CityWardJoin cwj on w.wardId=cwj.wardId "
				+ "inner join CityMaster cm on cm.cityId = cwj.cityId " + "where cm.cityName =?";

		List<WardModel> ward = new ArrayList<>();

		try {
			stmt = conn.prepareStatement(query);
			stmt.setString(1, cityName);
			rs = stmt.executeQuery();
			while (rs.next()) {
				WardModel model = new WardModel(rs.getInt(1), rs.getString(2), rs.getString(3));
				ward.add(model);
			}
		} catch (Exception ex) {
			logger.fatal("Error fetching cities: " + ex.getMessage());
		}
		return ward;
	}

	@Override
	public int getWardIdByName(String wardName, int cityId, String pinCode) {
		String query = "select wm.wardid from wardmaster wm" + " inner join citywardjoin cwj on wm.wardid=cwj.wardid"
				+ " inner join citymaster cm on cm.cityid=cwj.cityid "
				+ "where cwj.cityId=? and wm.wardname=? and cwj.pinCode=?";
		try {
			stmt = conn.prepareStatement(query);
			stmt.setString(2, wardName);
			stmt.setInt(1, cityId);
			stmt.setString(3, pinCode);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (Exception e) {
			logger.fatal("Error is:" + e.getMessage());
		}
		return -1;
	}
}
