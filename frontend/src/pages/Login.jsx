import { useNavigate } from "react-router-dom";

export default function Login() {
  const navigate = useNavigate();

  const handleLogin = () => {
    localStorage.setItem("userId", "101");
    navigate("/app");
  };

  return (
    <div style={styles.container}>
      <h2>Login</h2>

      <button style={styles.button} onClick={handleLogin}>
        Continue as User 101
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
