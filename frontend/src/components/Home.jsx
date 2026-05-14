const Home = () => {
    return (
        <div className="page">
            <section className="hero">
                <h1>Movie Management System</h1>
                <p>
                    A full-stack distributed information system developed with
                    Spring Boot, PostgreSQL, React, Vite and Node.js.
                </p>
            </section>

            <div className="stats">
                <div className="stat-card">
                    <h3>CRUD</h3>
                    <p>Movies, Categories and Classifications</p>
                </div>

                <div className="stat-card">
                    <h3>PDF</h3>
                    <p>Movie report generation</p>
                </div>

                <div className="stat-card">
                    <h3>REST</h3>
                    <p>React frontend connected to Spring Boot API</p>
                </div>
            </div>
        </div>
    )
}

export default Home