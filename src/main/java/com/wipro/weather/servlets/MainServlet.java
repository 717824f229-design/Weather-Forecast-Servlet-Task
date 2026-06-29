package com.wipro.weather.servlets;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.PrintWriter;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

import com.wipro.weather.bean.WeatherBean;
import com.wipro.weather.service.Administrator;
import com.wipro.weather.util.InvalidInputException;

@WebServlet("/weather")
public class MainServlet extends HttpServlet {
	Administrator ad=new Administrator();
public String addForecast(HttpServletRequest request) throws InvalidInputException {
 WeatherBean wb=new WeatherBean();
 wb.setReportId(request.getParameter("reportId"));
 wb.setLocation(request.getParameter("location"));
 String dateStr = request.getParameter("date");
 if (dateStr != null && !dateStr.trim().isEmpty()) {
     try {
         SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");
         Date parsedDate = formatter.parse(dateStr.trim());
         wb.setDate(parsedDate);
     } catch (ParseException e) {
         e.printStackTrace();
         return "FAIL";
     }
 }

 wb.setHumidity(Integer.parseInt(request.getParameter("humidity")));
 wb.setTemperature(Integer.parseInt(request.getParameter("temperature")));
 wb.setWind(request.getParameter("wind"));
 wb.setForecast(request.getParameter("forecast"));
String res=ad.addForecast(wb);
if(res!=null) {
	return res;
}
 return null;
 
}
public WeatherBean viewForecast(HttpServletRequest request) {

    String dateString = request.getParameter("date");

    if(dateString == null || dateString.trim().isEmpty()) {
        return null;
    }

    SimpleDateFormat formatter = new SimpleDateFormat("yyyy-MM-dd");

    try {

        Date dateParam = formatter.parse(dateString.trim());

        WeatherBean answer = ad.viewForecast(
                request.getParameter("location"),
                dateParam);

        return answer;

    } catch(ParseException e) {
        e.printStackTrace();
    }

    return null;
}
	protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
		String operation=request.getParameter("operation");
		PrintWriter out=response.getWriter();
		if(operation == null) {
			out.print("Missing operation parameter");
			return;
		}
		if(operation.equals("newForecast")) {
			String result;
			try {
				result = addForecast(request);
				if(result.equals("FAIL")) {
					RequestDispatcher dispatcher=request.getRequestDispatcher("error.html");
					dispatcher.forward(request, response);
				}
				else {
					RequestDispatcher dispatcher=request.getRequestDispatcher("success.html");
					dispatcher.forward(request, response);
				}
				}
		
 catch (InvalidInputException e) {
	 RequestDispatcher dispatcher=request.getRequestDispatcher("error.html");
		dispatcher.forward(request, response);
		e.printStackTrace();
			}
			
		}	
		else if(operation.equals("viewForecast")) {
			WeatherBean obj=viewForecast(request);
			if(obj==null) {
				request.setAttribute("errorMessage", "No matching records exists!Please try again!");
				RequestDispatcher dispatcher=request.getRequestDispatcher("displayForecast.jsp");
				dispatcher.forward(request, response);
			}
			else {
				request.setAttribute("weatherData", obj);
				RequestDispatcher dispatcher=request.getRequestDispatcher("displayForecast.jsp");
				dispatcher.forward(request, response);
			}
		}
	}
}

