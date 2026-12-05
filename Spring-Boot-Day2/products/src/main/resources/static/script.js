const API_URL = "http://localhost:9055/api/products";

let products = [];

// GET - Display all products

function loadProducts() {

    fetch(API_URL)
        .then(response => {
            if (!response.ok) {
                throw new Error("Unable to fetch products");
            }

            return response.json();
        })
        .then(data => {
            products = data;
            displayProducts(products);
        })
        .catch(error => {
            console.error(error);
            alert("Error loading products");
        });
}


// Display products in table

function displayProducts(productList) {

    const table = document.getElementById("productTable");

    table.innerHTML = "";

    productList.forEach(product => {

        const row = document.createElement("tr");

        const values = [
            product.id,
            product.productName,
            product.brand,
            product.category,
            product.price,
            product.quantity,
            product.supplierName,
            product.availability ? "Available" : "Not Available"
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actions = document.createElement("td");

        const editBtn = document.createElement("button");
        editBtn.textContent = "Edit";
        editBtn.className = "edit";
        editBtn.onclick = () => editProduct(product.id);

        const deleteBtn = document.createElement("button");
        deleteBtn.textContent = "Delete";
        deleteBtn.className = "delete";
        deleteBtn.onclick = () => deleteProduct(product.id);

        actions.append(editBtn, deleteBtn);
        row.appendChild(actions);

        table.appendChild(row);

    });
}


// POST - Add Product / PUT - Update Product

document.getElementById("productForm")
    .addEventListener("submit", function(event) {

        event.preventDefault();

        const id = document.getElementById("productId").value;

        const product = {

            productName: document.getElementById("productName").value,

            brand: document.getElementById("brand").value,

            category: document.getElementById("category").value,

            price: Number(document.getElementById("price").value),

            quantity: Number(document.getElementById("quantity").value),

            supplierName: document.getElementById("supplierName").value,

            availability: document.getElementById("availability").value === "true"

        };

        const method = id ? "PUT" : "POST";

        const url = id ? `${API_URL}/${id}` : API_URL;

        fetch(url, {

            method: method,

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(product)

        })
        .then(response => {

            if (!response.ok) {
                throw new Error("Operation failed");
            }

            return response.text();

        })
        .then(() => {

            alert(id ? "Product updated!" : "Product added!");

            document.getElementById("productForm").reset();

            document.getElementById("productId").value = "";

            document.getElementById("submitBtn").textContent = "Add Product";

            loadProducts();

        })
        .catch(error => alert(error.message));

    });


// EDIT Product

function editProduct(id) {

    const product = products.find(p => p.id === id);

    if (!product) return;

    document.getElementById("productId").value = product.id;

    document.getElementById("productName").value = product.productName;

    document.getElementById("brand").value = product.brand;

    document.getElementById("category").value = product.category;

    document.getElementById("price").value = product.price;

    document.getElementById("quantity").value = product.quantity;

    document.getElementById("supplierName").value = product.supplierName;

    document.getElementById("availability").value = String(product.availability);

    document.getElementById("submitBtn").textContent = "Update Product";

    window.scrollTo(0, 0);

}


// DELETE Product

function deleteProduct(id) {

    if (!confirm("Do you want to delete this product?")) {
        return;
    }

    fetch(`${API_URL}/${id}`, {
        method: "DELETE"
    })
    .then(response => {

        if (!response.ok) {
            throw new Error("Delete failed");
        }

        alert("Product deleted successfully!");

        loadProducts();

    })
    .catch(error => alert(error.message));

}


// SEARCH Product

function searchProducts() {

    const searchValue = document.getElementById("search")
        .value.toLowerCase();

    const filteredProducts = products.filter(product =>

        product.productName.toLowerCase().includes(searchValue) ||
        product.brand.toLowerCase().includes(searchValue) ||
        product.category.toLowerCase().includes(searchValue)

    );

    displayProducts(filteredProducts);

}


// Load products when page opens

loadProducts();