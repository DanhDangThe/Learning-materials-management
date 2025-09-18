import axios from "axios";
import cookie from 'react-cookies'
const BASE_URL = 'http://localhost:8080/LearningApp/api/';

export const endpoints = {
    'subjects': '/subjects',
    'topics': '/topics',
    'topicsBySubject': (subjectId) => `/topics/${subjectId}`,
    'levels': "/levels",
    'materials': '/materials',
    'secureMaterials': '/secure/materials',
    'register': '/users',
    'login': '/login',
    'profile': '/secure/profile',
    'exams': '/exams',
    'questions': '/questions',
    'answers': '/answers',
    'examAttempts': "/secure/exam-attempts",
    'examAttemptsByUser': (userId) => `/exam-attempts/${userId}`,
    'materialsByUser': (userId) => `/materials/user/${userId}`,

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