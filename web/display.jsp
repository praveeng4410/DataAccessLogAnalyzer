<%@ page import="java.sql.*" %>

<!DOCTYPE html>
<html>
<head>
<title>Unauthorized Logs</title>
</head>

<body>

<h2>Unauthorized Access Logs</h2>

<table border="1">

<tr>
    <th>Access ID</th>
    <th>Access Type</th>
    <th>Message</th>
</tr>

<%
try {

    Class.forName("com.mysql.cj.jdbc.Driver");

    Connection con =
    DriverManager.getConnection(
    "jdbc:mysql://localhost:3306/logdb",
    "root",
    "Praveen@2005");

    Statement st = con.createStatement();

    ResultSet rs =
    st.executeQuery(
    "select * from access_logs order by accessId");

    while(rs.next()) {
%>

<tr>
    <td><%= rs.getInt(1) %></td>
    <td><%= rs.getString(2) %></td>
    <td><%= rs.getString(3) %></td>
</tr>

<%
    }
}
catch(Exception e) {
    out.println(e);
}
%>

</table>

</body>
</html>