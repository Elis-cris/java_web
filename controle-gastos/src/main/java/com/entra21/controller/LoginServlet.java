package com.entra21.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import com.entra21.db.UsuarioDAO;
import com.entra21.model.Usuario;

@WebServlet("/login")
public class LoginServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        response.setCharacterEncoding("UTF-8");

        // CAPITUTAR OS DADOS DO FORMULÁRIO DE login

        String usuarioDitado = request.getParameter("usuario");
        String senhaDaigitado = request.getParameter("senha");

        UsuarioDAO dao = new UsuarioDAO();
        Usuario usuarioEncontrado = dao.autenticar(usuarioDitado, senhaDaigitado);

        if (usuarioEncontrado == null) {
            request.setAttribute("mensagemErro", "Usuário ou senha inválidos. Tente novamente.");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
           
            response.sendRedirect("painel.jsp");

        }
    }

}
