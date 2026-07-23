<%@ page import="java.sql.*" %>
<%@ page import="java.text.*" %>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Panne</title>

<style>
body{
    font-family:Arial;
    background:#f4f6f9;
    padding:20px;
}

.container{
    width:90%;
    margin:auto;
    background:white;
    padding:20px;
    border-radius:10px;
    box-shadow:0 3px 15px #ccc;
}

.code{
    text-align:center;
    font-size:28px;
    font-weight:bold;
    color:#2563eb;
    margin:20px 0;
}

h1{
    text-align:center;
    color:#333;
}

.retour{
    text-decoration:none;
    background:#64748b;
    color:white;
    padding:8px 12px;
    border-radius:6px;
}

.date-box{
    background:#eef2ff;
    padding:10px;
    margin:20px 0;
    border-radius:8px;
}

table{
    width:100%;
    border-collapse:collapse;
}

th{
    background:#2563eb;
    color:white;
    padding:10px;
}

td{
    padding:8px;
    text-align:center;
    border-bottom:1px solid #ddd;
}

tr:hover{
    background:#f1f5f9;
}

.badge{
    background:#dc2626;
    color:white;
    padding:5px 10px;
    border-radius:15px;
}
</style>

</head>

<body>

<div class="container">

<a href="login.jsp" class="retour">Retour au login</a>


<h1>ETU4391</h1>
<h1>23/07/2026</h1>

<div class="date-box">

<%
String date = request.getParameter("date");
String dateSQL = null;

if(date != null){

    SimpleDateFormat inFormat = new SimpleDateFormat("dd/MM/yyyy");
    SimpleDateFormat sqlFormat = new SimpleDateFormat("yyyy-MM-dd");

    dateSQL = sqlFormat.format(inFormat.parse(date));
%>

Date recherchée : <b><%=date%></b>

<%
}else{
%>

Aucune date sélectionnée

<%
}
%>

</div>

<table>

<tr>
<th>ID</th>
<th>Ordinateur</th>
<th>Type panne</th>
<th>Nombre</th>
<th>Date</th>
<th>Observation</th>
</tr>

<%

if(dateSQL != null){

try{

    Class.forName("org.postgresql.Driver");

    Connection con = DriverManager.getConnection(
        "jdbc:postgresql://localhost:5432/ordinateur",
        "postgres",
        "root"
    );

    PreparedStatement ps = con.prepareStatement(
        "SELECT * FROM panne WHERE date_panne = ? ORDER BY id_panne"
    );

    ps.setDate(1, java.sql.Date.valueOf(dateSQL));

    ResultSet rs = ps.executeQuery();

    while(rs.next()){

%>

<tr>

<td><%=rs.getInt("id_panne")%></td>

<td><%=rs.getInt("id_ordinateur")%></td>

<td>
<span class="badge">
<%=rs.getString("type_panne")%>
</span>
</td>

<td><%=rs.getInt("nombre")%></td>

<td>
<%
SimpleDateFormat displayFormat = new SimpleDateFormat("dd/MM/yyyy");
out.print(displayFormat.format(rs.getDate("date_panne")));
%>
</td>

<td><%=rs.getString("observation")%></td>

</tr>

<%
    }

    rs.close();
    ps.close();
    con.close();

}catch(Exception e){
%>

<tr>
<td colspan="6">
Erreur : <%=e.getMessage()%>
</td>
</tr>

<%
}
}
%>

</table>

</div>

</body>
</html>