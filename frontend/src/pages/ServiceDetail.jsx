import { useParams, useNavigate } from "react-router-dom";
import { services } from "../data/Services";
import { useState } from "react";

export default function ServiceDetail() {
  const { id } = useParams();
  const navigate = useNavigate();
  const [loading, setLoading] = useState(false);

  const service = services.find(
    s => s.id === Number(id)
  );

  if (!service) {
    return (
      <div className="p-6 text-center">
        <h2 className="text-xl font-semibold">
          Service not found
        </h2>
      </div>
    );
  }

  const handleBook = async () => {
    setLoading(true);

    try {
      const res = await fetch(
        "http://localhost:8080/api/cases",
        {
          method: "POST",
          headers: {
            "Content-Type": "application/json"
          },
          body: JSON.stringify({
            serviceId: service.id,
            description: service.name,
            customerPhone: "9999999999",
            assistedByUserId: 101
          })
        }
      );

      const data = await res.json();

      if (data?.data?.id) {
        navigate("/profile/orders");
      }

    } catch (err) {
      console.error(err);
      alert("Booking failed");
    }

    setLoading(false);
  };

  return (
    <div className="p-4">
      <img
        src={service.image}
        alt={service.name}
        className="rounded-xl mb-4"
      />

      <h1 className="text-2xl font-bold mb-2">
        {service.name}
      </h1>

      <p className="text-gray-600 mb-6">
        {service.description}
      </p>

      <button
        onClick={handleBook}
        className="bg-black text-white w-full py-3 rounded-xl"
      >
        {loading ? "Booking..." : "Confirm Booking"}
      </button>
    </div>
  );
}
