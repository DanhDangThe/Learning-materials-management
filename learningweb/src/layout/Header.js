import { useContext, useEffect, useState } from "react";
import { Button, Container, Nav, Navbar, NavDropdown, Spinner, Form } from "react-bootstrap";
import { Link, useNavigate } from "react-router-dom";
import Apis, { endpoints, authApis } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";

const Header = () => {
  const [subjects, setSubjects] = useState([]);
  const [topics, setTopics] = useState({});
  const [loadingSubjects, setLoadingSubjects] = useState(true);
  const [user, dispatch] = useContext(MyUserContext);
  const nav = useNavigate();

  useEffect(() => {
    const loadSubjects = async () => {
      try {
        const api = authApis(); // dùng token nếu có
        const res = await api.get(endpoints.subjects);
        setSubjects(res.data);
      } catch (err) {
        console.error("Error loading subjects:", err);
      } finally {
        setLoadingSubjects(false);
      }
    };
    loadSubjects();
  }, []);

  const loadTopics = async (subjectId) => {
  if (topics[subjectId]) return;
  try {
    const api = authApis();   // 👈 dùng authApis thay vì Apis
    const res = await api.get(endpoints.topicsBySubject(subjectId));
    setTopics(prev => ({ ...prev, [subjectId]: res.data }));
  } catch (err) {
    console.error("Error loading topics:", err);
  }
};


  const logout = () => {
    dispatch({ type: "logout" });
    nav("/login");
  };

  return (
    <Navbar expand="lg" className="bg-body-tertiary mb-3">
      <Container fluid>
        <Navbar.Brand as={Link} to="/">LearningApp</Navbar.Brand>
        <Navbar.Toggle aria-controls="navbarScroll" />
        <Navbar.Collapse id="navbarScroll">
          <Nav className="me-auto my-2 my-lg-0" navbarScroll>
            <Nav.Link as={Link} to="/">Trang chủ</Nav.Link>

            {user && (
              <NavDropdown title="Class" id="navbarClassDropdown">
                <NavDropdown.Item as={Link} to="/class">Gia nhập lớp</NavDropdown.Item>
                <NavDropdown.Item as={Link} to="/myclass">Xem lớp</NavDropdown.Item>
              </NavDropdown>
            )}

            <NavDropdown title="Tài liệu" id="navbarDropdownMaterials">
              {loadingSubjects ? (
                <div className="text-center p-2"><Spinner animation="border" size="sm" /></div>
              ) : (
                subjects.map(subject => (
                  <NavDropdown
                    key={subject.id}
                    title={subject.name}
                    id={`subject-${subject.id}`}
                    drop="end"
                    onMouseEnter={() => loadTopics(subject.id)}
                  >
                    {(topics[subject.id] || []).map(topic => (
                      <NavDropdown.Item key={topic.id} as={Link} to={`/?topId=${topic.id}`}>
                        {topic.name}
                      </NavDropdown.Item>
                    ))}
                  </NavDropdown>
                ))
              )}
            </NavDropdown>

            <Nav.Link as={Link} to="/exams">Thi thử & ôn tập</Nav.Link>
            {user && <Nav.Link as={Link} to="/managerMaterials">Quản lý tài liệu</Nav.Link>}
            {user && <Nav.Link as={Link} to="/results">Lịch sử học tập</Nav.Link>}
          </Nav>

          <Nav className="ms-auto align-items-center">
            {user ? (
              <>
                <span className="nav-link text-success">Chào {user.username}</span>
                <Button variant="danger" size="sm" onClick={logout}>Đăng xuất</Button>
              </>
            ) : (
              <>
                <Nav.Link as={Link} to="/register" className="text-success">Đăng ký</Nav.Link>
                <Nav.Link as={Link} to="/login" className="text-danger">Đăng nhập</Nav.Link>
              </>
            )}
            {user && (
              <Form className="d-flex ms-2">
                <Form.Control
                  type="search"
                  placeholder="Search"
                  className="me-2"
                  aria-label="Search"
                />
                <Button variant="outline-success">Search</Button>
              </Form>
            )}
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
};

export default Header;
