<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Product Management</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>Product Management Dashboard</h1>
            <a href="/product/add" class="btn btn-primary">Add New Product</a>
        </header>

        <section class="search-section">
            <form action="/products/search" method="get" class="search-form">
                <select name="searchBy" class="form-control">
                    <option value="name">Name</option>
                    <option value="place">Place</option>
                    <option value="type">Type</option>
                    <option value="warranty">Warranty</option>
                </select>
                <input type="text" name="query" placeholder="Enter search query..." required class="form-control">
                <button type="submit" class="btn btn-secondary">Search</button>
                <a href="/" class="btn btn-clear">Clear</a>
            </form>
            <c:if test="${not empty error}">
                <p class="error-msg">${error}</p>
            </c:if>
        </section>

        <section class="table-section">
            <table>
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Name</th>
                        <th>Type</th>
                        <th>Place</th>
                        <th>Warranty (Years)</th>
                        <th>Actions</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="product" items="${products}" varStatus="status">
                        <tr>
                            <td>${status.index + 1}</td>
                            <td>${product.name}</td>
                            <td>${product.type}</td>
                            <td>${product.place}</td>
                            <td>${product.warranty}</td>
                            <td class="action-cell">
                                <a href="/product/edit/${product.id}" class="btn btn-sm btn-edit">Edit Place</a>
                                <a href="/product/delete/${product.id}" class="btn btn-sm btn-delete" onclick="return confirm('Are you sure you want to delete this product?');">Delete</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </section>
    </div>
</body>
</html>
