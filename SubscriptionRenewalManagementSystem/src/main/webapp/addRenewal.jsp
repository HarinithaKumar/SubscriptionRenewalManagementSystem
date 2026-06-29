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
		<input type="hidden" name="operation" value="newRecord">
		<h3>Add Renewal Details</h3>
		<table>
			<tr>
				<td>Subscription ID</td>
				<td><input type="text" name="subscriptionid"></td>
			</tr>
			<tr>
				<td>Subscriber Name</td>
				<td><input type="text" name="subscribername"></td>
			</tr>
			<tr>
				<td>Renewal Date</td>
				<td><input type="text" name="renewaldate"></td>
			</tr>
			<tr>
				<td>Amount</td>
				<td><input type="text" name="amount"></td>
			</tr>
			<tr>
				<td>Status</td>
				<td><input type="text" name="status"></td>
			</tr>
			<tr>
				<td>Remarks</td>
				<td><input type="text" name="remarks"></td>
			</tr>
		</table>
		<button type="submit">Add Renewal Details</button>
	</form>
</body>
</html>