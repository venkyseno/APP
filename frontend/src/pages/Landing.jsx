import { useNavigate } from "react-router-dom";

export default function Landing() {
  const navigate = useNavigate();

  return (
    <div style={styles.container}>
      <h1>Local Services</h1>
      <p>Fast. Reliable. Transparent.</p>

      <button style={styles.button} onClick={() => navigate("/login")}>
        Get Started
      </button>
    </div>
  );
}

const styles = {
  container: {
    textAlign: "center",
    paddingTop: "120px",
  },
  button: {
    marginTop: "20px",
    padding: "12px 24px",
    background: "black",
    color: "white",
  },
};
