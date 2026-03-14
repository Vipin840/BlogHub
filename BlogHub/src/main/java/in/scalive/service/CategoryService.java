package in.scalive.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import in.scalive.dto.CategoryRequestDTO;
import in.scalive.dto.CategoryResponseDTO;
import in.scalive.dto.CategoryUpdateDTO;
import in.scalive.entity.Category;
import in.scalive.exception.GlobalExceptionHandler;
import in.scalive.exception.ResourceAlreadyExistException;
import in.scalive.exception.ResourceNotFoundException;
import in.scalive.repository.CategoryRepository;

@Service
public class CategoryService {

    private final GlobalExceptionHandler globalExceptionHandler;
	
	private CategoryRepository cRepo;

	@Autowired
	public CategoryService(CategoryRepository cRepo, GlobalExceptionHandler globalExceptionHandler) {
		this.cRepo = cRepo;
		this.globalExceptionHandler = globalExceptionHandler;
	}
	
	public CategoryResponseDTO createCategory(CategoryRequestDTO catReq) {
		if(cRepo.existsByCatName(catReq.getCatName())) {
			throw new ResourceAlreadyExistException("This category name is already exist");
		}
		Category category=new Category();
		category.setCatName(catReq.getCatName());
		category.setDescription(catReq.getDescr());
		Category saveCat =cRepo.save(category);
		return new CategoryResponseDTO(saveCat.getId(),saveCat.getCatName(), saveCat.getDescription());
	}
	
	public List<CategoryResponseDTO> getAllCategories(){
		List<Category>catList=cRepo.findAll();
		List<CategoryResponseDTO>catRespList=new ArrayList<>();
		for(Category cat:catList) {
			catRespList.add(new CategoryResponseDTO(cat.getId(),cat.getCatName(), cat.getDescription()));
		}
		return catRespList;
	}
	
	public CategoryResponseDTO getCategoryById(Long id) {
		Category cat=cRepo.findById(id).orElse(null);
		if(cat==null) {
			throw new ResourceNotFoundException("No category present by id:"+id);
		}
		return new CategoryResponseDTO(cat.getId(),cat.getCatName(), cat.getDescription());
	}
	
	public CategoryResponseDTO updateCategory(Long id,CategoryUpdateDTO updDto) {
		Category cat=cRepo.findById(id).orElse(null);
		if(cat==null) {
			throw new ResourceNotFoundException("No category present by id:"+id);
		}
		if(updDto==null || updDto.getCatName()==null && updDto.getDescr()==null) {
			throw new IllegalArgumentException("At least one field must be present ");
		}
		if(updDto.getCatName()!=null) {
			cat.setCatName(updDto.getCatName());
		}
		if(updDto.getDescr()!=null) {
			cat.setDescription(updDto.getDescr());
		}
		
		Category updatedCat =cRepo.save(cat);
		return new CategoryResponseDTO(updatedCat.getId(),updatedCat.getCatName(), updatedCat.getDescription());
	}
	
	public void deleteCategory(Long id) {
		Category cat=cRepo.findById(id).orElse(null);
		if(cat==null) {
			throw new ResourceNotFoundException("No category present by id:"+id);
		}
		
		cRepo.delete(cat);
	}
}
