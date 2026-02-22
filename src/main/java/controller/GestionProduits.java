package controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.*;

import model.ProduitBean;

@WebServlet("/GestionProduits")
public class GestionProduits extends HttpServlet {

    private List<ProduitBean> listeProduit = new ArrayList<>();

    @Override
    public void init() {
        // Initialisation avec quelques produits
        listeProduit.add(new ProduitBean(1, "Ordinateur", 8000));
        listeProduit.add(new ProduitBean(2, "Téléphone", 3000));
    }

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        request.setAttribute("listeProduit", listeProduit);
        RequestDispatcher dispatcher = request.getRequestDispatcher("listeProduit.jsp");
        dispatcher.forward(request, response);
    } 
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        try {

            if ("ajouter".equals(action)) {
                int id = Integer.parseInt(request.getParameter("idProduit"));
                String nom = request.getParameter("nomProduit");
                double prix = Double.parseDouble(request.getParameter("prixProduit"));

                listeProduit.add(new ProduitBean(id, nom, prix));
            }

            if ("supprimer".equals(action)) {
                int id = Integer.parseInt(request.getParameter("idProduit"));

                listeProduit.removeIf(p -> p.getIdProduit() == id);
            }
        } catch (Exception e) {
            request.setAttribute("erreur", "Erreur : données invalides !");
        }

        request.setAttribute("listeProduit", listeProduit);
        RequestDispatcher dispatcher = request.getRequestDispatcher("listeProduit.jsp");
        dispatcher.forward(request, response);
    }
}
