package br.com.lucas.finances.repository;

import br.com.lucas.finances.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CategoryRepository extends JpaRepository<Category, Long> {
}
