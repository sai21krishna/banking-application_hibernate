package com.bank.servlets;

import java.io.IOException;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;

import com.bank.entities.Customer;
import com.bank.helper.FactoryProvider;

@WebServlet("/listCustomers")
public class ListCustomersServlet extends HttpServlet {
    @Override
	protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        Session session = FactoryProvider.getFactory().openSession();
        List<Customer> customers = session.createQuery("from Customer", Customer.class).list();
        session.close();

        response.setContentType("text/html");
        var out = response.getWriter();

        out.println("<h1>Customers & Accounts</h1>");
        for (Customer c : customers) {
            out.println("<h3>" + c.getName() + " (" + c.getEmail() + ")</h3>");
            c.getAccounts().forEach(acc -> {
                out.println("<p>Account: " + acc.getAccountNumber() + 
                            " | Balance: " + acc.getBalance() + "</p>");
            });
        }
    }
}
