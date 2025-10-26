<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/fmt" prefix="fmt" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>user home page</title>
<link rel="stylesheet" href="<c:url value="/resources/styles/style.css"/>"/>
</head>
<body>
<div class="header">


<div class="first">
<img src="<c:url value="/resources/images/dialy.png"/>" width="30" height="30">
</div>
<div class="second">My Dairy App</div>
</div>
<br/>

<hr/>
<div class="userhome">
Welcome<span style="color:red"> ${user.username}</span>

<a href="./signout" style="float:right;padding-right:20px">Sign Out</a>

<br/><br/><br/><br/>

<span class="heading">list of Past Entries</span>

<a href="./addentry"><button type="button" class="addbtn">Add Entry</button></a>
<br/><br/>

<table border="1">
<tr>
<th>Date</th>
<th colspan="3">Actions</th>
</tr>


<c:if test="${entrieslist.size()==0}">
<tr><td style="font-size:15px;color:green;text-align:center" colspan="4">user not added entries</td></tr>
</c:if>
<c:forEach items="${entrieslist}" var="e">
<tr>
<td> 

<fmt:formatDate value="${e.date}" pattern="dd/MM/yyyy"/>

 </td>
<td><a href="./viewentry?id=${e.id}">View</a></td>
<td><a href="./updateentry?id=${e.id}">Update</a></td>
<td><a href="./deleteentry?id=${e.id}">Delete</a></td>

</tr>


</c:forEach>

</table>

</div>
</body>
</html>