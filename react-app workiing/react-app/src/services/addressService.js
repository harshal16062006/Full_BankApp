import axios from "axios";

const ADDRESS_URL = "http://localhost:8080/api/address";

export const getAllAddresses = () => {
  return axios.get(ADDRESS_URL);
};

export const addAddress = (address) => {
  return axios.post(ADDRESS_URL, address);
};
