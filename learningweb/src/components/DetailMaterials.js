import { useEffect, useState, useContext } from "react";
import { useParams } from "react-router-dom";
import Apis, { authApis, endpoints } from "../configs/Apis";
import { Card, Button, Form, ListGroup, Dropdown, ButtonGroup } from "react-bootstrap";
import MySpinner from "../layout/MySpinner";
import { MyUserContext } from "../configs/MyContexts";

const DetailMaterials = () => {
  const { id } = useParams();
  const [material, setMaterial] = useState(null);
  const [loading, setLoading] = useState(false);
  const [feedbacks, setFeedbacks] = useState([]);
  const [content, setContent] = useState("");
  const [submitting, setSubmitting] = useState(false);

  // mode = loại feedback khi gửi
  const [mode, setMode] = useState("comment");
  // filter = loại feedback khi hiển thị
  const [filter, setFilter] = useState("all");

  const modes = {
    comment: "Bình luận",
    question: "Đặt câu hỏi",
    note: "Chia sẻ ghi chú",
  };

  const [user] = useContext(MyUserContext);

  // Load material
  useEffect(() => {
    const loadMaterial = async () => {
      try {
        setLoading(true);
        const res = await Apis.get(`${endpoints["materials"]}/${id}`);
        setMaterial(res.data);
      } catch (ex) {
        console.error(ex);
      } finally {
        setLoading(false);
      }
    };
    loadMaterial();
  }, [id]);

  // Load feedbacks
  useEffect(() => {
    const loadFeedbacks = async () => {
      try {
        const res = await Apis.get(endpoints.feedbacksByMaterial(id));
        setFeedbacks(res.data);
      } catch (ex) {
        console.error(ex);
      }
    };
    loadFeedbacks();
  }, [id]);

  // Gửi feedback
  const handleFeedback = async (e) => {
    e.preventDefault();
    if (!content.trim()) return;
    if (!user) {
      alert("Bạn cần đăng nhập để gửi feedback!");
      return;
    }

    try {
      setSubmitting(true);
      let res = await authApis().post(endpoints.feedbacksByMaterial(id), {
        content: content,
        type: mode,
        userId: user.id,
      });

      if (res.data) {
        setFeedbacks([...feedbacks, res.data]);
      } else {
        const reload = await Apis.get(endpoints.feedbacksByMaterial(id));
        setFeedbacks(reload.data);
      }

      setContent("");
    } catch (ex) {
      console.error(ex);
    } finally {
      setSubmitting(false);
    }
  };

  if (loading) return <MySpinner />;
  if (!material) return <p>Không tìm thấy học liệu!</p>;

  // Lọc feedback theo filter
  const filteredFeedbacks =
  filter === "all"
    ? feedbacks
    : feedbacks.filter((f) => f.type?.toLowerCase() === filter.toLowerCase());

  return (
    <div className="container mt-3">
      <Card>
        <Card.Header as="h5">{material.name}</Card.Header>
        <Card.Body>
          <Card.Text>
            <strong>Mô tả:</strong> {material.description}
          </Card.Text>
          <Card.Text>
            <strong>Người tải lên:</strong> {material.uploaderId?.name}
          </Card.Text>
          <Card.Text>
            <strong>Ngày tải lên:</strong>{" "}
            {new Date(material.uploadedAt).toLocaleString()}
          </Card.Text>
          <Card.Text>
            <strong>Ngày cập nhật:</strong>{" "}
            {new Date(material.updatedAt).toLocaleString()}
          </Card.Text>

          <Button
            variant="success"
            as="a"
            href={material.fileUrl}
            target="_blank"
            download
          >
            Tải về
          </Button>
        </Card.Body>
      </Card>

      {/* Feedback Section */}
      <Card className="mt-3">
        <Card.Header>
          Feedback
          <ButtonGroup className="ms-3">
            <Button
              size="sm"
              variant={filter === "all" ? "primary" : "outline-primary"}
              onClick={() => setFilter("all")}
            >
              Tất cả
            </Button>
            <Button
              size="sm"
              variant={filter === "comment" ? "primary" : "outline-primary"}
              onClick={() => setFilter("comment")}
            >
              Bình luận
            </Button>
            <Button
              size="sm"
              variant={filter === "question" ? "primary" : "outline-primary"}
              onClick={() => setFilter("question")}
            >
              Câu hỏi
            </Button>
            <Button
              size="sm"
              variant={filter === "note" ? "primary" : "outline-primary"}
              onClick={() => setFilter("note")}
            >
              Ghi chú
            </Button>
          </ButtonGroup>
        </Card.Header>

        <Card.Body>
          <ListGroup variant="flush">
            {filteredFeedbacks.length === 0 ? (
              <p>Chưa có feedback nào.</p>
            ) : (
              filteredFeedbacks.map((f) => (
                <ListGroup.Item key={f.id}>
                  <strong>
                    {f.userName} ({modes[f.type] || f.type}):
                  </strong>{" "}
                  {f.content}
                  <br />
                  <small className="text-muted">
                    {new Date(f.createdAt).toLocaleString()}
                  </small>
                </ListGroup.Item>
              ))
            )}
          </ListGroup>

          {user ? (
            <Form className="mt-3" onSubmit={handleFeedback}>
              <Dropdown className="mb-2">
                <Dropdown.Toggle variant="secondary" id="dropdown-basic">
                  {modes[mode]}
                </Dropdown.Toggle>
                <Dropdown.Menu>
                  <Dropdown.Item onClick={() => setMode("comment")}>
                    Bình luận
                  </Dropdown.Item>
                  <Dropdown.Item onClick={() => setMode("question")}>
                    Đặt câu hỏi
                  </Dropdown.Item>
                  <Dropdown.Item onClick={() => setMode("note")}>
                    Chia sẻ ghi chú
                  </Dropdown.Item>
                </Dropdown.Menu>
              </Dropdown>

              <Form.Control
                as="textarea"
                rows={2}
                value={content}
                onChange={(e) => setContent(e.target.value)}
                placeholder={`Nhập ${modes[mode]} của bạn...`}
              />
              <Button
                className="mt-2"
                type="submit"
                variant="primary"
                disabled={submitting}
              >
                {submitting ? "Đang gửi..." : `Gửi ${modes[mode]}`}
              </Button>
            </Form>
          ) : (
            <p className="mt-3 text-muted">👉 Hãy đăng nhập để gửi feedback.</p>
          )}
        </Card.Body>
      </Card>
    </div>
  );
};


export default DetailMaterials;