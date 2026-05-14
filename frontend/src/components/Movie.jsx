import {useEffect, useState} from "react";
import axios from "axios";
import {
    Button,
    ButtonGroup,
    Card,
    Container,
    Form,
    Modal,
    Table
} from "react-bootstrap";
import {useForm} from "react-hook-form";

const Movie = () => {
    const [movies, setMovies] = useState([]);
    const [modalAdd, setModalAdd] = useState(false);
    const [modalUpdate, setModalUpdate] = useState(false);
    const [updateId, setUpdateId] = useState(null);
    const [file, setFile] = useState(null);

    const {register, handleSubmit, reset} = useForm();
    const {
        register: registerUpdate,
        handleSubmit: handleSubmitUpdate,
        reset: resetUpdate
    } = useForm();

    const getAllMovies = async () => {
        await axios.get("http://localhost:8080/movie/all")
            .then(res => setMovies(res.data))
            .catch(err => console.log(err));
    }

    useEffect(() => {
        getAllMovies();
    }, []);

    const onSubmit = async (data) => {
        let uploadedFileName = "";

        if (file) {
            const formData = new FormData();
            formData.append("file", file);

            const uploadRes = await axios.post(
                "http://localhost:8080/movie/upload",
                formData
            );

            uploadedFileName = uploadRes.data;
        }

        const movie = {
            title: data.title,
            director: data.director,
            year: data.year,
            posterPath: uploadedFileName
        };

        await axios.post("http://localhost:8080/movie/add", movie);

        getAllMovies();
        setModalAdd(false);
        setFile(null);
        reset();
    }

    const onDelete = async (id) => {
        if (confirm("Movie will be deleted!")) {
            await axios.delete(`http://localhost:8080/movie/delete/${id}`);
            getAllMovies();
        }
    }

    const onUpdate = async (id) => {
        setUpdateId(id);

        const res = await axios.get(
            `http://localhost:8080/movie/get/${id}`
        );

        resetUpdate(res.data);
        setModalUpdate(true);
    }

    const onUpdateSubmit = async (data) => {
        let uploadedFileName = data.posterPath;

        if (file) {
            const formData = new FormData();
            formData.append("file", file);

            const uploadRes = await axios.post(
                "http://localhost:8080/movie/upload",
                formData
            );

            uploadedFileName = uploadRes.data;
        }

        const updatedMovie = {
            ...data,
            posterPath: uploadedFileName
        };

        await axios.put(
            `http://localhost:8080/movie/update/${updateId}`,
            updatedMovie
        );

        getAllMovies();
        setModalUpdate(false);
        setFile(null);
    }

    return (
        <div>
            <Card>
                <Card.Header>Movies</Card.Header>

                <Card.Body>
                    <Container fluid>
                        <ButtonGroup className="float-end mb-3">
                            <Button
                                variant="primary"
                                onClick={() => setModalAdd(true)}
                            >
                                Add Movie
                            </Button>
                        </ButtonGroup>

                        <Table striped bordered hover>
                            <thead>
                            <tr>
                                <th></th>
                                <th>Poster</th>
                                <th>Title</th>
                                <th>Director</th>
                                <th>Year</th>
                                <th>Operations</th>
                            </tr>
                            </thead>

                            <tbody>
                            {movies?.map((movie, index) => (
                                <tr key={movie.id}>
                                    <td>{index + 1}</td>

                                    <td>
                                        {movie.posterPath && (
                                            <img
                                                src={`http://localhost:8080/movie/image/${movie.posterPath}`}
                                                width="80"
                                                height="110"
                                                alt="poster"
                                            />
                                        )}
                                    </td>

                                    <td>{movie.title}</td>
                                    <td>{movie.director}</td>
                                    <td>{movie.year}</td>

                                    <td>
                                        <ButtonGroup className="me-2">
                                            <Button
                                                variant="outline-warning"
                                                onClick={() => onUpdate(movie.id)}
                                            >
                                                Update
                                            </Button>
                                        </ButtonGroup>

                                        <ButtonGroup>
                                            <Button
                                                variant="outline-danger"
                                                onClick={() => onDelete(movie.id)}
                                            >
                                                Delete
                                            </Button>
                                        </ButtonGroup>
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
                    <Modal.Title>Add Movie</Modal.Title>
                </Modal.Header>

                <Modal.Body>
                    <Form onSubmit={handleSubmit(onSubmit)}>
                        <Form.Group className="mb-3">
                            <Form.Label>Title</Form.Label>
                            <Form.Control type="text" {...register("title")} />
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Director</Form.Label>
                            <Form.Control type="text" {...register("director")} />
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Year</Form.Label>
                            <Form.Control type="number" {...register("year")} />
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Poster</Form.Label>
                            <Form.Control
                                type="file"
                                onChange={(e) => setFile(e.target.files[0])}
                            />
                        </Form.Group>

                        <Button variant="primary" type="submit">
                            Save
                        </Button>
                    </Form>
                </Modal.Body>
            </Modal>

            <Modal show={modalUpdate} onHide={() => setModalUpdate(false)}>
                <Modal.Header closeButton>
                    <Modal.Title>Update Movie</Modal.Title>
                </Modal.Header>

                <Modal.Body>
                    <Form onSubmit={handleSubmitUpdate(onUpdateSubmit)}>
                        <Form.Group className="mb-3">
                            <Form.Label>Title</Form.Label>
                            <Form.Control type="text" {...registerUpdate("title")} />
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Director</Form.Label>
                            <Form.Control type="text" {...registerUpdate("director")} />
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Year</Form.Label>
                            <Form.Control type="number" {...registerUpdate("year")} />
                        </Form.Group>

                        <Form.Group className="mb-3">
                            <Form.Label>Poster</Form.Label>
                            <Form.Control
                                type="file"
                                onChange={(e) => setFile(e.target.files[0])}
                            />
                        </Form.Group>

                        <Button variant="warning" type="submit">
                            Update
                        </Button>
                    </Form>
                </Modal.Body>
            </Modal>
        </div>
    );
}

export default Movie;