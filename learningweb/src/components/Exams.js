import { useEffect, useState } from "react";
import { Button, Card, Col, Row } from "react-bootstrap";
import Apis, { endpoints } from "../configs/Apis";
import MySpinner from "../layout/MySpinner";
import { Link } from "react-router-dom";
const Exams = () => {

    const [exams, setExams] = useState([]);
    const [loading, setLoading] = useState(false);
    const loadExams = async () => {
        try {
            setLoading(true);
            let res = await Apis.get(endpoints['exams']);
            setExams(res.data);
        } catch (ex) {
            console.error(ex);
        } finally {
            setLoading(false);
        }
    }

    useEffect(() => {
        loadExams();
    }, []);
    return (
        <>
            {loading ? <MySpinner /> :
                <Row>
                    {exams.map(exam =>
                        <Col key={exam.id} md={6} xs={12} className="p-1">
                            <Card>
                                <Card.Header as="h5">{exam.name}</Card.Header>
                                <Card.Body>
                                    <Card.Title>{exam.name}</Card.Title>
                                    <Card.Text>{exam.description}</Card.Text>
                                    <Link to={`/exams/${exam.id}`}>
                                        <Button variant="primary">Làm bài</Button>
                                    </Link>
                                </Card.Body>
                            </Card>
                        </Col>
                    )}
                </Row>
            }
        </>
    );
}
export default Exams;