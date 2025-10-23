package repository;

import model.Category;
import model.DTO.PagingSearchDTO;

import java.util.List;

public interface CategoryRepository extends Repository<Category> {
    List<Category> findAllPaged(PagingSearchDTO pagingSearchDTO);
}
