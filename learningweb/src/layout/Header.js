import { useContext, useEffect, useState } from "react";
import { Button, Container, Form, Nav, Navbar, NavDropdown } from "react-bootstrap";
import Apis, { endpoints, authApis } from "../configs/Apis";
import { Link, useNavigate } from "react-router-dom";
import { MyUserContext } from "../configs/MyContexts";

const Header = () => {
    const [subjects, setSubjects] = useState([]);
    const [user, dispatch] = useContext(MyUserContext);
    const nav = useNavigate();

   const loadSubjects = async () => {
  try {
    const api = authApis(); // tạo axios có token
    let res = await api.get(endpoints.subjects); // ✅ dùng api có Bearer token
    console.log(res.data);
  } catch (err) {
    console.error("Error:", err);
    console.log("Request headers:", err.config.headers);
  }
};
    useEffect(() => {
        loadSubjects();
    }, []);

    const logout = () => {
        dispatch({ type: "logout" });
        nav("/login");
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
                            {user !== null && (
                                <>
                                    <Nav.Link href="/">Home</Nav.Link>
                                    <NavDropdown title="Class" id="navbarClassDropdown">
                                        <NavDropdown.Item as={Link} to="/class">Gia nhập lớp</NavDropdown.Item>
                                        <NavDropdown.Item as={Link} to="/myclass">Xem lớp</NavDropdown.Item>
                                    </NavDropdown>
                                    <NavDropdown title="Tài liệu" id="navbarScrollingDropdown">
                                        {subjects.map(s => <NavDropdown.Item key={s.id} href="#action3">{s.name}</NavDropdown.Item>)}
                                    </NavDropdown>
                                    <Nav.Link href="#" disabled>
                                        Link
                                    </Nav.Link>
                                </>
                            )}
                            {user === null ? (
                                <>
                                    <Link className="nav-link text-success" to="/register">Đăng ký</Link>
                                    <Link className="nav-link text-danger" to="/login">Đăng nhập</Link>
                                </>
                            ) : (
                                <>
                                    <span className="nav-link text-success">Chào {user.username}</span>
                                    <Button variant="danger" onClick={logout}>Đăng xuất</Button>
                                </>
                            )}
                        </Nav>
                        {user !== null && (
                            <Form className="d-flex">
                                <Form.Control
                                    type="search"
                                    placeholder="Search"
                                    className="me-2"
                                    aria-label="Search"
                                />
                                <Button variant="outline-success">Search</Button>
                            </Form>
                        )}
                    </Navbar.Collapse>
                </Container>
            </Navbar>
        </>
    );
}
export default Header;