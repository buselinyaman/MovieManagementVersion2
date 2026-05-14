import {Card, Button} from "react-bootstrap";

const Pdf = () => {
    return (
        <div className="pdf-page">
            <Card className="pdf-card">
                <Card.Body>
                    <h1>PDF Reports</h1>

                    <p>
                        Download movie management reports as PDF files.
                    </p>

                    <div style={{
                        display: "flex",
                        gap: "15px",
                        justifyContent: "center",
                        flexWrap: "wrap"
                    }}>
                        <Button
                            variant="primary"
                            size="lg"
                            href="http://localhost:8080/report/all"
                            target="_blank"
                        >
                            Download Full Report
                        </Button>

                        <Button
                            variant="outline-primary"
                            size="lg"
                            href="http://localhost:8080/movie/pdf"
                            target="_blank"
                        >
                            Movie Report
                        </Button>

                        <Button
                            variant="outline-success"
                            size="lg"
                            href="http://localhost:8080/category/pdf"
                            target="_blank"
                        >
                            Category Report
                        </Button>

                        <Button
                            variant="outline-dark"
                            size="lg"
                            href="http://localhost:8080/classification/pdf"
                            target="_blank"
                        >
                            Classification Report
                        </Button>
                    </div>
                </Card.Body>
            </Card>
        </div>
    )
}

export default Pdf