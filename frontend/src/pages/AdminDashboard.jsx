import { useEffect, useState } from "react";
import api from "../api/api";

export default function AdminDashboard() {
  const [withdrawals, setWithdrawals] = useState([]);
  const token = localStorage.getItem("token");

  useEffect(() => {
    fetchPending();
  }, []);

  const fetchPending = async () => {
    try {
      const res = await api.get("/admin/withdrawals/pending", {
        headers: { Authorization: `Bearer ${token}` },
      });
      setWithdrawals(res.data);
    } catch (err) {
      console.error("Failed to fetch withdrawals");
    }
  };

  const approve = async (id) => {
    await api.post(`/admin/withdrawals/${id}/approve`, {}, {
      headers: { Authorization: `Bearer ${token}` },
    });
    fetchPending();
  };

  const reject = async (id) => {
    await api.post(`/admin/withdrawals/${id}/reject`, {}, {
      headers: { Authorization: `Bearer ${token}` },
    });
    fetchPending();
  };

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Admin Dashboard</h1>

      {withdrawals.length === 0 && (
        <p>No pending withdrawals</p>
      )}

      {withdrawals.map((w) => (
        <div
          key={w.id}
          className="border p-4 mb-3 rounded shadow-sm"
        >
          <p>User ID: {w.userId}</p>
          <p>Amount: ₹{w.amount}</p>
          <p>Status: {w.status}</p>

          <div className="mt-2">
            <button
              onClick={() => approve(w.id)}
              className="bg-green-600 text-white px-3 py-1 rounded mr-2"
            >
              Approve
            </button>

            <button
              onClick={() => reject(w.id)}
              className="bg-red-600 text-white px-3 py-1 rounded"
            >
              Reject
            </button>
          </div>
        </div>
      ))}
    </div>
  );
}
