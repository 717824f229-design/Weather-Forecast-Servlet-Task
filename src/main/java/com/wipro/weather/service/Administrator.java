package com.wipro.weather.service;


import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.dao.WeatherDAO;
import com.wipro.weather.util.InvalidInputException;
import com.wipro.weather.bean.WeatherBean;

public class Administrator {

    WeatherDAO weatherDAO = new WeatherDAO();


    public String addForecast(WeatherBean weatherBean) throws InvalidInputException {

        try {

            SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

            // Remove time part from entered date and today's date
            Date enteredDate = sdf.parse(sdf.format(weatherBean.getDate()));
            Date todayDate = sdf.parse(sdf.format(new Date()));


            if(weatherBean != null
                    && weatherBean.getLocation() != null
                    && !weatherBean.getLocation().isEmpty()
                    && weatherBean.getDate() != null
                    && weatherBean.getLocation().length() >= 2
                    && !enteredDate.before(todayDate)
                    && !weatherDAO.reportExists(
                            weatherBean.getLocation(),
                            weatherBean.getDate())) {


                String result = weatherDAO.generateReportID(
                        weatherBean.getLocation(),
                        weatherBean.getDate());


                if(result != null) {

                    weatherBean.setReportId(result);

                    String status = weatherDAO.createForecast(weatherBean);

                    return status;
                }

            }
            else {

                if(weatherBean == null) {
                    throw new InvalidInputException("INVALID INPUT");
                }


                if(weatherBean.getLocation() == null 
                        || weatherBean.getLocation().length() < 2) {

                    throw new InvalidInputException("INVALID LOCATION");
                }


                Date checkDate = sdf.parse(sdf.format(weatherBean.getDate()));

                if(checkDate.before(todayDate)) {

                    throw new InvalidInputException("INVALID DATE");
                }


                if(weatherDAO.reportExists(
                        weatherBean.getLocation(),
                        weatherBean.getDate())) {

                    throw new InvalidInputException("ALREADY EXISTS");
                }


                throw new InvalidInputException("INVALID INPUT");
            }


        } catch(ParseException e) {

            throw new InvalidInputException("INVALID DATE");
        }


        return "FAIL";
    }



    public WeatherBean viewForecast(String location, Date date) {

        WeatherBean res = weatherDAO.fetchForecast(location, date);

        if(res != null) {
            return res;
        }

        return null;
    }

}
