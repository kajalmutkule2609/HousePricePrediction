package org.techhub.repository;
import java.util.*;
import org.techhub.repository.*;
import org.techhub.model.*;
import org.apache.log4j.*;

public class AmenityRepositoryImp extends DBState implements AmenityRepository {
	Set<AmenityModel> ame = new HashSet<>();
	Logger logger = Logger.getLogger(AmenityRepositoryImp.class);
	List<AmenityModel> list = new ArrayList<>();

	@Override
	public boolean addNewAmenity(AmenityModel model) {
		try {
			cstmt = conn.prepareCall(("insert into AmenityMaster values(?,?,?)"));
			cstmt.setInt(1, model.getAmenityId());
			cstmt.setString(2, model.getAmenityName());
			cstmt.setInt(3, model.getPrice());
			int result = cstmt.executeUpdate();
			return result > 0;
		} catch (Exception ex) {
			logger.fatal("Error in Adding Amenity :" + ex);
			return false;
		}
	}
	public int getPropertyIdByName(String propertyName) {
		try {
			stmt = conn.prepareStatement("Select max(PropertyId) from propertyMaster where propertyName=?");
			stmt.setString(1, propertyName);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			} else {
				return -1;
			}
		} catch (Exception e) {
			System.out.println("Error is:" + e.getMessage());
			return -1;
		}
	}

	@Override
	public boolean addNewProperty(PropertyModel model) {
		WardModel wmodel = model.getModel();
		int wardId = wmodel.getWardId();
		int propId = model.getPropertyId();
		String name = model.getPropertyName();
		String add = model.getAddress();
		int price = model.getPrice();
		int area = model.getArea();
		boolean flag = false;
		try {
			stmt = conn.prepareStatement("Insert into PropertyMaster values('0',?,?,?,?,?)");
			stmt.setString(1, name);
			stmt.setString(2, add);
			stmt.setInt(3, price);
			stmt.setInt(4, wardId);
			stmt.setInt(5, area);
			int value = stmt.executeUpdate();
			if (value > 0) {

				List<AmenityModel> amList = model.getList();
				int pid = this.getPropertyIdByName(name);
				if (pid != -1) {

					for (AmenityModel m : amList) {
						System.out.println("AmenityID:" + m.getAmenityId() + "\t" + pid + "\t" + m.getPrice());
						stmt = conn.prepareStatement("Insert into AmenitiesPropertyjoin values(?,?,?)");
						stmt.setInt(1, m.getAmenityId());
						stmt.setInt(2, pid);
						stmt.setInt(3, m.getPrice());
						value = stmt.executeUpdate();
						if (value > 0) {
							flag = true;
						}
						price += m.getPrice();
					}
				}
			} else {
				return false;
			}
			System.out.println("Total Price:" + price);
		} catch (Exception ex) {
			System.out.println("Error is:" + ex.getMessage());
		}
		return flag;
	}

	@Override
	public int getAmenityIdByname(String amenity) {
		String query = "select AmenityId from Amenitymaster where Amenityname=?";
		try {
			stmt = conn.prepareStatement(query);
			stmt.setString(1, amenity);
			rs = stmt.executeQuery();
			if (rs.next()) {
				return rs.getInt(1);
			}
		} catch (Exception e) {
			System.out.println("Error is:" + e.getMessage());
		}
		return -1;
	}

	@Override
	public List<AmenityModel> getAllAmenities() {
		try {
			list = new ArrayList<>();
			stmt = conn.prepareStatement("Select * from AmenityMaster order by AmenityId");
			rs = stmt.executeQuery();
			while (rs.next()) {
				AmenityModel model = new AmenityModel();
				model.setAmenityId(rs.getInt(1));
				model.setAmenityName(rs.getString(2));
				list.add(model);
			}
			return list.size() > 0 ? list : null;
		} catch (Exception e) {
			System.out.println("Error is:" + e.getMessage());
		}
		return null;
	}
}
