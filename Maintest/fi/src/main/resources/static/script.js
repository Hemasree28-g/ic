const API_URL = "/api/fitness-equipment";


// =================================
// 1. ADD FITNESS EQUIPMENT
// =================================

document.getElementById("equipmentForm")
.addEventListener("submit", async function(event) {

    event.preventDefault();

    const equipmentId =
        document.getElementById("equipmentId").value;

    const equipment = {

        equipmentName:
            document.getElementById("equipmentName").value,

        equipmentCategory:
            document.getElementById("equipmentCategory").value,

        brand:
            document.getElementById("brand").value,

        equipmentCode:
            document.getElementById("equipmentCode").value,

        rentalPricePerDay:
            Number(document.getElementById("rentalPricePerDay").value),

        availableQuantity:
            Number(document.getElementById("availableQuantity").value),

        equipmentCondition:
            document.getElementById("equipmentCondition").value,

        availabilityStatus:
            document.getElementById("availabilityStatus").value === "true"
    };


    try {

        let response;

        if (equipmentId) {

            // UPDATE

            response = await fetch(`${API_URL}/${equipmentId}`, {

                method: "PUT",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(equipment)

            });

        } else {

            // INSERT

            response = await fetch(API_URL, {

                method: "POST",

                headers: {
                    "Content-Type": "application/json"
                },

                body: JSON.stringify(equipment)

            });

        }


        if (!response.ok) {

            const error = await response.text();

            throw new Error(error || "Operation failed");

        }

        alert(
            equipmentId
                ? "Equipment Updated Successfully!"
                : "Equipment Added Successfully!"
        );

        resetForm();

        getAllEquipment();


    } catch (error) {

        alert("Error: " + error.message);

    }

});



// =================================
// 2. GET ALL FITNESS EQUIPMENT
// =================================

async function getAllEquipment() {

    try {

        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch equipment");
        }

        const equipmentList = await response.json();

        const table = document.getElementById("equipmentTable");

        table.innerHTML = "";

        equipmentList.forEach(equipment => {

            const row = document.createElement("tr");

            const values = [
                equipment.equipmentId,
                equipment.equipmentName,
                equipment.equipmentCategory,
                equipment.brand,
                equipment.equipmentCode,
                equipment.rentalPricePerDay,
                equipment.availableQuantity,
                equipment.equipmentCondition,
                equipment.availabilityStatus ? "Available" : "Not Available"
            ];

            values.forEach(value => {

                const cell = document.createElement("td");

                cell.textContent = value ?? "";

                row.appendChild(cell);

            });


            const actionCell = document.createElement("td");


            // EDIT BUTTON

            const editButton = document.createElement("button");

            editButton.textContent = "Edit";

            editButton.className = "edit-btn";

            editButton.onclick = function() {

                editEquipment(equipment.equipmentId);

            };


            // DELETE BUTTON

            const deleteButton = document.createElement("button");

            deleteButton.textContent = "Delete";

            deleteButton.className = "delete-btn";

            deleteButton.onclick = function() {

                deleteEquipment(equipment.equipmentId);

            };


            actionCell.appendChild(editButton);

            actionCell.appendChild(deleteButton);

            row.appendChild(actionCell);

            table.appendChild(row);

        });


    } catch (error) {

        alert("Error: " + error.message);

    }

}



// =================================
// 3. GET EQUIPMENT BY ID
// =================================

async function editEquipment(id) {

    try {

        const response = await fetch(`${API_URL}/${id}`);

        if (!response.ok) {
            throw new Error("Equipment not found");
        }

        const equipment = await response.json();


        document.getElementById("equipmentId").value =
            equipment.equipmentId;

        document.getElementById("equipmentName").value =
            equipment.equipmentName;

        document.getElementById("equipmentCategory").value =
            equipment.equipmentCategory;

        document.getElementById("brand").value =
            equipment.brand;

        document.getElementById("equipmentCode").value =
            equipment.equipmentCode;

        document.getElementById("rentalPricePerDay").value =
            equipment.rentalPricePerDay;

        document.getElementById("availableQuantity").value =
            equipment.availableQuantity;

        document.getElementById("equipmentCondition").value =
            equipment.equipmentCondition;

        document.getElementById("availabilityStatus").value =
            String(equipment.availabilityStatus);


        document.getElementById("formTitle").textContent =
            "Update Fitness Equipment";

        document.getElementById("submitBtn").textContent =
            "Update Equipment";


        window.scrollTo({
            top: 0,
            behavior: "smooth"
        });


    } catch (error) {

        alert("Error: " + error.message);

    }

}



// =================================
// 4. DELETE FITNESS EQUIPMENT
// =================================

async function deleteEquipment(id) {

    const confirmDelete = confirm(
        "Are you sure you want to delete this equipment?"
    );

    if (!confirmDelete) {
        return;
    }


    try {

        const response = await fetch(`${API_URL}/${id}`, {

            method: "DELETE"

        });


        if (!response.ok) {

            const error = await response.text();

            throw new Error(error || "Delete failed");

        }


        alert("Equipment Deleted Successfully!");

        getAllEquipment();


    } catch (error) {

        alert("Error: " + error.message);

    }

}



// =================================
// 5. RESET FORM
// =================================

function resetForm() {

    document.getElementById("equipmentForm").reset();

    document.getElementById("equipmentId").value = "";

    document.getElementById("formTitle").textContent =
        "Add Fitness Equipment";

    document.getElementById("submitBtn").textContent =
        "Add Equipment";

}



// =================================
// LOAD DATA WHEN PAGE OPENS
// =================================

window.onload = function() {

    getAllEquipment();

};