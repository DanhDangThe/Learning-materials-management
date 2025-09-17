import { useEffect, useState } from "react";
import { Form, Button, Container, Alert } from "react-bootstrap";
import { authApis, endpoints } from "../configs/Apis";
import { useNavigate, useParams } from "react-router-dom";
import MySpinner from "../layout/MySpinner";

const AddAndUpdateMaterial = () => {
    const { id } = useParams(); // nếu chỉnh sửa thì có id
    const navigate = useNavigate();

    const [name, setName] = useState("");
    const [description, setDescription] = useState("");
    const [selectedTopic, setSelectedTopic] = useState("");
    const [selectedLevel, setSelectedLevel] = useState("");
    const [file, setFile] = useState(null);

    const [topics, setTopics] = useState([]);
    const [levels, setLevels] = useState([]);
    const [message, setMessage] = useState("");
    const [loading, setLoading] = useState(false);
    const [userId, setUserId] = useState(null);

    // Lấy userId từ profile
    useEffect(() => {
        const loadUser = async () => {
            try {
                const res = await authApis().get(endpoints.profile);
                setUserId(res.data.id);
            } catch (err) {
                console.error("Lỗi khi lấy thông tin user:", err);
            }
        };
        loadUser();
    }, []);

    // Load topics và levels
    useEffect(() => {
        const loadData = async () => {
            try {
                const topicsRes = await authApis().get(endpoints.topics);
                setTopics(topicsRes.data);

                const levelsRes = await authApis().get(endpoints.levels);
                setLevels(levelsRes.data);

                // Nếu chỉnh sửa, load thông tin học liệu
                if (id) {
                    const materialRes = await authApis().get(endpoints.materialById(id));
                    const m = materialRes.data;
                    setName(m.name);
                    setDescription(m.description);
                    setSelectedTopic(m.topic.id);
                    setSelectedLevel(m.level.id);
                }
            } catch (err) {
                console.error("Lỗi khi load data:", err);
            }
        };
        loadData();
    }, [id]);

    const handleSubmit = async (e) => {
        e.preventDefault();
        if (!userId) {
            setMessage("Không thể lấy thông tin user.");
            return;
        }

        const formData = new FormData();
        formData.append("name", name);
        formData.append("description", description);
        formData.append("topicId", selectedTopic);
        formData.append("levelId", selectedLevel);
        formData.append("userId", userId); // gửi userId
        if (file) formData.append("file", file);

        setLoading(true);
        try {
            let res;
            if (id) {
                res = await authApis().put(endpoints.materialById(id), formData, {
                    headers: { "Content-Type": "multipart/form-data" }
                });
                setMessage("Cập nhật học liệu thành công!");
            } else {
                res = await authApis().post(endpoints.materials, formData, {
                    headers: { "Content-Type": "multipart/form-data" }
                });
                setMessage("Thêm học liệu mới thành công!");
            }
            navigate("/materials"); // chuyển về danh sách sau khi lưu
        } catch (err) {
            console.error(err);
            setMessage("Lỗi khi lưu học liệu.");
        } finally {
            setLoading(false);
        }
    };

    return (
        <Container className="mt-4">
            <h3>{id ? "Chỉnh sửa học liệu" : "Thêm học liệu mới"}</h3>
            {message && <Alert variant={message.includes("thành công") ? "success" : "danger"}>{message}</Alert>}
            <Form onSubmit={handleSubmit}>
                <Form.Group className="mb-3">
                    <Form.Label>Tên học liệu</Form.Label>
                    <Form.Control type="text" value={name} onChange={e => setName(e.target.value)} />
                </Form.Group>

                <Form.Group className="mb-3">
                    <Form.Label>Mô tả</Form.Label>
                    <Form.Control as="textarea" rows={3} value={description} onChange={e => setDescription(e.target.value)} />
                </Form.Group>

                <Form.Group className="mb-3">
                    <Form.Label>Topic</Form.Label>
                    <Form.Select value={selectedTopic} onChange={e => setSelectedTopic(e.target.value)}>
                        <option value="">Chọn topic</option>
                        {topics.map(t => <option key={t.id} value={t.id}>{t.name}</option>)}
                    </Form.Select>
                </Form.Group>

                <Form.Group className="mb-3">
                    <Form.Label>Level</Form.Label>
                    <Form.Select value={selectedLevel} onChange={e => setSelectedLevel(e.target.value)}>
                        <option value="">Chọn level</option>
                        {levels.map(l => <option key={l.id} value={l.id}>{l.name}</option>)}
                    </Form.Select>
                </Form.Group>

                <Form.Group className="mb-3">
                    <Form.Label>File đính kèm</Form.Label>
                    <Form.Control type="file" onChange={e => setFile(e.target.files[0])} />
                </Form.Group>

                <Button type="submit" disabled={loading}>{loading ? <MySpinner /> : "Lưu học liệu"}</Button>
            </Form>
        </Container>
    );
};

export default AddAndUpdateMaterial;
