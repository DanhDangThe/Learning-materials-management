import { useEffect, useState, useContext } from "react";
import { useNavigate, useParams } from "react-router-dom";
import { Form, Button, Alert } from "react-bootstrap";
import Apis, { authApis, endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";

const AddAndUpdateMaterial = () => {
  const { id } = useParams(); 
  const nav = useNavigate();
  const [user] = useContext(MyUserContext);

  const [material, setMaterial] = useState({
    name: "",
    description: "",
    topic: "",
    level: "",
    fileUrl: null, 
  });
  const [file, setFile] = useState(null); 
  const [topics, setTopics] = useState([]);
  const [levels, setLevels] = useState([]);
  const [msg, setMsg] = useState(null);

  useEffect(() => {
    const loadOptions = async () => {
      try {
        const resTopics = await Apis.get(endpoints["topics"]);
        const resLevels = await Apis.get(endpoints["levels"]);
        setTopics(resTopics.data);
        setLevels(resLevels.data);
      } catch (err) {
        console.error(err);
      }
    };
    loadOptions();
  }, []);

  useEffect(() => {
    const loadMaterial = async () => {
      try {
        if (id) {
          const res = await authApis().get(`${endpoints["materials"]}/${id}`);
          setMaterial({
          name: res.data.name || "",
          description: res.data.description || "",
          topic: res.data.topic?.id?.toString() || "",  
          level: res.data.level?.id?.toString() || "",  
          fileUrl: res.data.fileUrl || null,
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
      const form = new FormData();
      form.append("name", material.name);
      form.append("description", material.description);
      form.append("topicId.id", material.topic);
      form.append("levelId.id", material.level);
      if (file) form.append("file", file);

      if (id) {
        await authApis().put(`${endpoints["matesecureMaterialsrial"]}/${id}`, form, {
          headers: { "Content-Type": "multipart/form-data" },
        });
        setMsg("Cập nhật học liệu thành công!");
      } else {
        await authApis().post(endpoints["secureMaterials"], form, {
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
          {material.fileUrl && !file && (
            <div className="mb-2">
              File hiện tại:{" "}
              <a href={material.fileUrl} target="_blank" rel="noreferrer">
                Download
              </a>
            </div>
          )}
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
