<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
    <%@ page import="Webservletjspandjdbc.com.Students" %>
    <%@ page import="java.util.ArrayList" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
</head>
<body>
<h2>Students Records</h2>

<%
ArrayList<Students> list = (ArrayList<Students>)request.getAttribute("s");
%>
<table border="2">
<tr>
<th>ID</th>
<th>NAME</th>
<th>COURSE</th>
<th>GENDER</th>
<th>Action</th>
</tr>
<%
for(Students stu : list){
%>
<tr>
<td><%=stu.getId() %></td>
<td><%=stu.getName() %></td>
<td><%=stu.getCourse() %></td>
<td><%=stu.getGender() %></td>

<td>
<!-- Delete button -->
<form action="delete" method="post">
<input type="hidden" name="id" value="<%= stu.getId()%>">
<button type="submit" onclick="return confirm('Are you sure you want to delete row ?')">Delete</button>
</form>
</td>

<!-- Edit button -->
<td>
<form action="edit" method="post">
<input type="hidden" name="id" value="<%= stu.getId() %>">
<button type="Submit">Edit</button>
</form>
</td>
</tr>
<%} %>

</table>

</body>
</html>