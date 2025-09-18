import { useContext, useEffect, useState } from "react";
import { Await, useParams } from "react-router-dom";
import Apis, { authApis, endpoints } from "../configs/Apis";
import { Alert, Button, Card, Container, Form } from "react-bootstrap";
import { MyUserContext } from "../configs/MyContexts";

const ExamsDetail = () => {
    const { examId } = useParams();
    const [exam, setExam] = useState(null);
    const [questions, setQuestions] = useState([]);
    const [answers, setAnswers] = useState({});
    const [loading, setLoading] = useState(false);
    const [showResult, setShowResult] = useState(false);
    const [selectedAnswers, setSelectedAnswers] = useState({});
    const [resultMsg, setResultMsg] = useState(null);
    const [user,] = useContext(MyUserContext);

    useEffect(() => {
        const loadExam = async () => {
            try {
                setLoading(true);
                let res = await Apis.get(`${endpoints['exams']}/${examId}`);
                setExam(res.data);

                let questionRes = await authApis().get(`${endpoints['questions']}/${examId}`);
                setQuestions(questionRes.data);

                let ansObj = {};
                for (let q of questionRes.data) {
                    let ansRes = await authApis().get(`${endpoints['answers']}/${q.id}`);
                    ansObj[q.id] = ansRes.data;
                }
                setAnswers(ansObj);

            } catch (ex) {
                console.error(ex);
            } finally {
                setLoading(false);
            }
        }
        loadExam();
    }, [examId]);



    const handleFinish = async () => {

        let correctCount = 0;

        for (let q of questions) {
            const chosen = selectedAnswers[q.id];
            const correctAns = (answers[q.id] || []).find(a => a.isCorrect === true);

            if (chosen && correctAns && chosen === correctAns.id) {
                correctCount++;
            }
        }
        setShowResult(true);
        setResultMsg(
            `Bạn trả lời đúng ${correctCount}/${questions.length} câu`


        );
        try {
            let payload = {
                examName: exam.name,
                correctCount: correctCount,
                totalQuestions: questions.length
            };

            let res = await authApis().post(endpoints['examAttempts'], payload);

            if (res.status === 200) {
                console.log("Lưu kết quả bài thi thành công!");
            }
        } catch (err) {
            console.error("Lỗi khi lưu kết quả:", err);
        }
    };
    return (
        <>
            {loading || !exam ? (
                <div>Loading...</div>
            ) : (
                <Container className="mt-4">
                    <div className="text-center mb-5">
                        <h1>{exam.name}</h1>
                        <p className="text-muted">{exam.description}</p>
                    </div>

                    {resultMsg && (
                        <Alert variant="info" className="text-center fw-bold">
                            {resultMsg}
                        </Alert>
                    )}

                    {questions.map((q, index) => (
                        <Card key={q.id} className="mb-4 shadow-sm">
                            <Card.Body>
                                <Card.Title>
                                    Câu {index + 1}: {q.content}
                                </Card.Title>
                                <Form>
                                    {(answers[q.id] || []).map((a) => (
                                        <Form.Check key={a.id} type="radio" name={`question-${q.id}`} id={`answer-${a.id}`} label={a.content} value={a.id}
                                            disabled={showResult} className="mb-2" onChange={() => setSelectedAnswers({ ...selectedAnswers, [q.id]: a.id })}
                                        />
                                    ))}
                                </Form>
                            </Card.Body>
                        </Card>
                    ))}


                    <div>{!showResult && (
                        <Button variant="success" onClick={handleFinish}>
                            Hoàn thành
                        </Button>
                    )}</div>
                </Container>
            )}
        </>
    );
}
export default ExamsDetail;