package com.jtspringproject.JtSpringProject.controller;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.ui.Model;
import com.jtspringproject.JtSpringProject.models.Category;
import com.jtspringproject.JtSpringProject.models.Product;
import com.jtspringproject.JtSpringProject.models.User;
import com.jtspringproject.JtSpringProject.services.categoryService;
import com.jtspringproject.JtSpringProject.services.productService;
import com.jtspringproject.JtSpringProject.services.userService;


class AdminControllerTest {
        @Test
        public void testIndex() {
            Model model = mock(Model.class);
            String result = adminController.index(model);
            assertEquals("index", result);
        }

        @Test
        public void testIndexWithNullModel() {
            assertThrows(NullPointerException.class, () -> adminController.index(null));
        }

        @Test
        public void testAdminLogin() {
            ModelAndView modelAndView = adminController.adminLogin("true");
            assertEquals("adminlogin", modelAndView.getViewName());
            assertEquals("Invalid username or password. Please try again.", modelAndView.getModel().get("msg"));
        }

        @Test
        public void testAdminLoginWithoutError() {
            ModelAndView modelAndView = adminController.adminLogin(null);
            assertEquals("adminlogin", modelAndView.getViewName());
            assertEquals(null, modelAndView.getModel().get("msg"));
        }

        @Test
        public void testAdminHome() {
            ModelAndView modelAndView = adminController.adminHome();
            assertEquals("adminHome", modelAndView.getViewName());
            assertEquals("admin", modelAndView.getModel().get("admin"));
        }

        @Test
        public void testGetCategories() {
            List<Category> categories = new ArrayList<>();
            Category category = new Category();
            category.setId(1);
            categories.add(category);
            when(categoryService.getCategories()).thenReturn(categories);
            ModelAndView modelAndView = adminController.getCategories();
            assertEquals("categories", modelAndView.getViewName());
            assertEquals(categories, modelAndView.getModel().get("categories"));
        }

        @Test
        public void testAddCategory() {
            String categoryName = "Test Category";
            when(categoryService.addCategory(categoryName)).thenReturn(true);
            String result = adminController.addCategory(categoryName);
            assertEquals("redirect:categories", result);
        }

        @Test
        public void testDeleteCategory() {
            int id = 1;
            when(categoryService.deleteCategory(id)).thenReturn(true);
            String result = adminController.deleteCategory(id);
            assertEquals("redirect:categories", result);
        }

        @Test
        public void testUpdateCategory() {
            int id = 1;
            String categoryname = "Test Category";
            when(categoryService.updateCategory(id, categoryname)).thenReturn(true);
            String result = adminController.updateCategory(id, categoryname);
            assertEquals("redirect:categories", result);
        }

        @Test
        public void testGetProducts() {
            List<Product> products = new ArrayList<>();
            Product product = new Product();
            product.setId(1);
            products.add(product);
            when(productService.getProducts()).thenReturn(products);
            ModelAndView modelAndView = adminController.getProducts();
            assertEquals("products", modelAndView.getViewName());
            assertEquals(products, modelAndView.getModel().get("products"));
        }

        @Test
        public void testGetProductsEmpty() {
            List<Product> products = new ArrayList<>();
            when(productService.getProducts()).thenReturn(products);
            ModelAndView modelAndView = adminController.getProducts();
            assertEquals("products", modelAndView.getViewName());
            assertEquals("No products are available", modelAndView.getModel().get("msg"));
        }

        @Test
        public void testAddProduct() {
            String name = "Test Product";
            int categoryId = 1;
            int price = 10;
            int weight = 1;
            int quantity = 1;
            String description = "Test Description";
            String productImage = "Test Image";
            Product product = adminController.buildProduct(name, categoryId, price, weight, quantity, description, productImage);
            when(productService.addProduct(product)).thenReturn(true);
            String result = adminController.addProduct(name, categoryId, price, weight, quantity, description, productImage);
            assertEquals("redirect:products", result);
        }

        @Test
        public void testUpdateProduct() {
            int id = 1;
            String name = "Test Product";
            int categoryId = 1;
            int price = 10;
            int weight = 1;
            int quantity = 1;
            String description = "Test Description";
            String productImage = "Test Image";
            Product product = adminController.buildProduct(name, categoryId, price, weight, quantity, description, productImage);
            when(productService.updateProduct(id, product)).thenReturn(true);
            String result = adminController.updateProduct(id, name, categoryId, price, weight, quantity, description, productImage);
            assertEquals("redirect:products", result);
        }

        @Test
        public void testRemoveProduct() {
            int id = 1;
            when(productService.deleteProduct(id)).thenReturn(true);
            String result = adminController.removeProduct(id);
            assertEquals("redirect:products", result);
        }

        @Test
        public void testRedirectProductsPost() {
            String result = adminController.redirectProductsPost();
            assertEquals("redirect:categories", result);
        }

        @Test
        public void testGetCustomerDetail() {
            List<User> users = new ArrayList<>();
            User user = new User();
            user.setId(1);
            users.add(user);
            when(userService.getUsers()).thenReturn(users);
            ModelAndView modelAndView = adminController.getCustomerDetail();
            assertEquals("displayCustomers", modelAndView.getViewName());
            assertEquals(users, modelAndView.getModel().get("customers"));
        }

        @Test
        public void testProfileDisplay() {
            String username = "Test User";
            User user = new User();
            user.setId(1);
            user.setUsername(username);
            when(userService.getUserByUsername(username)).thenReturn(user);
            Model model = mock(Model.class);
            String result = adminController.profileDisplay(model);
            assertEquals("updateProfile", result);
            assertEquals(user.getId(), model.asMap().get("userid"));
            assertEquals(user.getUsername(), model.asMap().get("username"));
            assertEquals(user.getEmail(), model.asMap().get("email"));
            assertEquals("", model.asMap().get("password"));
            assertEquals(user.getAddress(), model.asMap().get("address"));
        }

        @Test
        public void testUpdateUserProfile()

}
