<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Add New Product</title>
    <link rel="stylesheet" href="/css/style.css">
</head>
<body>
    <div class="container container-sm">
        <header>
            <h1>Add New Product</h1>
        </header>

        <form action="/product/add" method="post" class="form-card">
            <div class="form-group">
                <label for="name">Name:</label>
                <input type="text" id="name" name="name" required class="form-control">
            </div>
            
            <div class="form-group">
                <label for="type">Type:</label>
                <input type="text" id="type" name="type" required class="form-control">
            </div>

            <div class="form-group">
                <label for="place">Place:</label>
                <input type="text" id="place" name="place" required class="form-control">
            </div>

            <div class="form-group">
                <label for="warranty">Warranty (Years):</label>
                <input type="number" id="warranty" name="warranty" required class="form-control">
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Add Product</button>
                <a href="/" class="btn btn-clear">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>
