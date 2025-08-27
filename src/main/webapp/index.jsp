<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Student App</title>
  <link rel="stylesheet" href="<%=request.getContextPath()%>/Styles.css">
</head>
<body>
  <div class="container">
    <h2>Student Management</h2>

    <div class="card">
      <h3>View All Students</h3>
      <form action="<%=request.getContextPath()%>/students" method="get">
        <button type="submit">Show Students</button>
      </form>
    </div>

    <div class="card">
      <h3>Add a Student</h3>
      <form action="AddStudent.jsp" method="get">
        <button type="submit">Go to Add Form</button>
      </form>
    </div>
  </div>
</body>
</html>
