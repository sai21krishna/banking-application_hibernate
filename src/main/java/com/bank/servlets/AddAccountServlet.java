package com.bank.servlets;

import java.io.IOException;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;

import com.bank.entities.Account;
import com.bank.entities.Customer;
import com.bank.helper.FactoryProvider;

@WebServlet("/addAccount")
public class AddAccountServlet extends HttpServlet {
    @Override
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int customerId = Integer.parseInt(request.getParameter("customerId"));
        String accountNumber = request.getParameter("accountNumber");
        double balance = Double.parseDouble(request.getParameter("balance"));

        Session session = FactoryProvider.getFactory().openSession();
        Transaction tx = session.beginTransaction();

        Customer customer = session.get(Customer.class, customerId);

        Account account = new Account();
        account.setAccountNumber(accountNumber);
        account.setBalance(balance);
        account.setCustomer(customer);

        session.save(account);
        tx.commit();
        session.close();

        response.getWriter().println("<h2>Account Created Successfully!</h2>");
    }
}
