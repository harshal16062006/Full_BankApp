import AppNavbar from "./components/AppNavbar";
import CustomerPage from "./pages/CustomerPage";
import { ToastContainer } from "react-toastify";
import "react-toastify/dist/ReactToastify.css";
function App() {
  return (
    <>
      <AppNavbar />
      <CustomerPage />
      <ToastContainer position="top-right" autoClose={3000} />
    </>
  );
}


export default App;
