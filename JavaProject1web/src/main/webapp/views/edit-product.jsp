<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Edit Product Place</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="container container-sm">
        <header>
            <h1>Edit Product Place</h1>
        </header>

        <form action="/product/edit" method="post" class="form-card">
            <input type="hidden" name="id" value="${product.id}">
            
            <div class="form-group">
                <label>Name:</label>
                <input type="text" value="${product.name}" class="form-control" disabled>
            </div>
            
            <div class="form-group">
                <label>Type:</label>
                <input type="text" value="${product.type}" class="form-control" disabled>
            </div>

            <div class="form-group">
                <label for="place">Place:</label>
                <input type="text" id="place" name="place" value="${product.place}" required class="form-control">
            </div>

            <div class="form-group">
                <label>Warranty:</label>
                <input type="number" value="${product.warranty}" class="form-control" disabled>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Update Place</button>
                <a href="/" class="btn btn-clear">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>
