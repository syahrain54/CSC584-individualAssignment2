<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core"%>

<!DOCTYPE html>
<html>
<head>
    <title>View All Profiles</title>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/style.css">
</head>

<body>

    <div class="container profiles-container">

        <h1>All Student Profiles</h1>
        <p class="subtitle">
            View and search registered student profiles
        </p>

        <form action="ProfileServlet" method="get"
              class="search-form">

            <input type="hidden" name="action" value="search">

            <input type="text" name="keyword"
                   placeholder="Search by Student ID or Name">

            <button type="submit">Search</button>

        </form>

        <a href="ProfileServlet?action=view" class="back-button">
            Show All Profiles
        </a>

        <a href="index.html" class="back-button">
            Add New Profile
        </a>

        <div class="table-wrapper">

            <table class="profile-table">

                <thead>
                    <tr>
                        <th>Student ID</th>
                        <th>Full Name</th>
                        <th>Programme</th>
                        <th>Email</th>
                        <th>Hobbies</th>
                        <th>Introduction</th>
                    </tr>
                </thead>

                <tbody>

                    <c:forEach var="p" items="${profiles}">

                        <tr>
                            <td><c:out value="${p.studentID}"/></td>
                            <td><c:out value="${p.name}"/></td>
                            <td><c:out value="${p.programme}"/></td>
                            <td><c:out value="${p.email}"/></td>
                            <td><c:out value="${p.hobbies}"/></td>
                            <td><c:out value="${p.introduction}"/></td>
                        </tr>

                    </c:forEach>

                    <c:if test="${empty profiles}">
                        <tr>
                            <td colspan="6">
                                No profiles found.
                            </td>
                        </tr>
                    </c:if>

                </tbody>

            </table>

        </div>

    </div>

</body>
</html>