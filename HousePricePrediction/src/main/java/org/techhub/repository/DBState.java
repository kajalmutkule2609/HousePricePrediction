package org.techhub.repository;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

public class DBState {
	DBConfig configdb = DBConfig.getInstance();
	protected Connection conn = DBConfig.getConn();
	protected ResultSet rs = DBConfig.getResult();
	protected PreparedStatement stmt = DBConfig.getStatement();
	protected CallableStatement cstmt = configdb.getCallStatement();

//	DBState() {
//		System.out.println(configdb.getConn());
//	}
}
