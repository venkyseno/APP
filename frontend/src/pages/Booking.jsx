import { useParams } from "react-router-dom";

export default function Booking() {
  const { id } = useParams();

  return (
    <div className="p-4 space-y-4">
      <h1 className="text-xl font-bold">Book Service</h1>
      <p>Service ID: {id}</p>
      <button className="bg-green-600 text-white p-3 rounded-lg w-full">
        Confirm Booking
      </button>
    </div>
  );
}
