import axios from "axios";
import cookie from "react-cookies";

const BASE_URL = "http://localhost:8080/LearningApp/api";

export const endpoints = {
    // ENDPOINTS chung
    subjects: "/subjects",
    topics: "/topics",
    topicsBySubject: (subjectId) => `/topics/${subjectId}`,
    levels: "/levels",
    materials: "/materials",
    secureMaterials: "/secure/material",
    register: "/users",
    login: "/login",
    profile: "/secure/profile",
    classrooms: "/classrooms",
    addUserToClass: (classroomId, studentId) => `/classrooms/${classroomId}/add-user?studentId=${studentId}`,
    userClasses: (userId) => `/classrooms/user/${userId}`,
    classMessages: (classroomId) => `/classrooms/${classroomId}/messages`,
    sendMessage: (classroomId) => `/classrooms/${classroomId}/send`,
    exams: "/exams",
    questions: "/questions",
    answers: "/answers",
    examAttempts: "/secure/exam-attempts",
    examAttemptsByUser: (userId) => `/exam-attempts/${userId}`,
    materialsByUser: (userId) => `/materials/user/${userId}`,
    feedbacksByMaterial: (materialId) => `/materials/${materialId}/feedbacks`,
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
