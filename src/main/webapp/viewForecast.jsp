<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<form action="weather" method="post">
<input type="hidden" name="operation" value="viewForecast"/>
<h1>View Forecast</h1>
<p>Location <input type="text" name="location"/></p>
<p>Date <input type="date" name="date"/></p>
<p><button type="submit">View</button></p>
</form>
</body>
</html>
