<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <title>Profile Successfully Saved</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <div class="container result">

        <h1>Student Profile Management System</h1>
        <p class="subtitle">Profile Successfully Saved!</p>

        <div class="profile-card">

            <div class="profile-item">
                <h3>Full Name</h3>
                <p><c:out value="${profile.name}"/></p>
            </div>

            <div class="profile-item">
                <h3>Student ID</h3>
                <p><c:out value="${profile.studentID}"/></p>
            </div>

            <div class="profile-item">
                <h3>Programme</h3>
                <p><c:out value="${profile.programme}"/></p>
            </div>

            <div class="profile-item">
                <h3>Email Address</h3>
                <p><c:out value="${profile.email}"/></p>
            </div>

            <div class="profile-item">
                <h3>Hobbies</h3>
                <p><c:out value="${profile.hobbies}"/></p>
            </div>

            <div class="profile-item">
                <h3>Short Self-Introduction</h3>
                <p><c:out value="${profile.introduction}"/></p>
            </div>

        </div>

        <a href="index.html" class="back-button">
            Add New Profile
        </a>

        <a href="ProfileServlet?action=view" class="back-button">
            View All Profiles
        </a>

    </div>

</body>
</html>