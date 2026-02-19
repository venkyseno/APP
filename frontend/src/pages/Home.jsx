import { Link } from "react-router-dom";
import BannerSlider from "../components/BannerSlider";

const services = [
  { id: 1, name: "Plumber", price: "₹400 onwards" },
  { id: 2, name: "Electrician", price: "₹350 onwards" },
  { id: 3, name: "Carpenter", price: "₹500 onwards" },
  { id: 4, name: "Mason", price: "₹600 onwards" },
  { id: 5, name: "Helper", price: "₹300 onwards" },
  { id: 6, name: "Gardener", price: "₹450 onwards" },
];

export default function Home() {
  return (
    <div className="p-4 space-y-6">
      <BannerSlider />

      <h2 className="text-xl font-bold">All Services</h2>

      <div className="grid grid-cols-2 gap-4">
        {services.map((service) => (
          <Link
            key={service.id}
            to={`/service/${service.id}`}
            className="bg-white shadow rounded-xl p-4"
          >
            <div className="text-lg font-semibold">{service.name}</div>
            <div className="text-sm text-gray-500">
              {service.price}
            </div>
          </Link>
        ))}
      </div>
    </div>
  );
}
