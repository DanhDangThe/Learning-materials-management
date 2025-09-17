import { useEffect, useState, useContext } from "react";
import { authApis, endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";
import { useNavigate } from "react-router-dom";

const MyClasses = () => {
    const [user] = useContext(MyUserContext);
    const [classes, setClasses] = useState([]);
    const nav = useNavigate();

    useEffect(() => {
        const load = async () => {
            if (user) {
                const res = await authApis().get(endpoints.userClasses(user.id));
                setClasses(res.data);
            }
        };
        load();
    }, [user]);

    const goToChat = (classroomId) => {
        nav(`/chat/${classroomId}`);
    };

    return (
        <>
            <h2>Các lớp đã tham gia</h2>
            <ul>
                {classes.map(c => (
                    <li key={c.id}>
                        {c.name}
                        <button onClick={() => goToChat(c.id)}>Chat</button>
                    </li>
                ))}
            </ul>
        </>
    );
};

export default MyClasses;