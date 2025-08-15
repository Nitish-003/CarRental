import React from 'react';
import { BrowserRouter as Router, Routes, Route } from 'react-router-dom';
import { Container } from 'react-bootstrap';
import 'bootstrap/dist/css/bootstrap.min.css';
import 'react-toastify/dist/ReactToastify.css';
import { ToastContainer } from 'react-toastify';

import Navigation from './components/Navigation';
import Dashboard from './components/Dashboard';
import VehicleManagement from './components/VehicleManagement';
import CustomerManagement from './components/CustomerManagement';
import BookingManagement from './components/BookingManagement';

function App() {
  return (
    <Router>
      <div className="App">
        <Navigation />
        <Container className="mt-4">
          <Routes>
            <Route path="/" element={<Dashboard />} />
            <Route path="/vehicles" element={<VehicleManagement />} />
            <Route path="/customers" element={<CustomerManagement />} />
            <Route path="/bookings" element={<BookingManagement />} />
          </Routes>
        </Container>
        <ToastContainer position="top-right" autoClose={3000} />
      </div>
    </Router>
  );
}

export default App;
