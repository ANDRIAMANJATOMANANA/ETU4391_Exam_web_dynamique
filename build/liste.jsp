<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.Vector"%>
<%@ page import="main.model.*"%>

<%
    Vector ordinateurs = (Vector) request.getAttribute("ordinateurs");

    if(ordinateurs == null){
        ordinateurs = new Vector();
    }
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Liste des ordinateurs</title>

<style>

body{
    font-family:Arial, sans-serif;
    background:#f4f6f9;
    margin:40px;
}

h1{
    color:#2c3e50;
}

.container{
    background:white;
    padding:25px;
    border-radius:15px;
    box-shadow:0 5px 20px rgba(0,0,0,0.1);
}


table{
    width:100%;
    border-collapse:collapse;
    margin-top:20px;
}


th{
    background:#2c3e50;
    color:white;
    padding:12px;
}


td{
    padding:10px;
    border:1px solid #ddd;
    text-align:center;
}


tr:nth-child(even){
    background:#f5f5f5;
}


tr:hover{
    background:#eef2ff;
}


a{
    text-decoration:none;
    color:#2563eb;
}


.btn{
    display:inline-block;
    margin-top:20px;
    background:#2563eb;
    color:white;
    padding:10px 15px;
    border-radius:8px;
}


.btn:hover{
    background:#1d4ed8;
}

</style>

</head>


<body>


<div class="container">


<h1>ETU4391</h1>

<h2>Liste des ordinateurs</h2>


<p>
Nombre d'ordinateurs :
<b><%= ordinateurs.size() %></b>
</p>



<table>


<tr>
<th>ID</th>
<th>Marque</th>
<th>Modèle</th>
<th>Processeur</th>
<th>RAM</th>
<th>Stockage</th>
<th>Actions</th>
</tr>



<%

if(ordinateurs.size() > 0){

    for(int i=0; i<ordinateurs.size(); i++){

        Ordinateur o = (Ordinateur) ordinateurs.get(i);

%>


<tr>

<td>
<%=o.getId()%>
</td>


<td>
<%=o.getModele().getMarque().getLibelle()%>
</td>


<td>
<%=o.getModele().getLibelle()%>
</td>


<td>
<%=o.getProcesseur()%>
</td>


<td>
<%=o.getRam()%> Go
</td>


<td>
<%=o.getStockage()%> Go
</td>


<td>

<a href="<%=request.getContextPath()%>/form-ordi?id_ordinateur=<%=o.getId()%>">
Modifier
</a>

|

<a href="<%=request.getContextPath()%>/ordi?id=<%=o.getId()%>"
onclick="return confirm('Êtes-vous sûr de vouloir supprimer cet ordinateur ?');">
Supprimer
</a>


</td>


</tr>


<%

    }

}else{

%>


<tr>
<td colspan="7">
Aucun ordinateur trouvé
</td>
</tr>


<%

}

%>


</table>



<a class="btn" href="<%=request.getContextPath()%>/form-ordi">
+ Ajouter un ordinateur
</a>


</div>


</body>

</html>