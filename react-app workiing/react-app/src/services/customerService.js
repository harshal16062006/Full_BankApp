import axios from "axios";

// ================= BASE URL =================
const CUSTOMER_BASE_URL = "http://localhost:8080/api/customers";
const ADDRESS_BASE_URL = "http://localhost:8080/api/address";

// ================= CUSTOMER APIs =================

// Get all customers
export const getAllCustomers = () => {
  return axios.get(CUSTOMER_BASE_URL);
};

// Add customer (customer + address)
export const addCustomer = (customerData) => {
  return axios.post(CUSTOMER_BASE_URL, customerData);
};

// Update customer (PATCH – partial update)
export const updateCustomer = (id, customerData) => {
  return axios.patch(`${CUSTOMER_BASE_URL}/${id}`, customerData);
};

// Delete customer
export const deleteCustomer = (id) => {
  return axios.delete(`${CUSTOMER_BASE_URL}/${id}`);
};

// ================= ADDRESS APIs =================
export const addAddress = (addressData) => {
  return axios.post(ADDRESS_BASE_URL, addressData);
};
