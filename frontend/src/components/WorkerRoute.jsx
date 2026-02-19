import { Navigate } from "react-router-dom";

export default function WorkerRoute({ children }) {
  const user = JSON.parse(localStorage.getItem("user"));

  if (!user || user.role !== "WORKER") {
    return <Navigate to="/login" />;
  }

  return children;
}
