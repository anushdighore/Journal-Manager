import axios from "axios";

const API_BASE_URL = "http://localhost:8080/api"

export const createEntry = async (entryData)=>{
    const response = await axios.post(`${API_BASE_URL}/entries`,entryData);
    return response.data;

};