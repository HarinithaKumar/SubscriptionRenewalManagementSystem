<%@ page language="java" contentType="text/html; charset=ISO-8859-1"
    pageEncoding="ISO-8859-1"%>
 <%@ page import="com.wipro.renewal.bean.RenewalBean" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="ISO-8859-1">
<title>Insert title here</title>
</head>
<body>
<%
RenewalBean _renewalBean =
(RenewalBean)request.getAttribute("renewalbean");

String message =
(String)request.getAttribute("message");
if(message!=null){
%>
<%= message %>
<%} else { %>

<table border="1">
<tr>
<th>Renewal ID</th>
<th>Subscription ID</th>
<th>Subscriber Name</th>
<th>Renewal Date</th>
<th>Renewal Amount</th>
<th>Status</th>
<th>Remarks</th>
</tr>
<tr>
<td><%=_renewalBean.getRenewalId()%></td>
<td><%=_renewalBean.getSubscriptionId()%></td>
<td><%=_renewalBean.getSubscriberName()%></td>
<td><%=_renewalBean.getRenewalDate()%></td>
<td><%=_renewalBean.getAmount()%></td>
<td><%=_renewalBean.getStatus()%></td>
<td><%=_renewalBean.getRemarks()%></td></tr>
</table>
<%} %>
</body>
</html>