package com.bank.servlets;

import java.io.IOException;
import java.util.Date;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.hibernate.Session;
import org.hibernate.Transaction;  // Hibernate Transaction

import com.bank.entities.Account;
import com.bank.helper.FactoryProvider;

@WebServlet("/addTransaction")
public class AddTransactionServlet extends HttpServlet {
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        int accountId = Integer.parseInt(request.getParameter("accountId"));
        String type = request.getParameter("type");
        double amount = Double.parseDouble(request.getParameter("amount"));

        Session session = FactoryProvider.getFactory().openSession();
        Transaction hibTx = session.beginTransaction();

        Account account = session.get(Account.class, accountId);

        // ✅ Use fully qualified entity name
        com.bank.entities.Transaction transaction = new com.bank.entities.Transaction();
        transaction.setType(type);
        transaction.setAmount(amount);
        transaction.setTimestamp(new Date());
        transaction.setAccount(account);

        if ("deposit".equalsIgnoreCase(type)) {
            account.setBalance(account.getBalance() + amount);
        } else if ("withdraw".equalsIgnoreCase(type)) {
            if (account.getBalance() >= amount) {
                account.setBalance(account.getBalance() - amount);
            } else {
                response.getWriter().println("<h2>Insufficient Balance!</h2>");
                session.close();
                return;
            }
        }

        session.save(transaction);
        hibTx.commit();
        session.close();

        response.getWriter().println("<h2>Transaction Successful!</h2>");
    }
}
