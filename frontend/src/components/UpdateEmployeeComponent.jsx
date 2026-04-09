import React, { useEffect, useState } from "react";
import { getEmployee, updateEmployee } from "../services/EmployeeService";
import { useNavigate, useParams } from "react-router-dom";

function UpdateEmployeeComponent() {
  const { id } = useParams();
  const navigate = useNavigate();

  const [firstName, setFirstName] = useState("");
  const [lastName, setLastName] = useState("");
  const [email, setEmail] = useState("");

  useEffect(() => {
    getEmployee(id).then((res) => {
      setFirstName(res.data.firstName);
      setLastName(res.data.lastName);
      setEmail(res.data.email);
    });
  }, []);

  function updateEmp(e) {
    e.preventDefault();

    const employee = { firstName, lastName, email };

    updateEmployee(id, employee).then(() => navigate("/employees"));
  }

  return (
    <div className="container mt-4">
      <h2>Update Employee</h2>

      <form>
        <input
          className="form-control mb-2"
          value={firstName}
          onChange={(e) => setFirstName(e.target.value)}
        />

        <input
          className="form-control mb-2"
          value={lastName}
          onChange={(e) => setLastName(e.target.value)}
        />

        <input
          className="form-control mb-2"
          value={email}
          onChange={(e) => setEmail(e.target.value)}
        />

        <button className="btn btn-primary" onClick={updateEmp}>
          Update
        </button>
      </form>
    </div>
  );
}

export default UpdateEmployeeComponent;