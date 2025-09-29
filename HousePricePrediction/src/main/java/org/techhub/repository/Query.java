package org.techhub.repository;

public class Query {
	public static String getStateByName = "Select * from StateMaster where Statename=?";
	public static String getDistrictByName = "Select * from DistrictMaster where distName=?";
	public static String getCityByName = "Select * from CityMaster where CityName=?";
	public static String getWardByName = "select * from wardmaster where wardname=?";
	public static String getPropertyByName = "Select * from propertyMaster where propertyName=?";
}
