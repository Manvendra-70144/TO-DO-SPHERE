<%@page language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>


<html>
    <head>
        <link rel="stylesheet" type="text/css" href="style.css">
        	<script src="https://kit.fontawesome.com/b4db02e187.js" crossorigin="anonymous"></script>
        	<link rel="preconnect" href="https://fonts.googleapis.com">
        	<link rel="preconnect" href="https://fonts.gstatic.com" crossorigin>
        	<link href="https://fonts.googleapis.com/css2?family=Poppins:ital,wght@0,100;0,200;0,300;0,400;0,500;0,600;0,700;0,800;0,900;1,100;1,200;1,300;1,400;1,500;1,600;1,700;1,800;1,900&display=swap" rel="stylesheet">
    </head>
    <body>
           <div class="container">
           	<div class="todo-app">
           	    <header class = "header_class">
           		    <h1><i class="fa-regular fa-pen-to-square"></i>To-do List:</h1>

           		<div class="row">
           		    <form action= "add_task" method = "post" style= "background-color : #e0e0e0; border-radius : 20px">
           			<input name = "name" type="text" id="input-box" placeholder="Add a new task" required>
           			<button type= "submit" style = "margin-left : 250px ; margin-bottom : 30px">Add Task</button>
           			</form>
           		</div>
           		</header>
           		<ul id="list-container">
                    <c:forEach items="${tasks}" var="task">
                        <li>
                            <table>
                                <tr>
                                    <td>${task.name}</td>
                                    <td>
                                        <form action="delete_task" method="post" style="display:inline;">
                                            <input type="hidden" name="name" value="${task.name}" />
                                            <button type="submit">Delete</button>
                                        </form>
                                    </td>
                                </tr>
                            </table>
                        </li>
                    </c:forEach>
                </ul>
           	</div>
           </div>
    </body>
</html>

