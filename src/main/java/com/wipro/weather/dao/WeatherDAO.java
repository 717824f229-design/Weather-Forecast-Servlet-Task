package com.wipro.weather.dao;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.util.DBUtil;
public class WeatherDAO {
	Connection con=DBUtil.getDBConnection();
	PreparedStatement ps;
	ResultSet rs;
public String createForecast(WeatherBean weatherBean) {
	try {
		
		ps=con.prepareStatement("INSERT INTO WEATHER_TB VALUES(?,?,?,?,?,?,?)");
		ps.setString(1,weatherBean.getReportId());
		ps.setString(2, weatherBean.getLocation());
		ps.setDate(3, new java.sql.Date(weatherBean.getDate().getTime()));		ps.setInt(4, weatherBean.getHumidity());
		ps.setInt(5, weatherBean.getTemperature());
		ps.setString(6,weatherBean.getWind());
		ps.setString(7, weatherBean.getForecast());
		int rows=ps.executeUpdate();
		if(rows > 0) {
			return weatherBean.getReportId();
		}
	}catch(SQLException e) {
		e.printStackTrace();
	}
	return "FAIL";
}
public WeatherBean fetchForecast(String location, Date date) {

    WeatherBean wb = null;

    try {

    	ps = con.prepareStatement(
    			"SELECT * FROM WEATHER_TB WHERE UPPER(LOCATION)=UPPER(?) AND TRUNC(R_DATE)=?"
    			);

    			ps.setString(1, location.trim());
    			ps.setDate(2, new java.sql.Date(date.getTime()));

        rs = ps.executeQuery();

        if(rs.next()) {

            wb = new WeatherBean();

            wb.setReportId(rs.getString("REPORTID"));
            wb.setLocation(rs.getString("LOCATION"));
            wb.setDate(rs.getDate("R_DATE"));
            wb.setTemperature(rs.getInt("TEMPERATURE"));
            wb.setHumidity(rs.getInt("HUMIDITY"));
            wb.setWind(rs.getString("WIND"));
            wb.setForecast(rs.getString("FORECAST"));
        }

    } catch(Exception e) {
        e.printStackTrace();
    }

    return wb;
}
public String generateReportID(String location,Date date) {
		String reportId;
		int wsequence=0;
		try {
			ps=con.prepareStatement("SELECT WEATHER_SEQ.NEXTVAL FROM DUAL");
			rs=ps.executeQuery();
			if(rs.next()) {
				wsequence=rs.getInt(1);
			}
			DateFormat format=new SimpleDateFormat("yyyyMMdd");
			String temp=format.format(date);
			reportId=temp+location.toUpperCase().substring(0, 2)+Integer.toString(wsequence);
			return reportId;
		}catch(SQLException e) {
			e.printStackTrace();
		}
	return null;
}
public boolean reportExists(String location,Date date) {
	WeatherBean res=fetchForecast(location,date);
	if(res==null) {
		return false;
	}
	return true;
}
}
