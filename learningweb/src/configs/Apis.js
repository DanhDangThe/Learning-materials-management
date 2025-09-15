import axios from "axios";
import cookie from 'react-cookies'
const BASE_URL = 'http://localhost:8080/LearningApp/api/';

export const endpoints = {
    'subjects': '/subjects',
    'topics': '/topics',
    'materials': '/materials',
    'register': '/users',
    'login': '/login',
    'profile': '/secure/profile'
} 
export const authApis = () => {
    return axios.create({
        baseURL: BASE_URL,
        headers: {
            'Authorization': `Bearer ${cookie.load('token')}`
        }
    })
}
export default axios.create({
    baseURL: BASE_URL
})