import { useNavigate } from "react-router-dom";
import { useEffect, useState } from "react";

export default function Profile() {
  const navigate = useNavigate();
  const [user, setUser] = useState(null);

  // ✅ Safe localStorage parsing
  useEffect(() => {
    const storedUser = localStorage.getItem("user");

    if (storedUser && storedUser !== "undefined") {
      try {
        setUser(JSON.parse(storedUser));
      } catch (error) {
        console.error("Invalid user in localStorage");
        localStorage.removeItem("user");
      }
    }
  }, []);

  const requireLogin = (callback) => {
    if (!user) {
      navigate("/login");
    } else {
      callback();
    }
  };

  return (
    <div className="p-6">
      <h1 className="text-2xl font-bold mb-4">Profile</h1>

      {/* Profile Details */}
      <ProfileItem
        label="Profile Details"
        onClick={() =>
          requireLogin(() => {
            alert("Show profile details here");
          })
        }
      />

      <ProfileItem
        label="Addresses"
        onClick={() => requireLogin(() => {})}
      />

      <ProfileItem
        label="Coupons"
        onClick={() => requireLogin(() => {})}
      />

      <ProfileItem
        label="Wallet (Cashback)"
        onClick={() =>
          requireLogin(() => navigate("/profile/wallet"))
        }
      />

      <ProfileItem
        label="Orders"
        onClick={() =>
          requireLogin(() => navigate("/profile/orders"))
        }
      />

      {/* Worker Dashboard */}
      <ProfileItem
        label="Worker Dashboard"
        onClick={() =>
          requireLogin(() => navigate("/worker/dashboard"))
        }
      />

      {/* Admin Dashboard */}
      <ProfileItem
        label="Admin Dashboard"
        onClick={() =>
          requireLogin(() => navigate("/admin/dashboard"))
        }
      />

      <ProfileItem label="Help" onClick={() => {}} />

      {user && (
        <button
          onClick={() => {
            localStorage.removeItem("user");
            setUser(null);
            navigate("/");
          }}
          className="mt-6 bg-red-600 text-white px-4 py-2 rounded"
        >
          Logout
        </button>
      )}
    </div>
  );
}

function ProfileItem({ label, onClick }) {
  return (
    <div
      onClick={onClick}
      className="flex justify-between items-center p-4 bg-white rounded-lg shadow mb-3 cursor-pointer hover:bg-gray-100"
    >
      <span>{label}</span>
      <span>›</span>
    </div>
  );
}
