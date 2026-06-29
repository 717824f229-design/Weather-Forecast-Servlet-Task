<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>

<%@ page import="com.wipro.weather.bean.WeatherBean" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title></title>
</head>
<body>


<%
WeatherBean weather = (WeatherBean) request.getAttribute("weatherData");
String errorMsg = (String) request.getAttribute("errorMsg");

if (weather != null) {
%>

<table border="1">
    <tr>
        <th>Location</th>
        <th>Date</th>
    </tr>
    <tr>
        <td><%= weather.getLocation() %></td>
        <td><%= weather.getDate() %></td>
    </tr>
</table>

<%
} else {
%>

<h1>
    No matching records exists! Please try again!
</h1>

<%
}
%>

</body>
</html>