package com.entra21.controller;

import jakarta.servlet.*;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import com.entra21.db.UsuarioDAO;
import com.entra21.model.Usuario;

@WebServlet("/cadastro")
public class CasdastroServlet extends HttpServlet {
    @Override
    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        request.setCharacterEncoding("UTF-8");
        
      // CAPITUTAR OS DADOS DO FORMULÁRIO DE CADASTRO

    
        String nome = request.getParameter("nome");
        String usuario = request.getParameter("usuario");
        String senha = request.getParameter("senha");

        // CRIAR UM OBJETO USUARIO COM OS DADOS CAPTURADOS

        Usuario novoUsuario = new Usuario(nome, usuario, senha);

        UsuarioDAO usuarioDAO = new UsuarioDAO();

        Boolean cadastroSucesso = usuarioDAO.cadastrar(novoUsuario);

        // CHAMAR O MÉTODO CADASTRAR DO USUARIODAO PARA INSERIR O NOVO USUÁRIO NO BANCO DE DADOS

        // ser for true, redirecionar para a página de login com uma mensagem de sucesso
        // se for false, redirecionar para a página de cadastro com uma mensagem de erro

        
        if (cadastroSucesso) {
            request.setAttribute("mensagemSucesso", "Cadastro realizado com sucesso!");
            request.getRequestDispatcher("login.jsp").forward(request, response);
        } else {
            request.setAttribute("mensagemErro", "Erro ao cadastrar usuário. Tente novamente.");
            request.getRequestDispatcher("cadastro.jsp").forward(request, response);

        }
    }
}
