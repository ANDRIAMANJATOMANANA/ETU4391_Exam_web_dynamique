<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<!DOCTYPE html>
<html lang="fr">
<head>
<meta charset="UTF-8">
<title>Connexion</title>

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

.login-box{
    width:430px;
    background:white;
    padding:35px;
    border-radius:18px;
    box-shadow:0 15px 35px rgba(0,0,0,.25);
    animation:show .5s ease;
}

@keyframes show{
    from{
        opacity:0;
        transform:translateY(30px);
    }
    to{
        opacity:1;
        transform:translateY(0);
    }
}

.code{
    text-align:center;
    font-size:28px;
    font-weight:bold;
    color:#667eea;
    margin-bottom:15px;
    letter-spacing:2px;
}

.login-box h1{
    text-align:center;
    color:#333;
    font-size:26px;
    margin-bottom:8px;
    font-weight:700;
}

.login-box p{
    text-align:center;
    color:#777;
    margin-bottom:25px;
    font-size:15px;
}

.form-group{
    margin-bottom:20px;
}

label{
    display:block;
    margin-bottom:8px;
    color:#444;
    font-weight:600;
}

input{
    width:100%;
    height:45px;
    padding:0 15px;
    border:2px solid #e5e5e5;
    border-radius:12px;
    background:#fafafa;
    font-size:15px;
    transition:.3s;
}

input:hover{
    border-color:#667eea;
}

input:focus{
    outline:none;
    background:white;
    border-color:#667eea;
    box-shadow:0 0 0 4px rgba(102,126,234,.15);
}

.btn-login{
    width:100%;
    height:48px;
    border:none;
    border-radius:12px;
    background:linear-gradient(135deg,#667eea,#764ba2);
    color:white;
    font-size:16px;
    font-weight:700;
    cursor:pointer;
    transition:.3s;
}

.btn-login:hover{
    transform:translateY(-3px);
    box-shadow:0 12px 25px rgba(102,126,234,.4);
}

.btn-login:active{
    transform:scale(.98);
}

.error{
    color:#e53935;
    background:#ffebee;
    padding:12px;
    border-radius:10px;
    text-align:center;
    margin-bottom:20px;
    font-size:14px;
    font-weight:600;
}

.footer{
    text-align:center;
    margin-top:25px;
    color:#777;
    font-size:13px;
}

@media(max-width:500px){
    .login-box{
        width:90%;
        padding:25px;
    }
}
</style>

</head>

<body>

<div class="login-box">

<div class="code">ETU4391</div>

<h1>Parc ordinateurs</h1>
<p>Connexion à votre compte</p>

<%
String erreur=request.getParameter("erreur");

if(erreur!=null && erreur.equals("1")){
%>

<div class="error">
Nom d'utilisateur ou mot de passe incorrect.
</div>

<%
}else if(erreur!=null && erreur.equals("2")){
%>

<div class="error">
Veuillez vous connecter.
</div>

<%
}
%>

<form action="<%=request.getContextPath()%>/login" method="post">

<div class="form-group">
<label>Email</label>
<input
type="email"
name="email"
placeholder="Votre email"
required>
</div>

<div class="form-group">
<label>Mot de passe</label>
<input
type="password"
name="mot_de_passe"
placeholder="Votre mot de passe"
required>
</div>

<button class="btn-login" type="submit">
Se connecter
</button>

</form>

<div class="footer">
© 2026 Ordinateur Management. Tous droits réservés.
</div>

</div>

</body>
</html>