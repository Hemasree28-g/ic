const API = "/api/patients";

const form = document.getElementById("patientForm");

// Register or Update Patient
form.addEventListener("submit", async function(event) {

    event.preventDefault();

    const id = document.getElementById("patientId").value;

    const patient = {
        patientName: document.getElementById("patientName").value,
        age: Number(document.getElementById("age").value),
        gender: document.getElementById("gender").value,
        phoneNumber: document.getElementById("phoneNumber").value,
        disease: document.getElementById("disease").value,
        doctorName: document.getElementById("doctorName").value,
        admissionDate: document.getElementById("admissionDate").value || null,
        roomNumber: document.getElementById("roomNumber").value,
        patientStatus: "ADMITTED"
    };

    const method = id ? "PUT" : "POST";

    const url = id ? `${API}/${id}` : API;

    try {

        const response = await fetch(url, {
            method: method,
            headers: {
                "Content-Type": "application/json"
            },
            body: JSON.stringify(patient)
        });

        if (!response.ok) {
            throw new Error("Unable to save patient");
        }

        alert(id ? "Patient updated successfully!" :
            "Patient registered successfully!");

        resetForm();
        loadPatients();

    } catch (error) {
        alert(error.message);
    }

});


// Get All Patients
async function loadPatients() {

    try {

        const response = await fetch(API);

        if (!response.ok) {
            throw new Error("Unable to retrieve patients");
        }

        const patients = await response.json();

        displayPatients(patients);

    } catch (error) {
        alert(error.message);
    }
}


// Display Patients
function displayPatients(patients) {

    const table = document.getElementById("patientTable");

    table.innerHTML = "";

    patients.forEach(patient => {

        const row = document.createElement("tr");

        const values = [
            patient.id,
            patient.patientName,
            patient.age,
            patient.gender,
            patient.phoneNumber,
            patient.disease,
            patient.doctorName,
            patient.admissionDate || "",
            patient.roomNumber,
            patient.patientStatus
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
        editButton.onclick = () => editPatient(patient);

        const dischargeButton = document.createElement("button");
        dischargeButton.textContent = "Discharge";
        dischargeButton.className = "discharge-btn";
        dischargeButton.onclick = () => dischargePatient(patient.id);

        const deleteButton = document.createElement("button");
        deleteButton.textContent = "Delete";
        deleteButton.className = "delete-btn";
        deleteButton.onclick = () => deletePatient(patient.id);

        actionCell.append(editButton, dischargeButton, deleteButton);

        row.appendChild(actionCell);

        table.appendChild(row);

    });

}


// Edit Patient
function editPatient(patient) {

    document.getElementById("patientId").value = patient.id;
    document.getElementById("patientName").value = patient.patientName;
    document.getElementById("age").value = patient.age;
    document.getElementById("gender").value = patient.gender;
    document.getElementById("phoneNumber").value = patient.phoneNumber;
    document.getElementById("disease").value = patient.disease;
    document.getElementById("doctorName").value = patient.doctorName;
    document.getElementById("admissionDate").value = patient.admissionDate || "";
    document.getElementById("roomNumber").value = patient.roomNumber;

    document.getElementById("submitBtn").textContent = "Update Patient";

    window.scrollTo(0, 0);
}


// Delete Patient
async function deletePatient(id) {

    if (!confirm("Are you sure you want to delete this patient?")) {
        return;
    }

    const response = await fetch(`${API}/${id}`, {
        method: "DELETE"
    });

    if (response.ok) {
        alert("Patient deleted successfully!");
        loadPatients();
    } else {
        alert("Unable to delete patient");
    }
}


// Discharge Patient
async function dischargePatient(id) {

    if (!confirm("Discharge this patient?")) {
        return;
    }

    const response = await fetch(`${API}/${id}/discharge`, {
        method: "PUT"
    });

    if (response.ok) {
        alert("Patient discharged successfully!");
        loadPatients();
    } else {
        alert("Unable to discharge patient");
    }
}


// Search Patients
async function searchPatients() {

    const type = document.getElementById("searchType").value;

    const value = document.getElementById("searchValue").value.trim();

    let url = API;

    if (type === "all") {
        loadPatients();
        return;
    }

    if (!value) {
        alert("Please enter a search value");
        return;
    }

    if (type === "doctor") {
        url += "/doctor/" + encodeURIComponent(value);
    }

    else if (type === "disease") {
        url += "/disease/" + encodeURIComponent(value);
    }

    else if (type === "status") {
        url += "/status/" + encodeURIComponent(value);
    }

    else if (type === "age") {

        if (!Number.isInteger(Number(value)) || Number(value) < 0) {
            alert("Please enter a valid age");
            return;
        }

        url += "/age/above/" + encodeURIComponent(value);
    }

    try {

        const response = await fetch(url);

        if (!response.ok) {
            throw new Error("Search failed");
        }

        const patients = await response.json();

        displayPatients(patients);

    } catch (error) {
        alert(error.message);
    }
}


// Reset Form
function resetForm() {

    form.reset();

    document.getElementById("patientId").value = "";

    document.getElementById("submitBtn").textContent = "Register Patient";
}


// Load patients when page opens
loadPatients();