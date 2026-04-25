<%-- 
    Document   : Add
    Created on : 10 Mar 2026, 6:18:55 pm
    Author     : HELLO
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body bgcolor = "cyan">
        <h1>Hello World!</h1>
        <%
            int i = Integer.parseInt(request.getParameter("num1"));
            int j = Integer.parseInt(request.getParameter("num2"));

            int result = i + j;
            
            out.println(result);
            
            %>
        
            <h1>res</h1>
    </body>
</html>
