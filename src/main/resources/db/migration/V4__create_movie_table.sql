CREATE TABLE tb_movie (
    id BIGSERIAL PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    description TEXT NOT NULL,
    release_date DATE NOT NULL,
    rating INTEGER NOT NULL,
    created_at TIMESTAMP WITHOUT TIME ZONE,
    updated_at TIMESTAMP WITHOUT TIME ZONE
);

CREATE TABLE tb_movie_category (
    movie_id BIGINT NOT NULL,
    category_id BIGINT NOT NULL,
    PRIMARY KEY (movie_id, category_id),
    CONSTRAINT fk_movie_category_movie FOREIGN KEY (movie_id) REFERENCES tb_movie (id),
    CONSTRAINT fk_movie_category_category FOREIGN KEY (category_id) REFERENCES tb_category (id)
);

CREATE TABLE tb_movie_streaming (
    movie_id BIGINT NOT NULL,
    streaming_id BIGINT NOT NULL,
    PRIMARY KEY (movie_id, streaming_id),
    CONSTRAINT fk_movie_streaming_movie FOREIGN KEY (movie_id) REFERENCES tb_movie (id),
    CONSTRAINT fk_movie_streaming_streaming FOREIGN KEY (streaming_id) REFERENCES tb_streaming (id)
);