import { useEffect, useState, useContext } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Form, Button, Alert } from "react-bootstrap";
import Apis, { authApis, endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";

const AddAndUpdateMaterial = () => {
  const { id } = useParams();
  const nav = useNavigate();
  const [user] = useContext(MyUserContext);   // 👈 user đang login

  const [material, setMaterial] = useState({
    name: "",
    description: "",
    topic: "",
    level: "",
  });
  const [file, setFile] = useState(null); // 👈 file upload
  const [topics, setTopics] = useState([]);
  const [levels, setLevels] = useState([]);
  const [msg, setMsg] = useState(null);

  // Load topics + levels
  useEffect(() => {
    const loadOptions = async () => {
      try {
        let resTopics = await Apis.get(endpoints["topics"]);
        let resLevels = await Apis.get(endpoints["levels"]);
        setTopics(resTopics.data);
        setLevels(resLevels.data);
      } catch (err) {
        console.error(err);
      }
    };
    loadOptions();
  }, []);

  // Load material khi edit
  useEffect(() => {
    const loadMaterial = async () => {
      try {
        if (id) {
          let res = await Apis.get(`${endpoints["materials"]}/${id}`);
          setMaterial({
            name: res.data.name,
            description: res.data.description,
            topic: res.data.topic?.id || "",
            level: res.data.level?.id || "",
          });
        }
      } catch (err) {
        console.error(err);
      }
    };
    loadMaterial();
  }, [id]);

  const handleChange = (e) => {
    setMaterial({ ...material, [e.target.name]: e.target.value });
  };

  const handleFileChange = (e) => {
    setFile(e.target.files[0]);
  };

  const handleSubmit = async (e) => {
    e.preventDefault();

    try {
      let form = new FormData();
      form.append("name", material.name);
      form.append("description", material.description);
      form.append("topic", material.topic);
      form.append("level", material.level);
      form.append("uploader", user.id); // 👈 set uploader hiện tại
      if (file) form.append("file", file);

      if (id) {
        await authApis().put(`${endpoints["materials"]}/${id}`, form, {
          headers: { "Content-Type": "multipart/form-data" },
        });
        setMsg("Cập nhật học liệu thành công!");
      } else {
        await authApis().post(endpoints["materials"], form, {
          headers: { "Content-Type": "multipart/form-data" },
        });
        setMsg("Thêm học liệu thành công!");
      }

      setTimeout(() => nav("/materials"), 1200);
    } catch (err) {
      console.error(err);
      setMsg("Có lỗi xảy ra!");
    }
  };

  return (
    <div className="container mt-4">
      <h2>{id ? "Cập nhật học liệu" : "Thêm học liệu mới"}</h2>

      {msg && <Alert variant="info">{msg}</Alert>}

      <Form onSubmit={handleSubmit}>
        <Form.Group className="mb-3">
          <Form.Label>Tên học liệu</Form.Label>
          <Form.Control
            type="text"
            name="name"
            value={material.name}
            onChange={handleChange}
            required
          />
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Mô tả</Form.Label>
          <Form.Control
            as="textarea"
            rows={3}
            name="description"
            value={material.description}
            onChange={handleChange}
          />
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Chọn file</Form.Label>
          <Form.Control type="file" onChange={handleFileChange} />
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Chủ đề (Topic)</Form.Label>
          <Form.Select
            name="topic"
            value={material.topic}
            onChange={handleChange}
            required
          >
            <option value="">-- Chọn chủ đề --</option>
            {topics.map((t) => (
              <option key={t.id} value={t.id}>
                {t.name}
              </option>
            ))}
          </Form.Select>
        </Form.Group>

        <Form.Group className="mb-3">
          <Form.Label>Trình độ (Level)</Form.Label>
          <Form.Select
            name="level"
            value={material.level}
            onChange={handleChange}
            required
          >
            <option value="">-- Chọn trình độ --</option>
            {levels.map((l) => (
              <option key={l.id} value={l.id}>
                {l.name}
              </option>
            ))}
          </Form.Select>
        </Form.Group>

        <Button type="submit" variant="primary">
          {id ? "Cập nhật" : "Thêm mới"}
        </Button>
      </Form>
    </div>
  );
};

export default AddAndUpdateMaterial;
