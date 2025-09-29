package org.techhub.repository;

import java.util.ArrayList;
import java.util.List;

import org.techhub.model.PropertyModel;

public class PredictionRepositoryImp extends DBState implements PredictionRepository {
	List<Integer> list;

	@Override
	public int getMeanOfX(int wardId) {
		try {
			stmt = conn.prepareStatement("select avg(sqfeet) from propertymaster where wardid=?");
			stmt.setInt(1, wardId);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return -1;
			}
		} catch (Exception e) {
			System.out.println("Error is:" + e.getMessage());
		}
		return -1;
	}

	@Override
	public int getMeanOfY(int wardId) {
		try {
			stmt = conn.prepareStatement("select avg(price) from propertymaster where wardid=?");
			stmt.setInt(1, wardId);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return -1;
			}
		} catch (Exception e) {
			System.out.println("Error is:" + e.getMessage());
		}
		return 0;
	}

	@Override
	public List<Integer> getDeviationOfX(int wardId) {
		try {
			list=new ArrayList<Integer>();
			stmt = conn.prepareStatement("select sqfeet from Propertymaster where wardId=?");
			stmt.setInt(1, wardId);
			rs = stmt.executeQuery();
			while (rs.next()) {
				list.add(rs.getInt(1));
			}
			return list;
		} catch (Exception ex) {
			System.out.println("Error is:" + ex.getMessage());
			return null;
		}

	}

	@Override
	public List<Integer> getDeviationOfY(int wardId) {
		try {
			list=new ArrayList<Integer>();
			stmt = conn.prepareStatement("select price from Propertymaster where wardId=?");
			stmt.setInt(1, wardId);
			rs = stmt.executeQuery();
			while (rs.next()) {
				list.add(rs.getInt(1));
			}
			return list;
		} catch (Exception ex) {
			System.out.println("Error is:" + ex.getMessage());
		}
		return null;
	}

}
