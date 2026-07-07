<%@page import="java.util.List"%>
<%@page import="MonClass.EmployeeDAOImpl"%>
<%@page import="MonClass.EmployeeDAO"%>
<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
   <%@ page import="MonClass.EmployeeClass" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Insert title here</title>
<script src="https://cdn.tailwindcss.com"></script>
    
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0-beta3/css/all.min.css">
</head>
<body class="bg-gray-100 min-h-screen">
	

 <!-- Co-workers Section -->
        <div class="coworkers-section">
            <div class="max-w-5xl mx-auto px-4 py-8">
                <div class="bg-white rounded-lg shadow-md p-6">
                    <div class="bg-green-600 -m-6 mb-6 rounded-t-lg p-4">
                    <a href="Dashboard.jsp" class="top-0 left-0 bg-blue-500 text-white py-2 px-4">Back</a>
                        <h2 class="text-xl font-bold text-white">My Co-workers</h2>
                    </div>
                   
                    <div class="overflow-x-auto mt-4">
                    
                        <table class="w-full border-collapse">
                            <thead>
                            <% EmployeeDAO edao = new EmployeeDAOImpl();%>
                            <%List <EmployeeClass> elist = edao.findAll();  %>
                                <tr class="bg-gray-100">
                                    <th class="p-3 text-left text-sm font-semibold">ID</th>
                                    <th class="p-3 text-left text-sm font-semibold">Name</th>
                                    <th class="p-3 text-left text-sm font-semibold">Job Position</th>
                                    <th class="p-3 text-left text-sm font-semibold">Email</th>
                                    <th class="p-3 text-left text-sm font-semibold">Department No</th>
                                 </tr>
                            </thead>
                            <tbody>
                            <%if(elist!=null && !elist.isEmpty()){ %>
                            <%for(EmployeeClass e : elist){ %>
                                <tr class="border-b hover:bg-gray-50">
                                    <td class="p-3"><%= e.getId() %></td>
                                    <td class="p-3 font-medium"><%= e.getName() %></td>
                                    <td class="p-3"><%= e.getJob() %></td>
                                    <td class="p-3"><%= e.getMail() %></td>
                                    <td class="p-3"><%= e.getDno() %></td>
                                 </tr>
                                 <%}
                            }%>
                              
                            </tbody>
                        </table>
                    </div>
                </div>
            </div>
        </div>
</body>
</html>