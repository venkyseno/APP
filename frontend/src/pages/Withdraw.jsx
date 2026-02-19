import { useState } from "react";
import api from "../api/api";

export default function Withdraw() {
  const [amount, setAmount] = useState("");

  const userId = localStorage.getItem("userId");

  const handleWithdraw = async () => {
    try {
      const res = await api.post(`/wallet/${userId}/withdraw`, {
        amount: Number(amount),
      });

      alert("Withdrawal requested. ID: " + res.data.id);
      setAmount("");
    } catch (err) {
      alert(err.response?.data || "Error");
    }
  };

  return (
    <div>
      <h2>Withdraw</h2>

      <input
        placeholder="Enter amount"
        value={amount}
        onChange={(e) => setAmount(e.target.value)}
        style={{ width: "100%", padding: "10px" }}
      />

      <button
        onClick={handleWithdraw}
        style={{
          marginTop: "10px",
          width: "100%",
          padding: "12px",
          background: "black",
          color: "white",
        }}
      >
        Withdraw
      </button>
    </div>
  );
}
