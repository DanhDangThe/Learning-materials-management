import { useEffect, useState } from "react";
import { useLocation } from "react-router-dom";

const PaymentResult = () => {
    const location = useLocation();
    const [status, setStatus] = useState("");
    const [message, setMessage] = useState("");
    const [amount, setAmount] = useState("");
    const [transactionCode, setTransactionCode] = useState("");
    const [paymentDate, setPaymentDate] = useState("");

    useEffect(() => {
        const params = new URLSearchParams(location.search);
        setStatus(params.get("status"));
        setMessage(params.get("message"));
        setAmount(params.get("amount"));
        setTransactionCode(params.get("transactionCode"));
        setPaymentDate(params.get("paymentDate"));
    }, [location.search]);

    return (
        <div style={{ maxWidth: 500, margin: "40px auto", padding: 24, border: "1px solid #ccc", borderRadius: 8 }}>
            <h2>Kết quả thanh toán VNPay</h2>
            {status === "success" ? (
                <>
                    <p style={{ color: "green" }}>Thanh toán thành công!</p>
                    <p><b>Số tiền:</b> {amount} VND</p>
                    <p><b>Mã giao dịch:</b> {transactionCode}</p>
                    <p><b>Thời gian:</b> {paymentDate ? new Date(Number(paymentDate)).toLocaleString() : ""}</p>
                </>
            ) : status === "failed" ? (
                <>
                    <p style={{ color: "red" }}>Thanh toán thất bại!</p>
                    <p>{message && decodeURIComponent(message)}</p>
                </>
            ) : (
                <>
                    <p style={{ color: "orange" }}>Có lỗi xảy ra!</p>
                    <p>{message && decodeURIComponent(message)}</p>
                </>
            )}
        </div>
    );
};

export default PaymentResult;