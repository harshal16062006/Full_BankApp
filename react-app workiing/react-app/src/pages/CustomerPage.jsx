import { useEffect, useState } from "react";
import { Container, Button, Table, Card, Form } from "react-bootstrap";
import { FaEdit, FaTrash, FaPlus } from "react-icons/fa";
import { toast } from "react-toastify";

import {
  getAllCustomers,
  addCustomer,
  addAddress,
  updateCustomer,
  deleteCustomer,
} from "../services/customerService";

import CustomerFormModal from "../components/CustomerFormModal";

function CustomerPage() {
  // ================= STATE =================
  const [customers, setCustomers] = useState([]);
  const [showModal, setShowModal] = useState(false);
  const [editCustomer, setEditCustomer] = useState(null);
  const [search, setSearch] = useState("");

  // ================= FETCH =================
  const fetchCustomers = () => {
    getAllCustomers()
      .then((res) => setCustomers(res.data))
      .catch(() => toast.error("Failed to load customers"));
  };

  useEffect(() => {
    fetchCustomers();
  }, []);

  // ================= SAVE =================
  const handleSaveCustomer = async (data) => {
    try {
      if (editCustomer) {
       await updateCustomer(editCustomer.id, {
  name: data.name,
  email: data.email,
  mobileNo: data.mobileNo,
  address: {
    id: editCustomer.address.id, 
  },
});

        toast.success("Customer updated");
      } else {
        const addressRes = await addAddress({
          street: data.street,
          landmark: data.landmark,
          city: data.city,
          pinCode: data.pinCode,
        });

        await addCustomer({
          name: data.name,
          email: data.email,
          mobileNo: data.mobileNo,
          address: { id: addressRes.data.id },
        });

        toast.success("Customer added");
      }

      setShowModal(false);
      setEditCustomer(null);
      fetchCustomers();
    } catch {
      toast.error("Operation failed");
    }
  };

  // ================= DELETE =================
  const handleDelete = async (id) => {
    if (!window.confirm("Delete this customer?")) return;
    await deleteCustomer(id);
    toast.success("Customer deleted");
    fetchCustomers();
  };

  // ================= FILTER =================
  const filteredCustomers = customers.filter(
    (c) =>
      c.name.toLowerCase().includes(search.toLowerCase()) ||
      c.email.toLowerCase().includes(search.toLowerCase())
  );

  // ================= UI =================
  return (
    <Container className="mt-4">
      <Card className="shadow-sm">
        <Card.Body>
          {/* HEADER */}
          <div className="d-flex flex-wrap justify-content-between align-items-center mb-3">
            <h4 className="mb-2">Customer Management</h4>

            <div className="d-flex flex-wrap gap-2">
              <Form.Control
                type="text"
                placeholder="Search name / email"
                className="search-input"
                value={search}
                onChange={(e) => setSearch(e.target.value)}
              />

              <Button
                variant="primary"
                onClick={() => {
                  setEditCustomer(null);
                  setShowModal(true);
                }}
              >
                <FaPlus className="me-1" /> Add
              </Button>
            </div>
          </div>

          {/* TABLE */}
          <Table hover responsive>
            <thead>
              <tr>
                <th>#</th>
                <th>Name</th>
                <th>Email</th>
                <th>Mobile</th>
                <th>City</th>
                <th>Actions</th>
              </tr>
            </thead>

            <tbody>
              {filteredCustomers.length === 0 ? (
                <tr>
                  <td colSpan="6">No data</td>
                </tr>
              ) : (
                filteredCustomers.map((c, index) => (
                  <tr key={c.id}>
                    <td>{index + 1}</td>
                    <td>{c.name}</td>
                    <td>{c.email}</td>
                    <td>{c.mobileNo}</td>
                    <td>{c.address?.city}</td>
                    <td>
                      <Button
                        className="action-btn me-2"
                        variant="outline-primary"
                        onClick={() => {
                          setEditCustomer(c);
                          setShowModal(true);
                        }}
                      >
                        <FaEdit />
                      </Button>

                      <Button
                        className="action-btn"
                        variant="outline-danger"
                        onClick={() => handleDelete(c.id)}
                      >
                        <FaTrash />
                      </Button>
                    </td>
                  </tr>
                ))
              )}
            </tbody>
          </Table>
        </Card.Body>
      </Card>

      {/* MODAL */}
      <CustomerFormModal
        show={showModal}
        handleClose={() => {
          setShowModal(false);
          setEditCustomer(null);
        }}
        onSave={handleSaveCustomer}
        editData={editCustomer}
      />
    </Container>
  );
}

export default CustomerPage;
