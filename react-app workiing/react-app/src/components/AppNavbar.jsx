import { Navbar, Container } from "react-bootstrap";

function AppNavbar() {
  return (
    <Navbar bg="dark" variant="dark" expand="lg">
      <Container>
        <Navbar.Brand>Bank Management System</Navbar.Brand>
      </Container>
    </Navbar>
  );
}

export default AppNavbar;
