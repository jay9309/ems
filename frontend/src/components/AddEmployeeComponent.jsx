import React, { useState } from "react";
import { createEmployee } from "../services/EmployeeService";
import { useNavigate } from "react-router-dom";

function AddEmployeeComponent() {
  const [firstName, setFirstName] = useState("");
  const [lastName, setLastName] = useState("");
  const [email, setEmail] = useState("");

  const navigate = useNavigate();

  function saveEmployee(e) {
    e.preventDefault();

    const employee = { firstName, lastName, email };

    createEmployee(employee).then(() => navigate("/employees"));
  }

  return (
    <div className="container mt-4">
      <h2>Add Employee</h2>

      <form>
        <input
          className="form-control mb-2"
          placeholder="First Name"
          onChange={(e) => setFirstName(e.target.value)}
        />

        <input
          className="form-control mb-2"
          placeholder="Last Name"
          onChange={(e) => setLastName(e.target.value)}
        />

        <input
          className="form-control mb-2"
          placeholder="Email"
          onChange={(e) => setEmail(e.target.value)}
        />

        <button className="btn btn-success" onClick={saveEmployee}>
          Save
        </button>
      </form>
    </div>
  );
}

export default AddEmployeeComponent;