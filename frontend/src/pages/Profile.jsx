import { useNavigate } from "react-router-dom";

export default function Profile() {
  const navigate = useNavigate();
  const user = JSON.parse(localStorage.getItem("user"));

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

      {/* Profile Header */}
      <ProfileItem
        label="Profile Details"
        onClick={() =>
          requireLogin(() => {
            alert("Show profile details modal here");
          })
        }
      />

      <ProfileItem label="Addresses" onClick={() => requireLogin(() => {})} />
      <ProfileItem label="Coupons" onClick={() => requireLogin(() => {})} />
      <ProfileItem
        label="Wallet (Cashback)"
        onClick={() => requireLogin(() => navigate("/profile/wallet"))}
      />
      <ProfileItem
        label="Orders"
        onClick={() => requireLogin(() => navigate("/profile/orders"))}
      />

      {/* Worker Option */}
      <ProfileItem
        label="Worker Dashboard"
        onClick={() =>
          requireLogin(() => navigate("/worker/dashboard"))
        }
      />

      {/* Admin Option */}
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
      className="flex justify-between items-center p-4 bg-white rounded-lg shadow mb-3 cursor-pointer"
    >
      <span>{label}</span>
      <span>›</span>
    </div>
  );
}
