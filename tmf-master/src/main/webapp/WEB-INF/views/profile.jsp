<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<html>
<head><title>Profile</title></head>
<body>
<h2>Welcome, ${username != null ? username : user.username}!</h2>
<p>Email: ${user.email}</p>
<p>Password: ${user.password}</p>
</body>
</html>
