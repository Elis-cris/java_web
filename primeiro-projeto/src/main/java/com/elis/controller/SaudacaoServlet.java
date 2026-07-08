package com.elis.controller;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;

@WebServlet("/saudacao")
public class SaudacaoServlet extends HttpServlet {

	@Override
		protected void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
            
            String nomeUsuario = request.getParameter("nome");

            request.setAttribute("nome", nomeUsuario);

            request.getRequestDispatcher("saudacao.jsp").forward(request, response);


		
		}
}