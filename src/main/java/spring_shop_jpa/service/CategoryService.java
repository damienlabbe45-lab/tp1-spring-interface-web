package spring_shop_jpa.service;

import org.springframework.data.domain.Page;
import org.springframework.stereotype.Service;
import spring_shop_jpa.dao.CategoryRepository;
import spring_shop_jpa.entities.Category;
import utils.PaginatorApp;

import java.util.List;

@Service
public class CategoryService {

    private final CategoryRepository categoryRepository;

    public CategoryService(CategoryRepository categoryRepository) {
        this.categoryRepository = categoryRepository;
    }

    public List<Category> getAllCategoriesAsc() {
        return categoryRepository.readAllByOrderByNameAsc();
    }

    public Page<Category> getCategoriesByPage(int page, int size) {
        PaginatorApp paginator = new PaginatorApp(page, 0, size);
        return paginator.navigate(pageable -> categoryRepository.findAll(pageable), page);
    }

    public void addCategory(String name) {
        categoryRepository.insertCategory(name);
    }

    public void updateCategory(long id, String name) {
        categoryRepository.UpdateCategoryById(id, name);
    }

    public void deleteCategory(long id) {
        categoryRepository.deleteById(id);
    }
}
