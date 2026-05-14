import {useState, useEffect} from "react";
import axios from "axios";
import {
    Card,
    Container,
    Table,
    Button,
    ButtonGroup,
    Modal,
    Form
} from "react-bootstrap";

const Classification = () => {
    const [classifications, setClassifications] = useState([]);
    const [movies, setMovies] = useState([]);
    const [categories, setCategories] = useState([]);
    const [modalAdd, setModalAdd] = useState(false);

    const [classification, setClassification] = useState({
        movieId: "",
        categoryId: ""
    });

    const getAllClassifications = async () => {
        await axios.get("http://localhost:8080/classification/all")
            .then(res => setClassifications(res.data))
            .catch(err => console.log(err));
    };

    useEffect(() => {
        getAllClassifications();

        axios.get("http://localhost:8080/movie/all")
            .then(res => setMovies(res.data))
            .catch(err => console.log(err));

        axios.get("http://localhost:8080/category/all")
            .then(res => setCategories(res.data))
            .catch(err => console.log(err));
    }, []);

    const addClassification = async () => {
        if (!classification.movieId || !classification.categoryId) {
            alert("Please select movie and category");
            return;
        }

        const body = {
            classificationDate: new Date().toISOString(),
            category: {
                id: classification.categoryId
            },
            movie: {
                id: classification.movieId
            }
        };

        await axios.post(
            "http://localhost:8080/classification/add",
            body
        )
            .then(() => {
                getAllClassifications();
                setModalAdd(false);
                setClassification({
                    movieId: "",
                    categoryId: ""
                });
            })
            .catch(err => console.log(err));
    }

    return (
        <div>
            <Card>
                <Card.Header>Classifications</Card.Header>

                <Card.Body>
                    <Container fluid>
                        <ButtonGroup className="float-end mb-3">
                            <Button
                                variant="primary"
                                onClick={() => setModalAdd(true)}
                            >
                                Add Classification
                            </Button>
                        </ButtonGroup>

                        <Table striped bordered hover>
                            <thead>
                            <tr>
                                <th></th>
                                <th>Movie</th>
                                <th>Category</th>
                                <th>Date</th>
                            </tr>
                            </thead>

                            <tbody>
                            {classifications?.map((item, index) => (
                                <tr key={item.id}>
                                    <td>{index + 1}</td>
                                    <td>{item.movieDTO?.title}</td>
                                    <td>{item.categoryDTO?.name}</td>
                                    <td>
                                        {item.classificationDate
                                            ? new Date(item.classificationDate).toLocaleDateString("tr-TR")
                                            : ""}
                                    </td>
                                </tr>
                            ))}
                            </tbody>
                        </Table>
                    </Container>
                </Card.Body>
            </Card>

            <Modal show={modalAdd} onHide={() => setModalAdd(false)}>
                <Modal.Header closeButton>
                    <Modal.Title>Add Classification</Modal.Title>
                </Modal.Header>

                <Modal.Body>
                    <Form>
                        <Form.Group className="mb-3">
                            <Form.Label>Movie</Form.Label>
                            <Form.Select
                                value={classification.movieId}
                                onChange={(e) =>
                                    setClassification({
                                        ...classification,
                                        movieId: e.target.value
                                    })
                                }
                            >
                                <option value="">Select Movie</option>

                                {movies.map(movie => (
                                    <option key={movie.id} value={movie.id}>
                                        {movie.title}
                                    </option>
                                ))}
                            </Form.Select>
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Category</Form.Label>
                            <Form.Select
                                value={classification.categoryId}
                                onChange={(e) =>
                                    setClassification({
                                        ...classification,
                                        categoryId: e.target.value
                                    })
                                }
                            >
                                <option value="">Select Category</option>

                                {categories.map(category => (
                                    <option key={category.id} value={category.id}>
                                        {category.name}
                                    </option>
                                ))}
                            </Form.Select>
                        </Form.Group>

                        <Button variant="primary" onClick={addClassification}>
                            Save
                        </Button>
                    </Form>
                </Modal.Body>
            </Modal>
        </div>
    );
}

export default Classification;