import { useEffect, useState } from "react";
import { authApis, endpoints } from "../configs/Apis";
import MySpinner from "../layout/MySpinner";

const Results = () => {
  const [attempts, setAttempts] = useState([]);
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    const loadExamAttempts = async () => {
      setLoading(true);
      try {
        const userRes = await authApis().get(endpoints.profile);
        const userId = userRes.data.id;

        const attemptsRes = await authApis().get(endpoints.examAttemptsByUser(userId));
        setAttempts(attemptsRes.data);
      } catch (err) {
        console.error("Lỗi khi load lịch sử làm bài:", err);
      } finally {
        setLoading(false);
      }
    };

    loadExamAttempts();
  }, []);

  return (
    <>
      {loading ? (
        <MySpinner />
      ) : attempts.length === 0 ? (
        <p>Bạn chưa có lịch sử làm bài nào.</p>
      ) : (
        <div className="container mt-3">
          <h2 className="mb-3">Lịch sử làm bài</h2>
          <table className="table table-striped table-bordered">
            <thead className="table-dark">
              <tr>
                <th>#</th>
                <th>Tên đề thi</th>
                <th>Kết quả</th>
                <th>Điểm (%)</th>
              </tr>
            </thead>
            <tbody>
              {attempts.map((a, idx) => {
                const score = ((a.correctCount / a.totalQuestions) * 100).toFixed(2);
                return (
                  <tr key={a.id}>
                    <td>{idx + 1}</td>
                    <td>{a.examName}</td>
                    <td>{a.correctCount}/{a.totalQuestions} câu đúng</td>
                    <td>{score}%</td>
                  </tr>
                );
              })}
            </tbody>
          </table>
        </div>
      )}
    </>
  );
};

export default Results;
