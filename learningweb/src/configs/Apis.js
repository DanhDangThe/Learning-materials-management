import axios from "axios";
import cookie from "react-cookies";

const BASE_URL = "http://localhost:8080/LearningApp/api";

export const endpoints = {
    subjects: "/subjects",
    topics: "/topics",
    materials: "/materials",
    register: "/users",
    login: "/login",
    profile: "/secure/profile",
    classrooms: "/classrooms",
    addUserToClass: (classroomId, studentId) =>
        `/classrooms/${classroomId}/add-user?studentId=${studentId}`,
    userClasses: (userId) => `/classrooms/user/${userId}`,
    classMessages: (classroomId) => `/classrooms/${classroomId}/messages`,
    sendMessage: (classroomId) => `/classrooms/${classroomId}/send`,
    
};

// Axios bình thường cho các request không cần auth
export default axios.create({
    baseURL: BASE_URL,
});

// Axios cho các request cần token
export const authApis = () => {
    const token = cookie.load("token");
     console.log("Loaded token:", token); 
    let headers = {};
    if (token) {
        headers["Authorization"] = `Bearer ${token}`;
    }

    return axios.create({
        baseURL: BASE_URL,
        headers: headers,
    });
};



