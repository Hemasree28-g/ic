const API_URL = "http://localhost:9111/api/orders";

const orderForm = document.getElementById("orderForm");
const orderTable = document.getElementById("orderTable");

// Load all orders
async function loadOrders() {
    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch orders");
        }

        const orders = await response.json();
        displayOrders(orders);

    } catch (error) {
        alert(error.message);
    }
}

// Display orders in table
function displayOrders(orders) {

    orderTable.innerHTML = "";

    if (orders.length === 0) {
        orderTable.innerHTML =
            `<tr><td colspan="10">No orders found</td></tr>`;
        return;
    }

    orders.forEach(order => {

        const row = document.createElement("tr");

        const values = [
            order.id,
            order.customerName,
            order.phoneNumber,
            order.foodName,
            order.quantity,
            order.price,
            order.totalAmount,
            order.orderStatus,
            order.orderDate
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value ?? "";
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit-btn";
        editButton.onclick = () => editOrder(order.id);

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";
        deleteButton.onclick = () => deleteOrder(order.id);

        actionCell.appendChild(editButton);
        actionCell.appendChild(deleteButton);

        row.appendChild(actionCell);

        orderTable.appendChild(row);
    });
}

// Add or update order
orderForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("orderId").value;

    const order = {
        customerName: document.getElementById("customerName").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        foodName: document.getElementById("foodName").value,
        quantity: Number(document.getElementById("quantity").value),
        price: Number(document.getElementById("price").value),
        orderStatus: document.getElementById("orderStatus").value,
        orderDate: document.getElementById("orderDate").value
    };

    try {

        const response = await fetch(
            id ? `${API_URL}/${id}` : API_URL,
            {
                method: id ? "PUT" : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(order)
            }
        );

        if (!response.ok) {
            throw new Error("Unable to save order. Check the details.");
        }

        alert(id ? "Order updated successfully!" :
                      "Order placed successfully!");

        resetForm();
        loadOrders();

    } catch (error) {
        alert(error.message);
    }
});

// Edit order
async function editOrder(id) {

    try {
        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Order not found");
        }

        const order = await response.json();

        document.getElementById("orderId").value = order.id;
        document.getElementById("customerName").value = order.customerName;
        document.getElementById("phoneNumber").value = order.phoneNumber;
        document.getElementById("foodName").value = order.foodName;
        document.getElementById("quantity").value = order.quantity;
        document.getElementById("price").value = order.price;
        document.getElementById("orderStatus").value = order.orderStatus;
        document.getElementById("orderDate").value = order.orderDate;

        document.getElementById("formTitle").textContent = "Update Order";
        document.getElementById("submitBtn").textContent = "Update Order";

        window.scrollTo({ top: 0, behavior: "smooth" });

    } catch (error) {
        alert(error.message);
    }
}

// Delete order
async function deleteOrder(id) {

    if (!confirm("Are you sure you want to delete this order?")) {
        return;
    }

    try {
        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete order");
        }

        alert("Order deleted successfully!");
        loadOrders();

    } catch (error) {
        alert(error.message);
    }
}

// Search orders
async function searchOrders() {

    const customer = document.getElementById("searchCustomer").value.trim();
    const status = document.getElementById("searchStatus").value;
    const date = document.getElementById("searchDate").value;

    // Search by one filter at a time
    let url = API_URL;

    if (customer) {
        url += "/customer/" + encodeURIComponent(customer);
    } else if (status) {
        url += "/status/" + encodeURIComponent(status);
    } else if (date) {
        url += "/date/" + encodeURIComponent(date);
    } else {
        loadOrders();
        return;
    }

    try {
        const response = await fetch(url);

        if (!response.ok) {
            throw new Error("Search failed");
        }

        const orders = await response.json();
        displayOrders(orders);

    } catch (error) {
        alert(error.message);
    }
}

// Clear form
function resetForm() {

    orderForm.reset();

    document.getElementById("orderId").value = "";
    document.getElementById("formTitle").textContent = "Place New Order";
    document.getElementById("submitBtn").textContent = "Place Order";
}

// Load orders when page opens
loadOrders();