package main.servlet;

import main.model.Utilisateur;
import javax.servlet.http.HttpServlet;

public class LoginServlet extends HttpServlet {
    protected void doGet(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, java.io.IOException {
        response.sendRedirect(request.getContextPath() + "/login.jsp");
    }

    protected void doPost(javax.servlet.http.HttpServletRequest request, javax.servlet.http.HttpServletResponse response) throws javax.servlet.ServletException, java.io.IOException {
        String email = request.getParameter("email");
        String motDePasse = request.getParameter("mot_de_passe");

        if (Utilisateur.checkLogin(email, motDePasse)) {
            Utilisateur utilisateur = Utilisateur.getByEmail(email);
            request.getSession().setAttribute("utilisateur", utilisateur);
            response.sendRedirect(request.getContextPath() + "/ordi");
        } else {
            response.sendRedirect(request.getContextPath() + "/login.jsp?erreur=1");
        }
    }
}
