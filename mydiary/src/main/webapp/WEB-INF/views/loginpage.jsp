<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>my diary app home</title>
<link rel="stylesheet" href="<c:url value="/resources/styles/style.css"/>"/>
</head>
<body>
<div class="header">

<div></div>
<div class="first">
<img src="<c:url value="/resources/images/dialy.png"/>" width="30" height="30">
</div>
<div class="second">My Dairy App</div>
</div>
<br/>

<hr/>
<div class="bodypart">
<div class="bodypart1">
<img src="<c:url value="/resources/images/dialy.png"/>">
</div>
<div class="bodypart2">
<h1>LOGIN HERE</h1><br/><br/>
<form action="authenticate" method="POST">
username<input type="text" name="username" class="formcontrol"/><br/><br/>
Password<input type="password" name="password" class="formcontrol"/><br/><br/>
<button type="submit">LOGIN</button>
</form>
<br/><br/>
New User <a href="./register">Register</a> Here
</div>

</div>



</body>
</html>