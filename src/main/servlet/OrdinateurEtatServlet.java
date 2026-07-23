package main.servlet;

import java.io.IOException;
import java.sql.Date;

import main.model.Ordinateur;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

public class OrdinateurEtatServlet extends HttpServlet {
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        resp.setHeader("Access-Control-Allow-Origin", "*");
        int idOrdinateur = Integer.parseInt(req.getParameter("id_ordinateur"));
        int etat = Integer.parseInt(req.getParameter("etat"));
        String observations = req.getParameter("observations");
        Date date = Date.valueOf(req.getParameter("date"));

        Ordinateur.insertOrdiEtat(idOrdinateur, etat, observations, date);
        resp.setContentType("application/json");
        resp.setCharacterEncoding("UTF-8");

        resp.getWriter().write(
            "{\"success\":true,\"message\":\"État enregistré\"}"
        );
    }
}
