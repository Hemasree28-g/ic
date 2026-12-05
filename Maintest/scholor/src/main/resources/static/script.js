const API_URL = "/api/scholarships";

const form = document.getElementById("scholarshipForm");
const table = document.getElementById("scholarshipTable");
const message = document.getElementById("message");

// Load all scholarships
async function getScholarships() {

    try {
        const response = await fetch(API_URL);

        if (!response.ok) {
            throw new Error("Unable to fetch scholarships");
        }

        const scholarships = await response.json();

        table.innerHTML = "";

        scholarships.forEach(scholarship => {

            const row = document.createElement("tr");

            const values = [
                scholarship.scholarshipId,
                scholarship.scholarshipName,
                scholarship.scholarshipType,
                scholarship.eligibleCourse,
                scholarship.minimumPercentage,
                scholarship.scholarshipAmount,
                scholarship.applicationDeadline,
                scholarship.scholarshipStatus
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
            editButton.onclick = () => editScholarship(scholarship);

            const deleteButton = document.createElement("button");
            deleteButton.textContent = "Delete";
            deleteButton.className = "delete";
            deleteButton.onclick = () => deleteScholarship(
                scholarship.scholarshipId
            );

            actionCell.appendChild(editButton);
            actionCell.appendChild(deleteButton);

            row.appendChild(actionCell);

            table.appendChild(row);
        });

    } catch (error) {
        showMessage(error.message);
    }
}


// Add or Update Scholarship
form.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("scholarshipId").value;

    const scholarship = {

        scholarshipName: document.getElementById("scholarshipName").value,
        scholarshipType: document.getElementById("scholarshipType").value,
        eligibleCourse: document.getElementById("eligibleCourse").value,
        minimumPercentage: Number(
            document.getElementById("minimumPercentage").value
        ),
        scholarshipAmount: Number(
            document.getElementById("scholarshipAmount").value
        ),
        applicationDeadline: document.getElementById("applicationDeadline").value,
        scholarshipStatus: document.getElementById("scholarshipStatus").value
    };

    const method = id ? "PUT" : "POST";

    const url = id ? `${API_URL}/${id}` : API_URL;

    try {

        const response = await fetch(url, {

            method: method,

            headers: {
                "Content-Type": "application/json"
            },

            body: JSON.stringify(scholarship)

        });

        const result = await response.json();

        if (!response.ok) {
            throw new Error(result.message || "Operation failed");
        }

        showMessage(id
            ? "Scholarship updated successfully!"
            : "Scholarship added successfully!"
        );

        resetForm();
        getScholarships();

    } catch (error) {
        showMessage(error.message);
    }
});


// Edit Scholarship
function editScholarship(scholarship) {

    document.getElementById("scholarshipId").value =
        scholarship.scholarshipId;

    document.getElementById("scholarshipName").value =
        scholarship.scholarshipName;

    document.getElementById("scholarshipType").value =
        scholarship.scholarshipType;

    document.getElementById("eligibleCourse").value =
        scholarship.eligibleCourse;

    document.getElementById("minimumPercentage").value =
        scholarship.minimumPercentage;

    document.getElementById("scholarshipAmount").value =
        scholarship.scholarshipAmount;

    document.getElementById("applicationDeadline").value =
        scholarship.applicationDeadline;

    document.getElementById("scholarshipStatus").value =
        scholarship.scholarshipStatus;

    document.getElementById("formTitle").textContent =
        "Update Scholarship";

    document.getElementById("submitButton").textContent =
        "Update Scholarship";

    document.getElementById("cancelButton").hidden = false;

    window.scrollTo(0, 0);
}


// Delete Scholarship
async function deleteScholarship(id) {

    if (!confirm("Are you sure you want to delete this scholarship?")) {
        return;
    }

    try {

        const response = await fetch(`${API_URL}/${id}`, {
            method: "DELETE"
        });

        if (!response.ok) {
            throw new Error("Unable to delete scholarship");
        }

        showMessage("Scholarship deleted successfully!");

        getScholarships();

    } catch (error) {
        showMessage(error.message);
    }
}


// Reset Form
function resetForm() {

    form.reset();

    document.getElementById("scholarshipId").value = "";

    document.getElementById("formTitle").textContent =
        "Add Scholarship";

    document.getElementById("submitButton").textContent =
        "Add Scholarship";

    document.getElementById("cancelButton").hidden = true;
}
function showMessage(text) {
    message.textContent = text;
}

getScholarships();