import cookie from 'react-cookies';

export const MyUserReducer = (current = null, action) => {
    switch (action.type) {
        case "login":
            return action.payload || null; // đảm bảo không trả về undefined
        case "logout":
            cookie.remove('token', { path: '/' }); // xóa token
            return null;
        default:
            return current;
    }
};

export default MyUserReducer;
