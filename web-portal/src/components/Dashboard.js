import React, { useState, useEffect } from 'react';
import { Row, Col, Card, Badge } from 'react-bootstrap';
import axios from 'axios';

function Dashboard() {
  const [stats, setStats] = useState({
    vehicles: 0,
    customers: 0,
    bookings: 0,
    availableVehicles: 0
  });

  useEffect(() => {
    const fetchStats = async () => {
      try {
        const [vehiclesRes, customersRes, bookingsRes, availableVehiclesRes] = await Promise.all([
          axios.get('http://localhost:8081/api/vehicles'),
          axios.get('http://localhost:8083/api/customers'),
          axios.get('http://localhost:8082/api/bookings'),
          axios.get('http://localhost:8081/api/vehicles/available')
        ]);

        setStats({
          vehicles: vehiclesRes.data.length,
          customers: customersRes.data.length,
          bookings: bookingsRes.data.length,
          availableVehicles: availableVehiclesRes.data.length
        });
      } catch (error) {
        console.error('Error fetching stats:', error);
      }
    };

    fetchStats();
  }, []);

  return (
    <div>
      <h1 className="mb-4">Dashboard</h1>
      <Row>
        <Col md={3}>
          <Card className="text-center">
            <Card.Body>
              <Card.Title>Total Vehicles</Card.Title>
              <h2 className="text-primary">{stats.vehicles}</h2>
              <Badge bg="success">{stats.availableVehicles} Available</Badge>
            </Card.Body>
          </Card>
        </Col>
        <Col md={3}>
          <Card className="text-center">
            <Card.Body>
              <Card.Title>Total Customers</Card.Title>
              <h2 className="text-info">{stats.customers}</h2>
              <Badge bg="primary">Registered</Badge>
            </Card.Body>
          </Card>
        </Col>
        <Col md={3}>
          <Card className="text-center">
            <Card.Body>
              <Card.Title>Total Bookings</Card.Title>
              <h2 className="text-warning">{stats.bookings}</h2>
              <Badge bg="warning">Active</Badge>
            </Card.Body>
          </Card>
        </Col>
        <Col md={3}>
          <Card className="text-center">
            <Card.Body>
              <Card.Title>System Status</Card.Title>
              <h2 className="text-success">🟢 Online</h2>
              <Badge bg="success">All Services Running</Badge>
            </Card.Body>
          </Card>
        </Col>
      </Row>

      <Row className="mt-4">
        <Col md={6}>
          <Card>
            <Card.Header>Quick Actions</Card.Header>
            <Card.Body>
              <ul className="list-unstyled">
                <li>🚗 <a href="/vehicles">Manage Vehicles</a></li>
                <li>👥 <a href="/customers">Manage Customers</a></li>
                <li>📅 <a href="/bookings">Manage Bookings</a></li>
                <li>📊 View Reports</li>
              </ul>
            </Card.Body>
          </Card>
        </Col>
        <Col md={6}>
          <Card>
            <Card.Header>System Information</Card.Header>
            <Card.Body>
              <p><strong>Vehicle Service:</strong> <span className="text-success">Running on Port 8081</span></p>
              <p><strong>Customer Service:</strong> <span className="text-success">Running on Port 8083</span></p>
              <p><strong>Booking Service:</strong> <span className="text-success">Running on Port 8082</span></p>
              <p><strong>Web Portal:</strong> <span className="text-success">Running on Port 3000</span></p>
            </Card.Body>
          </Card>
        </Col>
      </Row>
    </div>
  );
}

export default Dashboard;
