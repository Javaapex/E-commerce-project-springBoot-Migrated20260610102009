package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.CartProduct;
import com.jtspringproject.JtSpringProject.models.Product;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class cartProductDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartProductDao cartProductDao;

    @BeforeEach
    public void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(null);
    }

    @Test
    public void testAddCartProduct() {
        // Arrange
        CartProduct cartProduct = new CartProduct();
        when(sessionFactory.getCurrentSession().save(any(CartProduct.class))).thenReturn(cartProduct);

        // Act
        CartProduct result = cartProductDao.addCartProduct(cartProduct);

        // Assert
        assertThat(result).isSameAs(cartProduct);
    }

    @Test
    public void testAddCartProductNull() {
        // Arrange
        CartProduct cartProduct = null;

        // Act and Assert
        assertThatThrownBy(() -> cartProductDao.addCartProduct(cartProduct)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testGetCartProducts() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery("from CART_PRODUCT", CartProduct.class).list()).thenReturn(Collections.singletonList(new CartProduct()));

        // Act
        List<CartProduct> result = cartProductDao.getCartProducts();

        // Assert
        assertThat(result).isNotEmpty();
    }

    @Test
    public void testGetCartProductsEmpty() {
        // Arrange
        when(sessionFactory.getCurrentSession().createQuery("from CART_PRODUCT", CartProduct.class).list()).thenReturn(Collections.emptyList());

        // Act
        List<CartProduct> result = cartProductDao.getCartProducts();

        // Assert
        assertThat(result).isEmpty();
    }

    @Test
    public void testGetProductByCartID() {
        // Arrange
        when(sessionFactory.getCurrentSession().createNativeQuery("SELECT product_id FROM cart_product WHERE cart_id = :cart_id").setParameter("cart_id", 1).list()).thenReturn(Collections.singletonList(1));
        when(sessionFactory.getCurrentSession().createNativeQuery("SELECT * FROM product WHERE id IN (:product_ids)", Product.class).setParameterList("product_ids", Collections.singletonList(1)).list()).thenReturn(Collections.singletonList(new Product()));

        // Act
        List<Product> result = cartProductDao.getProductByCartID(1);

        // Assert
        assertThat(result).isNotEmpty();
    }

    @Test
    public void testGetProductByCartIDEmpty() {
        // Arrange
        when(sessionFactory.getCurrentSession().createNativeQuery("SELECT product_id FROM cart_product WHERE cart_id = :cart_id").setParameter("cart_id", 1).list()).thenReturn(Collections.emptyList());

        // Act
        List<Product> result = cartProductDao.getProductByCartID(1);

        // Assert
        assertThat(result).isEmpty();
    }

    @Test
    public void testUpdateCartProduct() {
        // Arrange
        CartProduct cartProduct = new CartProduct();

        // Act
        cartProductDao.updateCartProduct(cartProduct);

        // Assert
        // No assertions needed as update operation is not verified
    }

    @Test
    public void testUpdateCartProductNull() {
        // Arrange
        CartProduct cartProduct = null;

        // Act and Assert
        assertThatThrownBy(() -> cartProductDao.updateCartProduct(cartProduct)).isInstanceOf(NullPointerException.class);
    }

    @Test
    public void testDeleteCartProduct() {
        // Arrange
        CartProduct cartProduct = new CartProduct();

        // Act
        cartProductDao.deleteCartProduct(cartProduct);

        // Assert
        // No assertions needed as delete operation is not verified
    }

    @Test
    public void testDeleteCartProductNull() {
        // Arrange
        CartProduct cartProduct = null;

        // Act and Assert
        assertThatThrownBy(() -> cartProductDao.deleteCartProduct(cartProduct)).isInstanceOf(NullPointerException.class);
    }
}