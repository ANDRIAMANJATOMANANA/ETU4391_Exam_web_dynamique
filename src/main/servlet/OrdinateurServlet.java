package main.servlet;

import com.google.gson.Gson;
import main.model.*;
import java.io.*;
import java.util.Vector;

import javax.servlet.*;
import javax.servlet.http.*;

public class OrdinateurServlet extends HttpServlet {
    
    protected void doGet(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        res.setContentType("text/plain");

        if(req.getServletPath().equals("/ordi/liste")) {
            res.setContentType("application/json");
            Vector ordinateurs = Ordinateur.findAll();
            String json = new Gson().toJson(ordinateurs);
            res.setCharacterEncoding("UTF-8");
            res.setHeader("Access-Control-Allow-Origin", "*");
            res.getWriter().write(json);
            return;
        }

        String idParam = req.getParameter("id");
        if(idParam != null && !idParam.isEmpty()) {
            if(req.getSession() == null || req.getSession().getAttribute("utilisateur") == null) {
                res.sendRedirect(req.getContextPath() + "/login.jsp?erreur=2");
                return;
            }
            int id = Integer.parseInt(idParam);
            try {
                Ordinateur.delete(id);                
            } catch (Exception e) {
                req.setAttribute("message", e.getMessage());
                RequestDispatcher dispatcher = req.getRequestDispatcher("/erreur.jsp");
                dispatcher.forward(req, res);
            }
        }

        Vector ordinateurs = Ordinateur.findAll();
        req.setAttribute("ordinateurs", ordinateurs);
        RequestDispatcher dispatcher = req.getRequestDispatcher("/liste.jsp");
        dispatcher.forward(req, res);
    }
    
    private int parseValeur(String valeur) {
        if (valeur == null || valeur.trim().isEmpty()) {
            return 0;
        }
        String numerique = valeur.replaceAll("[^0-9]", "");
        if (numerique.isEmpty()) {
            return 0;
        }
        return Integer.parseInt(numerique);
    }

    protected void doPost(HttpServletRequest req, HttpServletResponse res) throws ServletException, IOException {
        if(req.getSession() == null || req.getSession().getAttribute("utilisateur") == null) {
            res.sendRedirect(req.getContextPath() + "/login.jsp?erreur=2");
            return;
        }
        res.setContentType("text/plain");
        
        int id_modele = Integer.parseInt(req.getParameter("modele"));
        String processeur = req.getParameter("processeur");
        int ram = parseValeur(req.getParameter("ram"));
        int stockage = parseValeur(req.getParameter("stockage"));

        Modele m = new Modele();

        Ordinateur ordinateur = new Ordinateur();
        ordinateur.setModele(m.getById(id_modele));
        ordinateur.setProcesseur(processeur);
        ordinateur.setRam(ram);
        ordinateur.setStockage(stockage);

        String idParam = req.getParameter("id_ordinateur");
        if(idParam != null && !idParam.isEmpty()) {
            int id_ordinateur = Integer.parseInt(idParam);
            ordinateur.setId(id_ordinateur);
            ordinateur.update(ordinateur);
        } else {
            ordinateur.save(ordinateur);
        }
        
        Vector ordinateurs = Ordinateur.findAll();
        req.setAttribute("ordinateurs", ordinateurs);
        
        RequestDispatcher dispatcher = req.getRequestDispatcher("/liste.jsp");
        dispatcher.forward(req, res);
    }
    
}
