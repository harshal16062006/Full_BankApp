import { useEffect, useState } from "react";
import { Modal, Button, Form, Row, Col } from "react-bootstrap";

function CustomerFormModal({ show, handleClose, onSave, editData }) {
  const [formData, setFormData] = useState({
    name: "",
    email: "",
    mobileNo: "",
    street: "",
    landmark: "",
    city: "",
    pinCode: "",
  });

  // 🔥 EDIT MODE – OLD DATA FILL
  useEffect(() => {
    if (editData) {
      setFormData({
        name: editData.name,
        email: editData.email,
        mobileNo: editData.mobileNo,
        street: editData.address?.street || "",
        landmark: editData.address?.landmark || "",
        city: editData.address?.city || "",
        pinCode: editData.address?.pinCode || "",
      });
    } else {
      setFormData({
        name: "",
        email: "",
        mobileNo: "",
        street: "",
        landmark: "",
        city: "",
        pinCode: "",
      });
    }
  }, [editData]);

  const handleChange = (e) => {
    setFormData({ ...formData, [e.target.name]: e.target.value });
  };

  const handleSubmit = (e) => {
    e.preventDefault();
    onSave(formData);
  };

  return (
    <Modal show={show} onHide={handleClose} centered size="lg">
      <Modal.Header closeButton>
        <Modal.Title>
          {editData ? "Edit Customer" : "Add Customer"}
        </Modal.Title>
      </Modal.Header>

      <Form onSubmit={handleSubmit}>
        <Modal.Body>
          <Row>
            <Col md={6}>
              <Form.Control
                name="name"
                placeholder="Name"
                value={formData.name}
                onChange={handleChange}
                required
              />
            </Col>

            <Col md={6}>
              <Form.Control
                name="email"
                placeholder="Email"
                value={formData.email}
                onChange={handleChange}
                required
              />
            </Col>
          </Row>

          <Row className="mt-3">
            <Col md={6}>
              <Form.Control
                name="mobileNo"
                placeholder="Mobile"
                value={formData.mobileNo}
                onChange={handleChange}
                required
              />
            </Col>
          </Row>

          {!editData && (
            <>
              <hr />
              <Row>
                <Col md={6}>
                  <Form.Control
                    name="street"
                    placeholder="Street"
                    value={formData.street}
                    onChange={handleChange}
                  />
                </Col>
                <Col md={6}>
                  <Form.Control
                    name="landmark"
                    placeholder="Landmark"
                    value={formData.landmark}
                    onChange={handleChange}
                  />
                </Col>
              </Row>

              <Row className="mt-3">
                <Col md={6}>
                  <Form.Control
                    name="city"
                    placeholder="City"
                    value={formData.city}
                    onChange={handleChange}
                  />
                </Col>
                <Col md={6}>
                  <Form.Control
                    name="pinCode"
                    placeholder="Pin Code"
                    value={formData.pinCode}
                    onChange={handleChange}
                  />
                </Col>
              </Row>
            </>
          )}
        </Modal.Body>

        <Modal.Footer>
          <Button variant="secondary" onClick={handleClose}>
            Cancel
          </Button>
          <Button type="submit">
            {editData ? "Update" : "Save"}
          </Button>
        </Modal.Footer>
      </Form>
    </Modal>
  );
}

export default CustomerFormModal;
