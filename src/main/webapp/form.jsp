<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ page import="java.util.*"%>
<%@ page import="main.model.*"%>

<%
Vector modeles=(Vector)request.getAttribute("listeModeles");
String action=(String)request.getAttribute("action");
Ordinateur ordinateur=null;

if(action!=null && action.equals("modifier")){
    ordinateur=(Ordinateur)request.getAttribute("ordinateur");
}
%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Formulaire Ordinateur</title>

<style>
*{
    margin:0;
    padding:0;
    box-sizing:border-box;
    font-family:"Segoe UI",Arial,sans-serif;
}

body{
    min-height:100vh;
    background:linear-gradient(135deg,#667eea,#764ba2);
    display:flex;
    justify-content:center;
    align-items:center;
}

body>h1{
    position:absolute;
    top:25px;
    color:white;
    font-size:28px;
    letter-spacing:2px;
}

.container{
    width:430px;
    background:white;
    padding:30px;
    border-radius:18px;
    box-shadow:0 15px 35px rgba(0,0,0,.25);
}

h2{
    text-align:center;
    color:#333;
    margin-bottom:25px;
}

p{
    margin-bottom:18px;
}

label{
    display:block;
    margin-bottom:7px;
    font-weight:600;
    color:#444;
}

input[type="text"],select{
    width:100%;
    height:42px;
    padding:0 12px;
    border:1px solid #ddd;
    border-radius:10px;
    background:#fafafa;
    font-size:15px;
}

input[type="text"]:focus,select:focus{
    outline:none;
    border-color:#667eea;
    box-shadow:0 0 5px #667eea55;
}

input[type="submit"]{
    width:100%;
    height:45px;
    border:0;
    border-radius:10px;
    background:linear-gradient(135deg,#667eea,#764ba2);
    color:white;
    font-size:16px;
    font-weight:bold;
    cursor:pointer;
}

input[type="submit"]:hover{
    opacity:.9;
    transform:translateY(-2px);
}

@media(max-width:500px){
    .container{
        width:90%;
    }
}
</style>
</head>

<body>

<h1>ETU4391</h1>

<div class="container">

<%if(ordinateur!=null){%>
<h2>Modifier l'ordinateur</h2>
<%}else{%>
<h2>Ajouter un ordinateur</h2>
<%}%>

<form action="<%=request.getContextPath()%>/ordi" method="post">

<%if(ordinateur!=null){%>
<input type="hidden" name="id_ordinateur" value="<%=ordinateur.getId()%>">
<%}%>

<p>
<label>Modèle :</label>
<select name="modele" required>
<option value="">Choisir un modèle</option>

<%
if(modeles!=null){
for(int i=0;i<modeles.size();i++){
Modele m=(Modele)modeles.get(i);
%>

<option value="<%=m.getId()%>"
<%if(ordinateur!=null && ordinateur.getModele().getId()==m.getId()){%>
selected
<%}%>>
<%=m.getLibelle()%>
</option>

<%
}}
%>

</select>
</p>

<p>
<label>Processeur :</label>
<input type="text" name="processeur"
<%if(ordinateur!=null){%>
value="<%=ordinateur.getProcesseur()%>"
<%}%>
required>
</p>

<p>
<label>RAM :</label>
<input type="text" name="ram"
<%if(ordinateur!=null){%>
value="<%=ordinateur.getRam()%>Go"
<%}%>
required>
</p>

<p>
<label>Stockage :</label>
<input type="text" name="stockage"
<%if(ordinateur!=null){%>
value="<%=ordinateur.getStockage()%>Go"
<%}%>
required>
</p>

<input type="submit" value="Enregistrer">
<a href="liste.jsp" class="retour">voir liste</a>

</form>

</div>

</body>
</html>