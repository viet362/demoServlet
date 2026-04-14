package com.example.demo;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.io.PrintWriter;

@WebServlet(name = "demo", value = "/demo")
public class Demo extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
//        super.doGet(req, resp);
//        System.out.println("Demo Servlet is called");
        resp.setContentType("text/html");
        PrintWriter out = resp.getWriter();
        out.println("<form method=\"post\" action=\"/demo\">\n" +
                "    <input type=\"text\" placeholder=\"Enter your name\" name=\"nameInput\">\n" +
                "    <button>Submit</button>\n" +
                "</form>");


    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = req.getParameter("nameInput");
        System.out.println("Name: " + name);
        PrintWriter out = resp.getWriter();
        out.println("<h1>Hello " + name + "</h1>");
    }
}
