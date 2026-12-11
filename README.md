# E-Commerce Backend - Capstone Project
Architecture: Controller -> Service Logic -> Repository -> MySQL
Entities: Product, Order (One-to-Many Relation Concept)
API Docs:
GET /api/products - All Products
POST /api/products - Add Product {"name":"Laptop","category":"Electronics","price":55000,"stock":10}
POST /api/orders - Place Order {"customerName":"Nivi","productName":"Laptop","quantity":1}
GET /api/orders - All Orders
Features: Stock Check, Total Amount Calculation, Order Status
