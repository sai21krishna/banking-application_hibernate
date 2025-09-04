<!DOCTYPE html>
<html>
<head>
    <title>Banking App</title>
    <style>
        body {
            font-family: Arial, Helvetica, sans-serif;
            background: linear-gradient(135deg, #74ebd5, #ACB6E5);
            margin: 0;
            padding: 0;
            display: flex;
            height: 100vh;
            align-items: center;
            justify-content: center;
        }

        .container {
            background: #fff;
            padding: 40px 60px;
            border-radius: 15px;
            box-shadow: 0 8px 20px rgba(0, 0, 0, 0.15);
            text-align: center;
            max-width: 400px;
            width: 100%;
        }

        h1 {
            color: #333;
            margin-bottom: 25px;
            font-size: 26px;
            font-weight: bold;
        }

        a {
            display: block;
            margin: 12px 0;
            padding: 12px;
            text-decoration: none;
            background: #4CAF50;
            color: white;
            border-radius: 8px;
            font-size: 16px;
            font-weight: 500;
            transition: background 0.3s ease, transform 0.2s ease;
        }

        a:hover {
            background: #45a049;
            transform: translateY(-2px);
        }
    </style>
</head>
<body>
    <div class="container">
        <h1>Welcome to Banking Application</h1>
        <a href="addCustomer.jsp">Add Customer</a>
        <a href="addAccount.jsp">Add Account</a>
        <a href="addTransaction.jsp">Add Transaction</a>
        <a href="listCustomers.jsp">View Customers & Accounts</a>
        
    </div>
</body>
</html>
