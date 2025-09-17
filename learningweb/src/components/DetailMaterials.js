import { useEffect, useState } from "react";
import { useParams, Link } from "react-router-dom";
import Apis, { endpoints } from "../configs/Apis";
import { Card, Button } from "react-bootstrap";
import MySpinner from "../layout/MySpinner";

const DetailMaterials = () => {
    const { id } = useParams(); // Lấy id từ URL
    const [material, setMaterial] = useState(null);
    const [loading, setLoading] = useState(false);

    useEffect(() => {
        const loadMaterial = async () => {
            try {
                setLoading(true);
                const res = await Apis.get(`${endpoints['materials']}/${id}`);
                setMaterial(res.data);
            } catch (ex) {
                console.error(ex);
            } finally {
                setLoading(false);
            }
        }
        loadMaterial();
    }, [id]);

    if (loading) return <MySpinner />;

    if (!material) return <p>Không tìm thấy học liệu!</p>;

    return (
        <div className="container mt-3">
            

            <Card>
                <Card.Header as="h5">{material.name}</Card.Header>
                <Card.Body>
                    <Card.Text><strong>Mô tả:</strong> {material.description}</Card.Text>
                    <Card.Text><strong>Người tải lên:</strong> {material.uploaderId?.name}</Card.Text>
                    <Card.Text>
                        <strong>Ngày tải lên:</strong> {new Date(material.uploadedAt).toLocaleString()}
                    </Card.Text>
                    <Card.Text>
                        <strong>Ngày cập nhật:</strong> {new Date(material.updatedAt).toLocaleString()}
                    </Card.Text>

                    <Button variant="success" as="a" href={material.fileUrl} target="_blank" download>
                        Tải về
                    </Button>
                </Card.Body>
            </Card>
        </div>
    );
}

export default DetailMaterials;
