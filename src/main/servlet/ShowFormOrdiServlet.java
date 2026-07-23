package main.servlet;

import main.model.*;
import java.util.Vector;
import java.io.IOException;
import javax.servlet.*;
import javax.servlet.http.*;

public class ShowFormOrdiServlet extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse res)
            throws ServletException, IOException {
        
        Vector listeModeles = Modele.findAll();

        req.setAttribute("listeModeles", listeModeles);

        String idOrdinateur = req.getParameter("id");

        if (idOrdinateur != null && !idOrdinateur.isEmpty()) {
            int id = Integer.parseInt(idOrdinateur);
            Ordinateur ordinateur = Ordinateur.getById(id);
            req.setAttribute("ordinateur", ordinateur);
            req.setAttribute("action", "modifier");
        } else {
            req.setAttribute("action", "ajouter");
        }
        
        RequestDispatcher rd = req.getRequestDispatcher("/form.jsp");
        rd.forward(req, res);
    }
}