import axios from "axios";

const BASE_URL = 'http://localhost:8080/LearningApp/api/';

export const endpoints = {
    'subjects': '/subjects',
    'topics': '/topics',
    'materials': '/materials'
} 

export default axios.create({
    baseURL: BASE_URL
})