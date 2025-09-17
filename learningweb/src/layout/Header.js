import { useContext, useEffect, useState } from "react";
import { Button, Container, Form, Nav, Navbar, NavDropdown } from "react-bootstrap";
import Apis, { endpoints } from "../configs/Apis";
import { Link } from "react-router-dom";
import { MyUserContext } from "../configs/MyContexts";

const Header = () => {
    const [subjects, setSubjects] = useState([]);
    const [topics, setTopics] = useState([]);
    const [user, dispatch] = useContext(MyUserContext);

    const loadSubjects = async () => {
        let res = await Apis.get(endpoints['subjects']);
        setSubjects(res.data);

    }
    useEffect(() => {
        loadSubjects();
    }, []);

    const loadTopics = async (subjectId) => {
    if (topics[subjectId]) return;

    let res = await Apis.get(endpoints.topicsBySubject(subjectId));
    setTopics(prev => ({ ...prev, [subjectId]: res.data }));
};
    return (
        <>
            <Navbar expand="lg" className="bg-body-tertiary">
                <Container fluid>
                    <Navbar.Brand href="#">Navbar scroll</Navbar.Brand>
                    <Navbar.Toggle aria-controls="navbarScroll" />
                    <Navbar.Collapse id="navbarScroll">
                        <Nav
                            className="me-auto my-2 my-lg-0"
                            style={{ maxHeight: '100px' }}
                            navbarScroll
                        >
                            <Link className="nav-link" to="/">Home</Link>
                            <Nav.Link href="#action2">Link</Nav.Link>
                            <NavDropdown title="Tài liệu" id="navbarScrollingDropdown">
                                {subjects.map(s => <NavDropdown.Item key={s.id} href="#action3">{s.name}</NavDropdown.Item>)}
                            </NavDropdown>
                            <Nav.Link as={Link} to="/exams">
                                Thi thử & ôn tập
                            </Nav.Link>
                            {user === null?<>
                            <Link className="nav-link text-success" to="/register">Đăng ký</Link>
                            <Link className="nav-link text-danger" to="/login">Đăng nhập</Link>
                        </>:<>
                            <Link className="nav-link text-success" to="/">Chào {user.username}</Link>
                            <Button variant="danger" onClick={() => dispatch({"type": "logout"})}>Đăng xuất</Button>
                        </>}
                
                        </Nav>
                        <Form className="d-flex">
                            <Form.Control
                                type="search"
                                placeholder="Search"
                                className="me-2"
                                aria-label="Search"
                            />
                            <Button variant="outline-success">Search</Button>
                        </Form>
                    </Navbar.Collapse>
                </Container>
            </Navbar>
        </>
    );
}
export default Header;