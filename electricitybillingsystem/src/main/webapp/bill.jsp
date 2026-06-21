<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Electricity Billing System</title>

<style>
*{
margin:0;
padding:0;
box-sizing:border-box;
font-family:Arial, sans-serif;
}

body{
background:linear-gradient(135deg,#1e3c72,#2a5298);
height:100vh;
display:flex;
justify-content:center;
align-items:center;
}

.container{
background:white;
padding:30px;
border-radius:15px;
width:450px;
box-shadow:0 0 20px rgba(0,0,0,0.3);
}

h1{
text-align:center;
color:#1e3c72;
margin-bottom:20px;
}

input{
width:100%;
padding:12px;
margin:10px 0;
border:1px solid #ccc;
border-radius:8px;
}

button{
width:100%;
padding:12px;
background:#1e3c72;
color:white;
border:none;
border-radius:8px;
font-size:16px;
cursor:pointer;
}

button:hover{
background:#2a5298;
}

label{
font-weight:bold;
color:#333;
}
</style>

</head>
<body>

<div class="container">
<h1>⚡ Electricity Billing System</h1>

<form action="BillServlet" method="post">

<label>Customer ID</label>
<input type="text" name="customerid" required>

<label>Customer Name</label>
<input type="text" name="customername" required>

<label>Units Consumed</label>
<input type="number" name="units" required>

<button type="submit">Generate Bill</button>

</form>
</div>

</body>
</html>