<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

   
    <script src="https://cdn.tailwindcss.com"></script>
    

    <title>Login Form</title>
    <link rel="stylesheet" href="Register.css">
</head>

<body class="flex justify-center items-center h-screen bg-blue-100">

   
    <form action="login" method="POST" 
    class="flex flex-col gap-5 items-center border-2 border-black rounded-2xl p-10 bg-white shadow-lg">

        <h1 class="text-2xl font-bold">Login</h1>
        
        <% String loginMessage = (String)request.getAttribute("message"); %>
        <%if(loginMessage != null){ %>
        <%= loginMessage %>
        <%} %>
        
        <% String print = (String)request.getAttribute("error1"); %>
        <% if(print != null){ %>
        <%= print %>
        <%} %>
        
          
        <% String print1 = (String)request.getAttribute("success"); %>
        <% if(print1 != null){ %>
        <%= print1 %>
        <%} %>
       
        
        <input 
            type="email" 
            name="mail"
            placeholder="MailId"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >

       
        <input 
            type="password" 
            name="pass"
            placeholder="Password"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >
        
        

      
        <button 
            type="submit"
            class="bg-gradient-to-r from-sky-300 to-blue-100 w-80 font-semibold rounded-full py-2"
          >
            Login
        </button>

        <p>Don't have an account?</p>

        <a href="register.html"><button 
            type="button"
            class="bg-gradient-to-r from-sky-300 to-blue-100 w-80 font-semibold rounded-full py-2"
        >
            Register
        </button></a>
        <a href="forgot.jsp">forgotpassword</a>

    </form>

</body>

</html>