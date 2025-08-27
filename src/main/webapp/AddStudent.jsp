<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>Add Student</title>
  <link rel="stylesheet" href="<%=request.getContextPath()%>/Styles.css">
</head>
<body>
  <div class="container">
    <h2>Add Student</h2>

    <% String err = (String) request.getAttribute("error"); %>
    <% if (err != null) { %>
      <div class="error"><%= err %></div>
    <% } %>

    <form action="<%=request.getContextPath()%>/addStudent" method="post" class="form">
      <label>Roll Number</label>
      <input type="text" name="rollNo" required>

      <label>Name</label>
      <input type="text" name="name" required>

      <label>Class</label>
      <input type="text" name="student_class" required>

      <button type="submit">Add Student</button>
      <a class="link" href="<%=request.getContextPath()%>/index.jsp">Back</a>
    </form>
  </div>
</body>
</html>
