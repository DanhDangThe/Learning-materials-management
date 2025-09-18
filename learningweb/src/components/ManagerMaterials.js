import { useContext, useEffect, useState } from "react";
import { Button, Card, Col, Form, Row } from "react-bootstrap";
import { Link, useSearchParams } from "react-router-dom";
import { authApis, endpoints } from "../configs/Apis";
import { MyUserContext } from "../configs/MyContexts";
import MySpinner from "../layout/MySpinner";

const ManagerMaterials = () => {
    const [user] = useContext(MyUserContext);
    const [materials, setMaterials] = useState([]);
    const [loading, setLoading] = useState(false);
    const [page, setPage] = useState(1);
    const [q, setQ] = useState("");

    const loadMaterials = async () => {
        if (!user) return;
        setLoading(true);
        try {
            let url = `${endpoints.materials}?uploaderId=${user.id}&page=${page}`;
            if (q) url += `&kw=${q}`;

            const res = await authApis().get(url);

            if (res.data.length === 0) {
                setPage(0);
            } else {
                if (page === 1) setMaterials(res.data);
                else setMaterials(prev => [...prev, ...res.data]);
            }
        } catch (err) {
            console.error("Không tải được tài liệu:", err);
        } finally {
            setLoading(false);
        }
    };

    useEffect(() => {
        setPage(1);
    }, [user, q]);

    useEffect(() => {
        if (user && page > 0) loadMaterials();
    }, [user, page, q]);

    const loadMore = () => setPage(prev => prev + 1);

    if (!user) {
        return <p>Bạn cần đăng nhập để xem tài liệu của mình.</p>;
    }

    return (
        <>
            <div className="mb-3 text-end">
                <Link to="/addAndUpdateMaterial">
                    <Button variant="primary">
                        Thêm học liệu mới
                    </Button>
                </Link>
            </div>

            <Form>
                <Form.Group className="mb-3 mt-2">
                    <Form.Control
                        type="text"
                        placeholder="Tìm kiếm tài liệu của bạn..."
                        value={q}
                        onChange={e => setQ(e.target.value)}
                    />
                </Form.Group>
            </Form>

            {loading ? (
                <MySpinner />
            ) : (
                <>
                    <Row>
                        {materials.map(m => (
                            <Col key={m.id} md={6} xs={12} className="p-1">
                                <Card>
                                    <Card.Body>
                                        <Card.Title>{m.name}</Card.Title>
                                        <Card.Text>{m.description}</Card.Text>
                                        <Link to={`/materials/${m.id}`}>
                                            <Button variant="success" className="me-2">Chi tiết</Button>
                                        </Link>
                                        <Link to={`/materials/edit/${m.id}`}>
                                            <Button variant="primary">Chỉnh sửa</Button>
                                        </Link>
                                    </Card.Body>
                                </Card>
                            </Col>
                        ))}
                    </Row>

                    {materials.length > 0 && (
                        <div className="mt-2 mb-2 text-center">
                            <Button variant="secondary" onClick={loadMore}>Xem thêm...</Button>
                        </div>
                    )}
                </>
            )}
        </>
    );
};

export default ManagerMaterials;
