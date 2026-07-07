<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">

<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">

   
    <script src="https://cdn.tailwindcss.com"></script>

    <title>Register Page</title>
    <link rel="stylesheet" href="Register.css">
</head>

<body class="flex justify-center items-center min-h-screen bg-blue-100 py-10">

  
    <form action="Register"  method="POST"
        class="flex flex-col gap-5 items-center border-2 border-black rounded-2xl p-10 bg-white shadow-lg">

        <h1 class="text-3xl font-bold">Register</h1>

     <%String message=(String)request.getAttribute("Success"); %>
     <%if( message != null){ %>
     <%= message  %>
     <% } %>
        <input 
            type="text"
            name="name"
            placeholder="Employee Name"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >

   
        <select name="job"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none bg-white"
        >
            <option value="">Select Job Role</option>
            <option>Developer</option>
            <option>Manager</option>
            <option>HR</option>
            <option>Tester</option>
            <option>Salesman</option>
        </select>

  
        <input 
            type="number"
            placeholder="Salary"
            name="sal"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >

      
        <select name="dno" 
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none bg-white"
        >
            <option value="Dno">Select Department</option>
            <option value="10">Developer</option>
            <option value="20">Salesman</option>
             <option value="30">Manager</option>
              <option value="40">HR</option>
               
        
        </select>

    
        <input 
            type="email"
            placeholder="Mail ID"
            name="mail"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >


        <input 
            type="password"
            placeholder="Set Password"
            
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >

  
        <input 
            type="password"
            placeholder="Confirm Password"
            required
            class="w-80 border-2 border-black rounded-full px-4 py-2 outline-none"
        >

  
        <button 
            type="submit"
            class="bg-gradient-to-r from-sky-300 to-blue-100 w-80 font-semibold rounded-full py-2"
        >
            Register
        </button>

    </form>

</body>

</html>