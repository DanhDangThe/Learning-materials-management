import { useEffect, useState, useContext } from "react";
import { authApis, endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";

const ChatBox = ({ classroom }) => {
    const [user] = useContext(MyUserContext);
    const [messages, setMessages] = useState([]);
    const [message, setMessage] = useState("");

    useEffect(() => {
        if (!classroom || !classroom.id) return;
        const loadMessages = async () => {
            const res = await authApis().get(endpoints.classMessages(classroom.id));
            setMessages(res.data);
        };
        loadMessages();
    }, [classroom]);

    // Nếu classroom chưa có hoặc không có name, không render chat
    if (!classroom || typeof classroom !== "object" || !classroom.id || !classroom.name)
        return <div>Không tìm thấy lớp học!</div>;

    return (
        <div>
            <h3>
                Chat lớp {classroom.name ? classroom.name : `ID ${classroom.id}`}
            </h3>
            <div style={{ border: "1px solid #ccc", height: "200px", overflowY: "auto" }}>
                {messages.map((m, idx) => (
                    <div key={idx}>
                        <b>{m.senderId?.username}:</b> {m.message}
                    </div>
                ))}
            </div>
            <form onSubmit={async (e) => {
                e.preventDefault();
                if (!message.trim()) return;
                try {
                    await authApis().post(endpoints.sendMessage(classroom.id), null, { params: { message } });
                    setMessage("");
                    const res = await authApis().get(endpoints.classMessages(classroom.id));
                    setMessages(res.data);
                } catch {
                    alert("Gửi tin nhắn thất bại!");
                }
            }}>
                <input
                    value={message}
                    onChange={e => setMessage(e.target.value)}
                    placeholder="Nhập tin nhắn..."
                />
                <button type="submit">Gửi</button>
            </form>
        </div>
    );
};

export default ChatBox;