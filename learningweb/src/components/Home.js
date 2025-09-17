import { useEffect, useState } from "react";
import { Button, Card, Col, Form, Row } from "react-bootstrap";
import MySpinner from "../layout/MySpinner";
import Apis, { endpoints } from "../configs/Apis";
import { Link, useSearchParams } from "react-router-dom";

const Home = () => {
    const [materials, setMaterials] = useState([]);
    const [loading, setLoading] = useState(false);
    const [page, setPage] = useState(1);
    const [q, setQ] = useState();
    const [params] = useSearchParams();

    const loadMaterials = async () => {
        let url = `${endpoints['materials']}?page=${page}`;

        if (q)
            url = `${url}&kw=${q}`;

        let topId = params.get("topId");
        if (topId)
            url = `${url}&topicId=${topId}`;


        try {
            setLoading(true);
            let res = await Apis.get(url);
            if (res.data.length == 0)
                page = 0;
            else {
                if (page <= 1)
                    setMaterials(res.data);
                else
                    setMaterials([...materials, ...res.data]);
            }

        } catch (ex) {
            console.error(ex);
        } finally {
            setLoading(false);
        }
    }

    useEffect(() => {
        let timer = setTimeout(() => {
            if (page > 0)
                loadMaterials();
        }, 500);
        return () => clearTimeout(timer);
    }, [page, q, params]);

    useEffect(() => {
        setPage(1);
    }, [q, params]);

    const loadMore = () => {
        setPage(page + 1);
    }

    return (
        <>
            <Form>
                <Form.Group className="mb-3 mt-2">
                    <Form.Control value={q} onChange={e => setQ(e.target.value)} type="text" placeholder="Tìm kiếm học liệu....." />
                </Form.Group>
            </Form>

            {loading ? <MySpinner /> : <>
                <Row>
                    {materials.map(m => <Col key={m.id} md={6} xs={12} className="p-1">
                        <Card>
                            
                            <Card.Body>
                                <Card.Title>{m.name}</Card.Title>
                                <Card.Text>
                                    {m.description}
                                </Card.Text>
                                <Link to={`/materials/${m.id}`}>
                                    <Button variant="success">
                                        Chi tiết
                                    </Button>
                                </Link>
                            </Card.Body>
                        </Card>
                    </Col>)}
                </Row>

                <div className="mt-2 mb-2 text-center">
                    <Button variant="primary" onClick={loadMore}>Xem thêm...</Button>
                </div>
            </>}

        </>
    );
}
export default Home;