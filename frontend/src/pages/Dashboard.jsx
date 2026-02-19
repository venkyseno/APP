import { Routes, Route, Link } from "react-router-dom";
import CaseList from "./CaseList";
import CreateCase from "./CreateCase";
import Wallet from "./Wallet";
import Withdraw from "./Withdraw";

export default function Dashboard() {
  return (
    <div>
      <nav style={styles.nav}>
        <Link to="cases">Cases</Link>
        <Link to="create">Create</Link>
        <Link to="wallet">Wallet</Link>
        <Link to="withdraw">Withdraw</Link>
      </nav>

      <div style={styles.content}>
        <Routes>
          <Route path="cases" element={<CaseList />} />
          <Route path="create" element={<CreateCase />} />
          <Route path="wallet" element={<Wallet />} />
          <Route path="withdraw" element={<Withdraw />} />
        </Routes>
      </div>
    </div>
  );
}

const styles = {
  nav: {
    display: "flex",
    justifyContent: "space-around",
    padding: "12px",
    borderBottom: "1px solid #ddd",
  },
  content: {
    padding: "16px",
  },
};
