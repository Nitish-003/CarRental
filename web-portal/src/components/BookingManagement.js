import React, { useState, useEffect } from 'react';
import { Table, Button, Modal, Form, Badge, Row, Col, Card } from 'react-bootstrap';
import { toast } from 'react-toastify';
import axios from 'axios';

function BookingManagement() {
  const [bookings, setBookings] = useState([]);
  const [vehicles, setVehicles] = useState([]);
  const [customers, setCustomers] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editingBooking, setEditingBooking] = useState(null);
  const [formData, setFormData] = useState({
    customerId: '',
    vehicleId: '',
    startDate: '',
    endDate: '',
    totalAmount: '',
    status: 'PENDING'
  });

  const bookingStatuses = ['PENDING', 'CONFIRMED', 'ACTIVE', 'COMPLETED', 'CANCELLED'];

  useEffect(() => {
    fetchBookings();
    fetchVehicles();
    fetchCustomers();
  }, []);

  const fetchBookings = async () => {
    try {
      const response = await axios.get('http://localhost:8082/api/bookings');
      setBookings(response.data);
    } catch (error) {
      toast.error('Error fetching bookings');
    }
  };

  const fetchVehicles = async () => {
    try {
      const response = await axios.get('http://localhost:8081/api/vehicles/available');
      setVehicles(response.data);
    } catch (error) {
      toast.error('Error fetching vehicles');
    }
  };

  const fetchCustomers = async () => {
    try {
      const response = await axios.get('http://localhost:8083/api/customers');
      setCustomers(response.data);
    } catch (error) {
      toast.error('Error fetching customers');
    }
  };

  const handleSubmit = async (e) => {
    e.preventDefault();
    try {
      if (editingBooking) {
        await axios.put(`http://localhost:8082/api/bookings/${editingBooking.id}`, formData);
        toast.success('Booking updated successfully');
      } else {
        await axios.post('http://localhost:8082/api/bookings', formData);
        toast.success('Booking created successfully');
      }
      setShowModal(false);
      setEditingBooking(null);
      resetForm();
      fetchBookings();
    } catch (error) {
      toast.error('Error saving booking');
    }
  };

  const handleEdit = (booking) => {
    setEditingBooking(booking);
    setFormData({
      customerId: booking.customerId.toString(),
      vehicleId: booking.vehicleId.toString(),
      startDate: booking.startDate.substring(0, 16),
      endDate: booking.endDate.substring(0, 16),
      totalAmount: booking.totalAmount.toString(),
      status: booking.status
    });
    setShowModal(true);
  };

  const handleDelete = async (id) => {
    if (window.confirm('Are you sure you want to delete this booking?')) {
      try {
        await axios.delete(`http://localhost:8082/api/bookings/${id}`);
        toast.success('Booking deleted successfully');
        fetchBookings();
      } catch (error) {
        toast.error('Error deleting booking');
      }
    }
  };

  const handleConfirm = async (id) => {
    try {
      await axios.patch(`http://localhost:8082/api/bookings/${id}/confirm`);
      toast.success('Booking confirmed successfully');
      fetchBookings();
    } catch (error) {
      toast.error('Error confirming booking');
    }
  };

  const handleCancel = async (id) => {
    try {
      await axios.patch(`http://localhost:8082/api/bookings/${id}/cancel`);
      toast.success('Booking cancelled successfully');
      fetchBookings();
    } catch (error) {
      toast.error('Error cancelling booking');
    }
  };

  const resetForm = () => {
    setFormData({
      customerId: '',
      vehicleId: '',
      startDate: '',
      endDate: '',
      totalAmount: '',
      status: 'PENDING'
    });
  };

  const getStatusBadge = (status) => {
    const colors = {
      'PENDING': 'warning',
      'CONFIRMED': 'info',
      'ACTIVE': 'primary',
      'COMPLETED': 'success',
      'CANCELLED': 'danger'
    };
    return <Badge bg={colors[status]}>{status}</Badge>;
  };

  const getCustomerName = (customerId) => {
    const customer = customers.find(c => c.id === customerId);
    return customer ? `${customer.firstName} ${customer.lastName}` : 'Unknown';
  };

  const getVehicleInfo = (vehicleId) => {
    const vehicle = vehicles.find(v => v.id === vehicleId);
    return vehicle ? `${vehicle.make} ${vehicle.model} (${vehicle.licensePlate})` : 'Unknown';
  };

  return (
    <div>
      <Row className="mb-3">
        <Col>
          <h1>Booking Management</h1>
        </Col>
        <Col xs="auto">
          <Button variant="primary" onClick={() => setShowModal(true)}>
            Create New Booking
          </Button>
        </Col>
      </Row>

      <Card>
        <Card.Header>
          <h5>Booking Records ({bookings.length} bookings)</h5>
        </Card.Header>
        <Card.Body>
          <Table striped bordered hover responsive>
            <thead>
              <tr>
                <th>ID</th>
                <th>Customer</th>
                <th>Vehicle</th>
                <th>Start Date</th>
                <th>End Date</th>
                <th>Total Amount</th>
                <th>Status</th>
                <th>Actions</th>
              </tr>
            </thead>
            <tbody>
              {bookings.map((booking) => (
                <tr key={booking.id}>
                  <td>{booking.id}</td>
                  <td>{getCustomerName(booking.customerId)}</td>
                  <td>{getVehicleInfo(booking.vehicleId)}</td>
                  <td>{new Date(booking.startDate).toLocaleString()}</td>
                  <td>{new Date(booking.endDate).toLocaleString()}</td>
                  <td>₹{booking.totalAmount}</td>
                  <td>{getStatusBadge(booking.status)}</td>
                  <td>
                    <Button size="sm" variant="outline-primary" onClick={() => handleEdit(booking)}>
                      Edit
                    </Button>{' '}
                    {booking.status === 'PENDING' && (
                      <>
                        <Button size="sm" variant="outline-success" onClick={() => handleConfirm(booking.id)}>
                          Confirm
                        </Button>{' '}
                      </>
                    )}
                    {booking.status !== 'COMPLETED' && booking.status !== 'CANCELLED' && (
                      <Button size="sm" variant="outline-warning" onClick={() => handleCancel(booking.id)}>
                        Cancel
                      </Button>
                    )}{' '}
                    <Button size="sm" variant="outline-danger" onClick={() => handleDelete(booking.id)}>
                      Delete
                    </Button>
                  </td>
                </tr>
              ))}
            </tbody>
          </Table>
        </Card.Body>
      </Card>

      <Modal show={showModal} onHide={() => setShowModal(false)} size="lg">
        <Modal.Header closeButton>
          <Modal.Title>{editingBooking ? 'Edit Booking' : 'Create New Booking'}</Modal.Title>
        </Modal.Header>
        <Form onSubmit={handleSubmit}>
          <Modal.Body>
            <Row>
              <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Customer</Form.Label>
                  <Form.Select
                    value={formData.customerId}
                    onChange={(e) => setFormData({...formData, customerId: e.target.value})}
                    required
                  >
                    <option value="">Select Customer</option>
                    {customers.map(customer => (
                      <option key={customer.id} value={customer.id}>
                        {customer.firstName} {customer.lastName} ({customer.email})
                      </option>
                    ))}
                  </Form.Select>
                </Form.Group>
              </Col>
              <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Vehicle</Form.Label>
                  <Form.Select
                    value={formData.vehicleId}
                    onChange={(e) => setFormData({...formData, vehicleId: e.target.value})}
                    required
                  >
                    <option value="">Select Vehicle</option>
                    {vehicles.map(vehicle => (
                      <option key={vehicle.id} value={vehicle.id}>
                        {vehicle.make} {vehicle.model} - ₹{vehicle.dailyRate}/day
                      </option>
                    ))}
                  </Form.Select>
                </Form.Group>
              </Col>
            </Row>
            <Row>
              <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Start Date</Form.Label>
                  <Form.Control
                    type="datetime-local"
                    value={formData.startDate}
                    onChange={(e) => setFormData({...formData, startDate: e.target.value})}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>End Date</Form.Label>
                  <Form.Control
                    type="datetime-local"
                    value={formData.endDate}
                    onChange={(e) => setFormData({...formData, endDate: e.target.value})}
                    required
                  />
                </Form.Group>
              </Col>
            </Row>
            <Row>
              <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Total Amount</Form.Label>
                  <Form.Control
                    type="number"
                    step="0.01"
                    value={formData.totalAmount}
                    onChange={(e) => setFormData({...formData, totalAmount: e.target.value})}
                    required
                  />
                </Form.Group>
              </Col>
              <Col md={6}>
                <Form.Group className="mb-3">
                  <Form.Label>Status</Form.Label>
                  <Form.Select
                    value={formData.status}
                    onChange={(e) => setFormData({...formData, status: e.target.value})}
                  >
                    {bookingStatuses.map(status => (
                      <option key={status} value={status}>{status}</option>
                    ))}
                  </Form.Select>
                </Form.Group>
              </Col>
            </Row>
          </Modal.Body>
          <Modal.Footer>
            <Button variant="secondary" onClick={() => setShowModal(false)}>
              Cancel
            </Button>
            <Button variant="primary" type="submit">
              {editingBooking ? 'Update' : 'Create'}
            </Button>
          </Modal.Footer>
        </Form>
      </Modal>
    </div>
  );
}

export default BookingManagement;
