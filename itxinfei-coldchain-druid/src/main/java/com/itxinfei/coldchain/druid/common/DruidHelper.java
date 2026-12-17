package com.itxinfei.coldchain.druid.common;

import java.sql.*;
import java.util.Properties;

public class DruidHelper 
{
	private static final org.slf4j.Logger log = org.slf4j.LoggerFactory.getLogger(DruidHelper.class);
	private String url = "jdbc:avatica:remote:url=http://localhost:8888/druid/v2/sql/avatica/";
	private Properties conf = new Properties();
	private Connection connection;


	/**
	 * 获得Druid连接
	 * @return
	 */
	public Connection getConnection() {
		try {
			if (null == connection) {
				connection = DriverManager.getConnection(url, conf);				
			}
		} catch (SQLException e) {
			log.error("获得Druid连接失败", e);
		}
		return connection;
	}

	/**
	 * 关闭Druid连接
	 * @param connection
	 * @param st
	 * @param rs
	 */
	public void close(Connection connection, Statement st, ResultSet rs) {
		try {
			if (rs!=null) {
				rs.close();
			}
			if (st!=null) {
				st.close();
			}
			if (connection!=null) {
				connection.close();
			}
		} catch (SQLException e) {
			log.error("关闭Druid连接失败", e);
		}
	}
	
}
