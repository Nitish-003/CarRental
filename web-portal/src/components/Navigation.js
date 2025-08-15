import React from 'react';
import { Navbar, Nav, Container } from 'react-bootstrap';
import { Link, useLocation } from 'react-router-dom';

function Navigation() {
  const location = useLocation();

  return (
    <Navbar bg="dark" variant="dark" expand="lg">
      <Container>
        <Navbar.Brand as={Link} to="/">🚗 Car Rental Portal</Navbar.Brand>
        <Navbar.Toggle aria-controls="basic-navbar-nav" />
        <Navbar.Collapse id="basic-navbar-nav">
          <Nav className="me-auto">
            <Nav.Link as={Link} to="/" className={location.pathname === '/' ? 'active' : ''}>
              Dashboard
            </Nav.Link>
            <Nav.Link as={Link} to="/vehicles" className={location.pathname === '/vehicles' ? 'active' : ''}>
              Vehicles
            </Nav.Link>
            <Nav.Link as={Link} to="/customers" className={location.pathname === '/customers' ? 'active' : ''}>
              Customers
            </Nav.Link>
            <Nav.Link as={Link} to="/bookings" className={location.pathname === '/bookings' ? 'active' : ''}>
              Bookings
            </Nav.Link>
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
}

export default Navigation;
