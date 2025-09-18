import { useContext, useEffect, useState } from "react";
import { Button, Container, Nav, Navbar, NavDropdown, Spinner } from "react-bootstrap";
import { Link } from "react-router-dom";
import Apis, { endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";

const Header = () => {
  const [subjects, setSubjects] = useState([]);
  const [topics, setTopics] = useState({});
  const [loadingSubjects, setLoadingSubjects] = useState(true);
  const [user, dispatch] = useContext(MyUserContext);

  useEffect(() => {
    const loadSubjects = async () => {
      try {
        const res = await Apis.get(endpoints['subjects']);
        setSubjects(res.data);
      } catch (err) {
        console.error("Lỗi khi load subjects:", err);
      } finally {
        setLoadingSubjects(false);
      }
    };
    loadSubjects();
  }, []);

  const loadTopics = async (subjectId) => {
    if (topics[subjectId]) return;
    try {
      const res = await Apis.get(endpoints.topicsBySubject(subjectId));
      setTopics(prev => ({ ...prev, [subjectId]: res.data }));
    } catch (err) {
      console.error("Lỗi khi load topics:", err);
    }
  };

  return (
    <Navbar expand="lg" className="bg-body-tertiary mb-3">
      <Container fluid>
        <Navbar.Brand as={Link} to="/">LearningApp</Navbar.Brand>
        <Navbar.Toggle aria-controls="navbarScroll" />
        <Navbar.Collapse id="navbarScroll">
          <Nav className="me-auto my-2 my-lg-0" navbarScroll>
            <Nav.Link as={Link} to="/">Trang chủ</Nav.Link>

            <NavDropdown title="Tài liệu" id="navbarDropdownMaterials">
  {loadingSubjects ? (
    <div className="text-center p-2">
      <Spinner animation="border" size="sm" />
    </div>
  ) : (
    subjects.map(subject => (
      <NavDropdown key={subject.id} title={subject.name} id={`subject-${subject.id}`} drop="end"            
        onMouseEnter={() => loadTopics(subject.id)}
      >
        {(topics[subject.id] || []).map(topic => (
          <NavDropdown.Item key={topic.id} as={Link}to={`/?topId=${topic.id}`}>
            {topic.name}
          </NavDropdown.Item>
        ))}
      </NavDropdown>
    ))
  )}
</NavDropdown>

            <Nav.Link as={Link} to="/exams">Thi thử & ôn tập</Nav.Link>
            {user && <Nav.Link as={Link} to="/managerMaterials">Quản lý tài liệu</Nav.Link>}
            {user && <Nav.Link as={Link} to="/resuilts">Lịch sử học tập</Nav.Link>}
          </Nav>

          <Nav className="ms-auto">
            {user ? (
              <>
                <Nav.Link disabled>Chào {user.username}</Nav.Link>
                <Button variant="outline-danger" size="sm" onClick={() => dispatch({ type: "logout" })}>
                  Đăng xuất
                </Button>
              </>
            ) : (
              <>
                <Nav.Link as={Link} to="/register" className="text-success">Đăng ký</Nav.Link>
                <Nav.Link as={Link} to="/login" className="text-danger">Đăng nhập</Nav.Link>
              </>
            )}
          </Nav>
        </Navbar.Collapse>
      </Container>
    </Navbar>
  );
};

export default Header;
