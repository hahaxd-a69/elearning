package co.istad.haha.elearning.features.category;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {
    boolean existsByName(String name);
    Optional<Category> findByIdAndIsDeletedFalse(Integer id);
    Page<Category> findAllByIsDeletedFalse(Pageable pageable);
}