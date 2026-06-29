<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<form action="MainServlet" method="post">
<input type="hidden" name="operation" value="viewRecord">
<table>
			<tr>
				<td>Subscription ID</td>
				<td><input type="text" name="subscriptionid" /></td>
			</tr>
			<tr>
				<td>Renewal Date</td>
				<td><input type="text" name="renewaldate" /></td>
			</tr>
		</table>
		<button type="submit">View Renewal</button>
</form>
</body>
</html>