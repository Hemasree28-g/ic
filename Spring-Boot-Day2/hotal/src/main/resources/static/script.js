const API_URL = "/api/bookings";

const bookingForm = document.getElementById("bookingForm");
const bookingTable = document.getElementById("bookingTable");
const searchInput = document.getElementById("searchInput");

let allBookings = [];

// Get all bookings
async function loadBookings() {

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch bookings");
        }

        allBookings = await response.json();

        displayBookings(allBookings);

    } catch (error) {
        alert(error.message);
    }
}

// Display bookings
function displayBookings(bookings) {

    bookingTable.innerHTML = "";

    if (bookings.length === 0) {
        bookingTable.innerHTML =
            `<tr><td colspan="7">No bookings found</td></tr>`;
        return;
    }

    bookings.forEach(booking => {

        const row = document.createElement("tr");

        const values = [
            booking.id,
            booking.customerName,
            booking.phoneNumber,
            booking.roomNumber,
            booking.checkInDate,
            booking.checkOutDate
        ];

        values.forEach(value => {
            const cell = document.createElement("td");
            cell.textContent = value;
            row.appendChild(cell);
        });

        const actionCell = document.createElement("td");

        const editButton = document.createElement("button");
        editButton.textContent = "Edit";
        editButton.className = "edit-btn";
        editButton.addEventListener("click", () => editBooking(booking.id));

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";
        deleteButton.addEventListener("click", () => deleteBooking(booking.id));

        actionCell.appendChild(editButton);
        actionCell.appendChild(deleteButton);

        row.appendChild(actionCell);

        bookingTable.appendChild(row);
    });
}

// Add or Update booking
bookingForm.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("bookingId").value;

    const booking = {
        customerName: document.getElementById("customerName").value.trim(),
        phoneNumber: document.getElementById("phoneNumber").value.trim(),
        roomNumber: document.getElementById("roomNumber").value.trim(),
        checkInDate: document.getElementById("checkInDate").value,
        checkOutDate: document.getElementById("checkOutDate").value
    };

    if (booking.checkOutDate <= booking.checkInDate) {
        alert("Check-out date must be after check-in date");
        return;
    }

    try {

        const response = await fetch(
            id ? `${API_URL}/${id}` : API_URL,
            {
                method: id ? "PUT" : "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify(booking)
            }
        );

        if (!response.ok) {
            const errorText = await response.text();
            throw new Error(errorText || "Booking operation failed");
        }

        alert(id ? "Booking updated successfully!" : "Booking added successfully!");

        bookingForm.reset();
        resetForm();

        loadBookings();

    } catch (error) {
        alert(error.message);
    }
});

// Edit booking
function editBooking(id) {

    const booking = allBookings.find(item => item.id === id);

    if (!booking) {
        return;
    }

    document.getElementById("bookingId").value = booking.id;
    document.getElementById("customerName").value = booking.customerName;
    document.getElementById("phoneNumber").value = booking.phoneNumber;
    document.getElementById("roomNumber").value = booking.roomNumber;
    document.getElementById("checkInDate").value = booking.checkInDate;
    document.getElementById("checkOutDate").value = booking.checkOutDate;

    document.getElementById("formTitle").textContent = "Update Booking";
    document.getElementById("submitBtn").textContent = "Update Booking";
    document.getElementById("cancelBtn").hidden = false;

    window.scrollTo({ top: 0, behavior: "smooth" });
}

// Reset form
function resetForm() {

    document.getElementById("bookingId").value = "";
    document.getElementById("formTitle").textContent = "Add New Booking";
    document.getElementById("submitBtn").textContent = "Add Booking";
    document.getElementById("cancelBtn").hidden = true;
}

// Cancel edit
document.getElementById("cancelBtn").addEventListener("click", function() {
    bookingForm.reset();
    resetForm();
});

// Delete booking
async function deleteBooking(id) {

    if (!confirm("Are you sure you want to delete this booking?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete booking");
        }

        alert("Booking deleted successfully!");

        loadBookings();

    } catch (error) {
        alert(error.message);
    }
}

// Search by customer or room
searchInput.addEventListener("input", function() {

    const searchValue = this.value.toLowerCase();

    const filteredBookings = allBookings.filter(booking =>
        booking.customerName.toLowerCase().includes(searchValue) ||
        booking.roomNumber.toLowerCase().includes(searchValue)
    );

    displayBookings(filteredBookings);
});

// Load bookings when page opens
loadBookings();