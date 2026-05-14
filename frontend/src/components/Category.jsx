import {useState, useEffect} from "react";
import axios from "axios";
import {Form, Modal, Card, Container, Button, ButtonGroup, Table} from "react-bootstrap";
import {useForm} from "react-hook-form";

const Category = () => {
    const [categories, setCategories] = useState([]);
    const [modalAdd, setModalAdd] = useState(false);
    const {register, resetField, handleSubmit, formState: {errors}} = useForm();
    const [category, setCategory] = useState({id: 0, name: ''});
    const [modalUpdate, setModalUpdate] = useState(false);
    const {handleSubmit: handleUpdate} = useForm();

    const fetchCategories = async () => {
        await axios.get("http://localhost:8080/category/all")
            .then((res) => setCategories(res.data))
            .catch((err) => console.log(err));
    }

    useEffect(() => {
        fetchCategories();
    }, []);

    const addCategory = async (data) => {
        await axios.post("http://localhost:8080/category/add", data)
            .then(() => {
                resetField("name");
                setModalAdd(false);
                fetchCategories();
            })
            .catch((err) => console.log(err));
    }

    const onDelete = (cid) => {
        let conf = confirm('Category ' + cid + ' will be deleted!');
        if (conf === true) {
            axios.delete("http://localhost:8080/category/delete/" + cid)
                .then(() => fetchCategories())
                .catch((err) => console.log(err));
        }
    }

    const onUpdate = async (cid) => {
        await axios.get("http://localhost:8080/category/get/" + cid)
            .then((res) => setCategory(res.data))
            .catch((err) => console.log(err));
        setModalUpdate(true);
    };

    const onUpdateSet = async () => {
        await axios.put("http://localhost:8080/category/update/" + category.id, category)
            .then(() => fetchCategories())
            .catch((err) => console.log(err));
        setModalUpdate(false);
    };

    return (
        <div>
            <Modal show={modalAdd} onHide={() => setModalAdd(false)}>
                <Modal.Header closeButton>ADD CATEGORY</Modal.Header>
                <Card>
                    <Card.Body>
                        <Form onSubmit={handleSubmit(addCategory)}>
                            <Form.Group className="mb-3" controlId="name">
                                <Form.Control
                                    type='text'
                                    placeholder='Category Name'
                                    {...register("name", {required: true})}
                                />
                                {errors.name && <p style={{color: 'red'}}>Name is required</p>}
                            </Form.Group>
                            <Button variant="primary" type="submit">
                                Add
                            </Button>
                        </Form>
                    </Card.Body>
                </Card>
            </Modal>

            <Modal show={modalUpdate} onHide={() => setModalUpdate(false)}>
                <Modal.Header closeButton>UPDATE CATEGORY</Modal.Header>
                <Card>
                    <Card.Body>
                        <Form onSubmit={handleUpdate(onUpdateSet)}>
                            <Form.Group className="mb-3">
                                <Form.Control type="text" value={category.id} disabled/>
                            </Form.Group>

                            <Form.Group className="mb-3">
                                <Form.Control
                                    type="text"
                                    placeholder="Name"
                                    value={category.name}
                                    onChange={(e) =>
                                        setCategory({...category, name: e.target.value})}
                                />
                            </Form.Group>

                            <Button variant="primary" type="submit">
                                Update
                            </Button>
                        </Form>
                    </Card.Body>
                </Card>
            </Modal>

            <Card>
                <Card.Header>Categories</Card.Header>

                <Card.Body>
                    <Container fluid>
                        <ButtonGroup className="float-end mb-3">
                            <Button variant="primary" onClick={() => setModalAdd(true)}>
                                Add Category
                            </Button>
                        </ButtonGroup>

                        <Table striped bordered hover>
                            <thead>
                            <tr>
                                <th></th>
                                <th>Name</th>
                                <th>Operations</th>
                            </tr>
                            </thead>

                            <tbody>
                            {categories?.map((category,index) => (
                                <tr key={category.id}>
                                    <td>{index + 1}</td>
                                    <td>{category.name}</td>
                                    <td>
                                        <ButtonGroup className="me-2">
                                            <Button
                                                variant="outline-warning"
                                                onClick={() => onUpdate(category.id)}
                                            >
                                                Update
                                            </Button>
                                        </ButtonGroup>

                                        <ButtonGroup>
                                            <Button
                                                variant="outline-danger"
                                                onClick={() => onDelete(category.id)}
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
        </div>
    );
}

export default Category;