<%@ page import="java.util.*,com.example.bean.Student" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html>
<head>
  <title>All Students</title>
  <link rel="stylesheet" href="<%=request.getContextPath()%>/Styles.css">
</head>
<body>
  <div class="container">
    <h2>All Students</h2>

    <% String err = (String) request.getAttribute("error"); %>
    <% if (err != null) { %>
      <div class="error"><%= err %></div>
    <% } %>

    <%
      List<Student> list = (List<Student>) request.getAttribute("students");
      if (list == null) list = new ArrayList<>();
    %>

    <table>
      <thead>
        <tr>
          <th>Roll No</th>
          <th>Name</th>
          <th>Class</th>
        </tr>
      </thead>
      <tbody>
      <% if (list.isEmpty()) { %>
        <tr><td colspan="3" style="text-align:center;">No students found.</td></tr>
      <% } else {
           for (Student s : list) { %>
        <tr>
          <td><%= s.getRollNo() %></td>
          <td><%= s.getName() %></td>
          <td><%= s.getStudentClass() %></td>
        </tr>
      <%   }
         } %>
      </tbody>
    </table>

    <div class="actions">
      <a class="link" href="<%=request.getContextPath()%>/AddStudent.jsp">Add Another</a>
      <a class="link" href="<%=request.getContextPath()%>/index.jsp">Home</a>
    </div>
  </div>
</body>
</html>
