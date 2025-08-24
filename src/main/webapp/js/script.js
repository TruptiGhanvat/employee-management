// Example JS: confirm before deleting an employee

function confirmDelete(employeeName) {
    return confirm("Are you sure you want to delete " + employeeName + "?");
}

// Optional: Form validation
function validateForm() {
    const name = document.forms["employeeForm"]["name"].value;
    if (name === "") {
        alert("Name must be filled out");
        return false;
    }
    return true;
}
