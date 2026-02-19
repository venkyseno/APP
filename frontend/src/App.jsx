import { BrowserRouter, Routes, Route } from "react-router-dom";
import Layout from "./components/Layout";
import Home from "./pages/Home";
import ServiceDetail from "./pages/ServiceDetail.jsx";
import Booking from "./pages/Booking";
import Profile from "./pages/Profile";
import Orders from "./pages/Orders";
import Wallet from "./pages/Wallet";
import AskAI from "./pages/AskAI";

<div className="bg-red-500 text-white p-10">
  Tailwind Test
</div>


function App() {
  return (
    <BrowserRouter>
      <Layout>
        <Routes>
          <Route path="/" element={<Home />} />
          <Route path="/service/:id" element={<ServiceDetail />} />
          <Route path="/book/:id" element={<Booking />} />
          <Route path="/profile" element={<Profile />} />
          <Route path="/profile/orders" element={<Orders />} />
          <Route path="/profile/wallet" element={<Wallet />} />
          <Route path="/ask-ai" element={<AskAI />} />
        </Routes>
      </Layout>
    </BrowserRouter>
  );
}

export default App;
