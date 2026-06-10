package com.jtspringproject.JtSpringProject.models;

.jtspringproject.JtSpringProject.models;

import com.jtspringproject.JtSpringProject.models.Cart;
import com.jtspringproject.JtSpringProject.models.CartProductId;
import com.jtspringproject.JtSpringProject.models.Product;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
public class CartProductTest {

    @Mock
    private Cart cart;

    @Mock
    private Product product;

    @InjectMocks
    private CartProduct cartProduct;

    @BeforeEach
    public void setup() {
        cartProduct = new CartProduct();
    }

    @Test
    public void testDefaultConstructor() {
        assertThat(cartProduct).isNotNull();
        assertThat(cartProduct.getId()).isNull();
        assertThat(cartProduct.getCart()).isNull();
        assertThat(cartProduct.getProduct()).isNull();
    }

    @Test
    public void testConstructorWithCartAndProduct() {
        when(cart.getId()).thenReturn(1L);
        when(product.getId()).thenReturn(2L);
        cartProduct = new CartProduct(cart, product);
        assertThat(cartProduct).isNotNull();
        assertThat(cartProduct.getId()).isNotNull();
        assertThat(cartProduct.getCart()).isSameAs(cart);
        assertThat(cartProduct.getProduct()).isSameAs(product);
    }

    @Test
    public void testGetCart() {
        when(cart.getId()).thenReturn(1L);
        cartProduct.setCart(cart);
        assertThat(cartProduct.getCart()).isSameAs(cart);
    }

    @Test
    public void testSetCart() {
        when(cart.getId()).thenReturn(1L);
        cartProduct.setCart(cart);
        assertThat(cartProduct.getCart()).isSameAs(cart);
    }

    @Test
    public void testGetProduct() {
        when(product.getId()).thenReturn(2L);
        cartProduct.setProduct(product);
        assertThat(cartProduct.getProduct()).isSameAs(product);
    }

    @Test
    public void testSetProduct() {
        when(product.getId()).thenReturn(2L);
        cartProduct.setProduct(product);
        assertThat(cartProduct.getProduct()).isSameAs(product);
    }

    @Test
    public void testSetId() {
        CartProductId id = new CartProductId(1L, 2L);
        cartProduct.setId(id);
        assertThat(cartProduct.getId()).isSameAs(id);
    }

    @Test
    public void testGetId() {
        CartProductId id = new CartProductId(1L, 2L);
        cartProduct.setId(id);
        assertThat(cartProduct.getId()).isSameAs(id);
    }

    @Test
    public void testNullCart() {
        assertThrows(NullPointerException.class, () -> new CartProduct(null, product));
    }

    @Test
    public void testNullProduct() {
        assertThrows(NullPointerException.class, () -> new CartProduct(cart, null));
    }
}