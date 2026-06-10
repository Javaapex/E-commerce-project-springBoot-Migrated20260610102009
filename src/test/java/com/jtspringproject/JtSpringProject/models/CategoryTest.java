package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.services.CategoryService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.anyInt;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CategoryTest {

    @Mock
    private CategoryService categoryService;

    @InjectMocks
    private Category category;

    @BeforeEach
    public void setup() {
        category = new Category();
    }

    @Test
    public void testGetId() {
        // Test normal case
        category.setId(1);
        assertEquals(1, category.getId());

        // Test null input
        category.setId(null);
        assertThrows(NullPointerException.class, category::getId);
    }

    @Test
    public void testSetName() {
        // Test normal case
        category.setName("Test Name");
        assertEquals("Test Name", category.getName());

        // Test null input
        category.setName(null);
        assertEquals(null, category.getName());
    }

    @Test
    public void testSetId() {
        // Test normal case
        category.setId(1);
        assertEquals(1, category.getId());

        // Test negative input
        category.setId(-1);
        assertEquals(-1, category.getId());
    }

    @Test
    public void testGetIdWithNullCategory() {
        // Test null category
        Category nullCategory = null;
        assertThrows(NullPointerException.class, nullCategory::getId);
    }
}