<%@ page language="java" contentType="text/html" %>

<!DOCTYPE html>
<html>
<head>
<title>Data Access Log Analyzer</title>
</head>

<body>

<h2>Data Access Log Analyzer</h2>

<form action="AddLogServlet" method="post">

    Access ID:
    <input type="text" name="accessId">

    <br><br>

    Message:
    <input type="text" name="message">

    <br><br>

    <input type="submit" value="Add Log">

</form>

</body>
</html>