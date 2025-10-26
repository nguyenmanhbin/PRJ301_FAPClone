<%-- 
    Document   : login
    Created on : 15 thg 4, 2024, 09:45:34
    Author     : Admin
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Register</title>
    </head>
    <body>
            <header>
                <h1>Register</h1>
            </header>
            
        <h4 style="color: red">${requestScope.error}</h4>

            <main>
                <form action="register" method="POST">
                    <div>

                        <input type="text" name="username" placeholder="Username"><br/>
                        <input type="password" name="password" placeholder="Password"/>         

                        <button type="submit" value="Register">Register</button>

                    </div>
                </form>
            </main>
        </body>
</html>
