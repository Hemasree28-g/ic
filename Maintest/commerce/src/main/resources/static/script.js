const API_URL = "/api/coupons";

const form = document.getElementById("couponForm");
const table = document.getElementById("couponTable");
const message = document.getElementById("message");

// Display message
function showMessage(text) {
    message.textContent = text;
}
async function getCoupons() {

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to retrieve coupons");
        }

        const coupons = await response.json();

        table.innerHTML = "";

        coupons.forEach(coupon => {

            const row = document.createElement("tr");

            const values = [
                coupon.couponId,
                coupon.couponCode,
                coupon.description,
                coupon.discountPercentage,
                coupon.minimumOrderAmount,
                coupon.expiryDate,
                coupon.isActive ? "Active" : "Inactive"
            ];

            values.forEach(value => {

                const cell = document.createElement("td");
                cell.textContent = value ?? "";

                row.appendChild(cell);

            });

            const actionCell = document.createElement("td");

            const editButton = document.createElement("button");
            editButton.textContent = "Edit";
            editButton.className = "edit";
            editButton.onclick = () => editCoupon(coupon);

            const deleteButton = document.createElement("button");
            deleteButton.textContent = "Delete";
            deleteButton.className = "delete";
            deleteButton.onclick = () => deleteCoupon(coupon.couponId);

            actionCell.appendChild(editButton);
            actionCell.appendChild(deleteButton);

            row.appendChild(actionCell);

            table.appendChild(row);

        });

    } catch (error) {

        showMessage(error.message);

    }
}


// POST and PUT - Add or Update Coupon
form.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("couponId").value;

    const coupon = {

        couponCode: document.getElementById("couponCode").value,
        description: document.getElementById("description").value,

        discountPercentage: Number(
            document.getElementById("discountPercentage").value
        ),

        minimumOrderAmount: Number(
            document.getElementById("minimumOrderAmount").value
        ),

        expiryDate: document.getElementById("expiryDate").value,

        isActive: document.getElementById("isActive").value === "true"

    };

    const method = id ? "PUT" : "POST";

    const url = id ? `${API_URL}/${id}` : API_URL;

    try {

        const response = await fetch(url, {

            method: method,

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(coupon)

        });

        if (!response.ok) {
            throw new Error("Coupon operation failed. Check the coupon code.");
        }

        showMessage(id
            ? "Coupon updated successfully!"
            : "Coupon added successfully!"
        );

        resetForm();

        getCoupons();

    } catch (error) {

        showMessage(error.message);

    }

});


// Edit Coupon
function editCoupon(coupon) {

    document.getElementById("couponId").value =
        coupon.couponId;

    document.getElementById("couponCode").value =
        coupon.couponCode;

    document.getElementById("description").value =
        coupon.description;

    document.getElementById("discountPercentage").value =
        coupon.discountPercentage;

    document.getElementById("minimumOrderAmount").value =
        coupon.minimumOrderAmount;

    document.getElementById("expiryDate").value =
        coupon.expiryDate;

    document.getElementById("isActive").value =
        String(coupon.isActive);

    document.getElementById("formTitle").textContent =
        "Update Coupon";

    document.getElementById("submitButton").textContent =
        "Update Coupon";

    document.getElementById("cancelButton").hidden = false;

    window.scrollTo(0, 0);

}


// DELETE - Delete Coupon
async function deleteCoupon(id) {

    if (!confirm("Are you sure you want to delete this coupon?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete coupon");
        }

        showMessage("Coupon deleted successfully!");

        getCoupons();

    } catch (error) {

        showMessage(error.message);

    }

}


// Reset Form
function resetForm() {

    form.reset();

    document.getElementById("couponId").value = "";

    document.getElementById("formTitle").textContent =
        "Add New Coupon";

    document.getElementById("submitButton").textContent =
        "Add Coupon";

    document.getElementById("cancelButton").hidden = true;

}


// Load coupons when page opens
getCoupons();