<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>My Diary App Home</title>
<link rel="stylesheet" href="<c:url value='/resources/styles/style.css'/>"/>
</head>
<body>
<div class="header">
    <div></div>
    <div class="first">
        <img src="<c:url value='/resources/images/dialy.png'/>" width="30" height="30">
    </div>
    <div class="second">My Diary App</div>
</div>
<br/><br/><br/>

<h1>Welcome <span style="color:red">${user.username}</span></h1>
<hr/>

<div class="bodypart">
    <div class="bodypart1">
        <img src="<c:url value='/resources/images/dialy.png'/>">
    </div>
    <div class="bodypart2">
        <h1>VIEW ENTRY</h1><br/><br/>
        
            <label>DATE:</label>${entry.date} <br/><br/>
           <label>DESCRIPTION</label><br/>
            <textarea rows="10" cols="30" name="description">${entry.description}</textarea>
            <input type="hidden" name="userid" value="${user.id}">
            <br/><br/>
            <a href="userhome"><button type="button">Back to home</button></a>
       
        <br/><br/>

        <hr/>
        <h2>Your Entries</h2>
        <c:if test="${not empty entrieslist}">
            <table border="1">
                <tr>
                    <th>Date</th>
                    <th>Description</th>
                </tr>
                <c:forEach var="entry" items="${entrieslist}">
                    <tr>
                        <td>${entry.date}</td>
                        <td>${entry.description}</td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
        <c:if test="${empty entrieslist}">
            <p>No entries yet.</p>
        </c:if>

    </div>
</div>

</body>
</html>
