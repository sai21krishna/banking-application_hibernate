<%@ page import="org.hibernate.Session"%>
<%@ page import="org.hibernate.Transaction"%>
<%@ page import="java.util.List"%>
<%@ page import="com.bank.helper.FactoryProvider"%>
<%@ page import="com.bank.entities.Customer"%>
<%@ page import="com.bank.entities.Account"%>

<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Customer List</title>
    <style>
        body {
            font-family: Arial, sans-serif;
            margin: 20px;
        }
        table {
            width: 90%;
            border-collapse: collapse;
            margin: 0 auto;
        }
        th, td {
            padding: 10px;
            text-align: center;
            border: 1px solid #ccc;
        }
        th {
            background-color: #007bff;
            color: white;
        }
        tr:nth-child(even) {
            background-color: #f2f2f2;
        }
        h1 {
            text-align: center;
            color: #333;
        }
        a {
            display: block;
            text-align: center;
            margin-top: 20px;
            text-decoration: none;
            color: #007bff;
        }
        a:hover {
            color: #0056b3;
        }
    </style>
</head>
<body>
    <h1>Customer and Account List</h1>

    <%
        Session session1 = FactoryProvider.getFactory().openSession();
        Transaction tx = session1.beginTransaction();

        // 🔹 Use JOIN FETCH to eagerly load accounts
        List<Customer> customers = session1.createQuery(
            "SELECT DISTINCT c FROM Customer c LEFT JOIN FETCH c.accounts", Customer.class
        ).list();

        tx.commit();
        session1.close();
    %>

    <table>
        <tr>
            <th>Customer ID</th>
            <th>Name</th>
            <th>Email</th>
            <th>Accounts</th>
        </tr>
        <%
            for (Customer c : customers) {
        %>
        <tr>
            <td><%= c.getId() %></td>
            <td><%= c.getName() %></td>
            <td><%= c.getEmail() %></td>
            <td>
                <%
                    if (c.getAccounts() != null && !c.getAccounts().isEmpty()) {
                        for (Account acc : c.getAccounts()) {
                %>
                    <p><b>Account No:</b> <%= acc.getAccountNumber() %>, 
                       <b>Balance:</b> ₹<%= acc.getBalance() %></p>
                <%
                        }
                    } else {
                %>
                    <p>No Accounts</p>
                <%
                    }
                %>
            </td>
        </tr>
        <%
            }
        %>
    </table>

    <a href="addCustomer.jsp">➕ Add New Customer</a>
    <a href="addAccount.jsp">➕ Add New Account</a>
</body>
</html>
