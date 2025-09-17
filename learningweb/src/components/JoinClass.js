import { useEffect, useState, useContext } from "react";
import Apis, { authApis, endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";

const JoinClass = () => {
    const [classrooms, setClassrooms] = useState([]);
    const [joinedClasses, setJoinedClasses] = useState([]);
    const [loading, setLoading] = useState(true);
    const [msg, setMsg] = useState("");
    const [user] = useContext(MyUserContext);

    useEffect(() => {
        const loadClassrooms = async () => {
            let res = await Apis.get(endpoints.classrooms);
            setClassrooms(res.data);
        };
        loadClassrooms();

        if (user && user.id) {
            const loadJoined = async () => {
                let res = await authApis().get(endpoints.userClasses(user.id));
                setJoinedClasses(res.data.map(c => c.id));
            };
            loadJoined();
        }
        setLoading(false);
    }, [user]);

    const addUserToClass = async (classroomId) => {
        if (!user || !user.id) {
            setMsg("Bạn cần đăng nhập để tham gia lớp!");
            return;
        }
        try {
            await authApis().post(
                endpoints.addUserToClass(classroomId, user.id)
            );
            setMsg("Tham gia lớp thành công!");
            // Cập nhật lại danh sách lớp đã tham gia
            let res = await authApis().get(endpoints.userClasses(user.id));
            setJoinedClasses(res.data.map(c => c.id));
        } catch (err) {
            setMsg("Tham gia lớp thất bại!");
        }
    };

    // Hàm xử lý thanh toán
  const handlePayment = async (classroom) => {
    setMsg("");
    try {
        // 1. Gọi API tạo payment/enrollment (endpoint mới)
        const paymentRes = await authApis().post(
            "/enrollment-payment/create",
            null,
            { params: { classroomId: classroom.id } }
        );
        const transactionCode = paymentRes.data.transactionCode;

        // 2. Gọi API lấy link VNPay (endpoint mới)
        const vnpayRes = await authApis().post(
            `/enrollment-payment/create-vnpay-url?transactionCode=${transactionCode}`
        );
        window.location.href = vnpayRes.data;
    } catch (err) {
        setMsg("Không thể tạo giao dịch thanh toán!");
    }
};


    // Lọc bỏ lớp đã tham gia
    const availableClasses = classrooms.filter(c => !joinedClasses.includes(c.id));

    return (
        <>
            <h1>Danh sách lớp học</h1>
            {loading ? <p>Đang tải...</p> :
                <ul>
                    {availableClasses.map(c => (
                        <li key={c.id}>
                            {c.name}{" "}
                            {user && user.id ? (
                                c.price > 0 ? (
                                    <button onClick={() => handlePayment(c)}>Thanh toán</button>
                                ) : (
                                    <button onClick={() => addUserToClass(c.id)}>Tham gia</button>
                                )
                            ) : (
                                <span style={{color: "red"}}>Bạn cần đăng nhập để tham gia</span>
                            )}
                        </li>
                    ))}
                </ul>
            }
            {msg && <p>{msg}</p>}
        </>
    );
};

export default JoinClass;