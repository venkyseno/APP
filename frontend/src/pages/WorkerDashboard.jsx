import { useEffect, useState } from "react";
import api from "../api/api";

export default function WorkerDashboard() {
  const [cases, setCases] = useState([]);
  const workerId = localStorage.getItem("userId");

  useEffect(() => {
    fetchAssignedCases();
  }, []);

  const fetchAssignedCases = async () => {
    try {
      const res = await api.get(`/worker/cases/${workerId}`);
      setCases(res.data.data); // because SuccessResponse wraps in data
    } catch (err) {
      console.error("Failed to load worker cases");
    }
  };

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Assigned Work</h1>

      {cases.length === 0 && <p>No assigned work</p>}

      {cases.map((c) => (
        <div key={c.id} className="border p-4 mb-3 rounded shadow">
          <p><strong>Case ID:</strong> {c.id}</p>
          <p><strong>Description:</strong> {c.description}</p>
          <p><strong>Status:</strong> {c.status}</p>
          <p><strong>Service ID:</strong> {c.serviceId}</p>
        </div>
      ))}
    </div>
  );
}
