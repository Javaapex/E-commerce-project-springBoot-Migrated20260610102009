package com.jtspringproject.JtSpringProject.dao;

.jtspringproject.JtSpringProject.dao;

import com.jtspringproject.JtSpringProject.models.Cart;
import org.hibernate.SessionFactory;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class cartDaoTest {

    @Mock
    private SessionFactory sessionFactory;

    @InjectMocks
    private cartDao cartDao;

    @BeforeEach
    void setup() {
        when(sessionFactory.getCurrentSession()).thenReturn(mock(org.hibernate.Session.class));
    }

    @Test
    void testAddCart() {
        // Test happy path
        Cart cart = new Cart();
        when(sessionFactory.getCurrentSession().save(any(Cart.class))).thenReturn(cart);
        Cart result = cartDao.addCart(cart);
        assertEquals(cart, result);

        // Test null input
        assertThrows(NullPointerException.class, () -> cartDao.addCart(null));

        // Test edge case: empty cart
        Cart emptyCart = new Cart();
        emptyCart.setCartId(0);
        when(sessionFactory.getCurrentSession().save(any(Cart.class))).thenReturn(emptyCart);
        Cart resultEmpty = cartDao.addCart(emptyCart);
        assertEquals(emptyCart, resultEmpty);
    }

    @Test
    void testGetCarts() {
        // Test happy path
        when(sessionFactory.getCurrentSession().createQuery(anyString(), any(Class.class)).list()).thenReturn(List.of(new Cart()));
        List<Cart> result = cartDao.getCarts();
        assertNotNull(result);
        assertEquals(1, result.size());

        // Test empty result
        when(sessionFactory.getCurrentSession().createQuery(anyString(), any(Class.class)).list()).thenReturn(List.of());
        List<Cart> resultEmpty = cartDao.getCarts();
        assertNotNull(resultEmpty);
        assertEquals(0, resultEmpty.size());

        // Test null input
        assertThrows(NullPointerException.class, () -> cartDao.getCarts());
    }

    @Test
    void testUpdateCart() {
        // Test happy path
        Cart cart = new Cart();
        cart.setCartId(1);
        cartDao.updateCart(cart);
        verify(sessionFactory.getCurrentSession(), times(1)).update(cart);

        // Test null input
        assertThrows(NullPointerException.class, () -> cartDao.updateCart(null));

        // Test edge case: empty cart
        Cart emptyCart = new Cart();
        emptyCart.setCartId(0);
        cartDao.updateCart(emptyCart);
        verify(sessionFactory.getCurrentSession(), times(1)).update(emptyCart);
    }

    @Test
    void testDeleteCart() {
        // Test happy path
        Cart cart = new Cart();
        cart.setCartId(1);
        cartDao.deleteCart(cart);
        verify(sessionFactory.getCurrentSession(), times(1)).delete(cart);

        // Test null input
        assertThrows(NullPointerException.class, () -> cartDao.deleteCart(null));

        // Test edge case: empty cart
        Cart emptyCart = new Cart();
        emptyCart.setCartId(0);
        cartDao.deleteCart(emptyCart);
        verify(sessionFactory.getCurrentSession(), times(1)).delete(emptyCart);
    }
}