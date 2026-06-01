package com.qutaole.sodirty.service.impl;

import com.qutaole.sodirty.dao.AdminDao;
import com.qutaole.sodirty.model.Admin;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AdminServiceImpl, using a mock AdminDao.
 */
public class AdminServiceImplTest {

    @Mock
    private AdminDao adminDao;

    @InjectMocks
    private AdminServiceImpl adminService;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    // ---- queryAdminById ----

    @Test
    public void testQueryAdminById_returnsAdminFromDao() {
        Admin expected = new Admin();
        expected.setId(1L);
        expected.setAdminName("testadmin");
        when(adminDao.queryAdminById(1L)).thenReturn(expected);

        Admin result = adminService.queryAdminById(1L);

        assertNotNull(result);
        assertEquals(Long.valueOf(1L), result.getId());
        assertEquals("testadmin", result.getAdminName());
        verify(adminDao, times(1)).queryAdminById(1L);
    }

    @Test
    public void testQueryAdminById_returnsNullWhenNotFound() {
        when(adminDao.queryAdminById(999L)).thenReturn(null);

        Admin result = adminService.queryAdminById(999L);

        assertNull(result);
        verify(adminDao, times(1)).queryAdminById(999L);
    }

    @Test
    public void testQueryAdminById_delegatesToDao() {
        adminService.queryAdminById(5L);
        verify(adminDao).queryAdminById(5L);
        verifyNoMoreInteractions(adminDao);
    }

    // ---- queryAdminsByCond ----

    @Test
    public void testQueryAdminsByCond_returnsListFromDao() {
        Admin filter = new Admin();
        filter.setStatus(1);
        List<Admin> expected = Arrays.asList(new Admin(), new Admin());
        when(adminDao.queryAdminsByCond(filter, 1, 10)).thenReturn(expected);

        List<Admin> result = adminService.queryAdminsByCond(filter, 1, 10);

        assertNotNull(result);
        assertEquals(2, result.size());
        verify(adminDao, times(1)).queryAdminsByCond(filter, 1, 10);
    }

    @Test
    public void testQueryAdminsByCond_returnsEmptyListWhenNoneFound() {
        Admin filter = new Admin();
        when(adminDao.queryAdminsByCond(filter, 1, 20)).thenReturn(Collections.<Admin>emptyList());

        List<Admin> result = adminService.queryAdminsByCond(filter, 1, 20);

        assertNotNull(result);
        assertTrue(result.isEmpty());
    }

    @Test
    public void testQueryAdminsByCond_delegatesToDao() {
        Admin filter = new Admin();
        adminService.queryAdminsByCond(filter, 2, 5);
        verify(adminDao).queryAdminsByCond(filter, 2, 5);
        verifyNoMoreInteractions(adminDao);
    }

    @Test
    public void testQueryAdminsByCond_withNullPagination() {
        Admin filter = new Admin();
        when(adminDao.queryAdminsByCond(filter, null, null)).thenReturn(Collections.<Admin>emptyList());

        List<Admin> result = adminService.queryAdminsByCond(filter, null, null);

        assertNotNull(result);
        verify(adminDao).queryAdminsByCond(filter, null, null);
    }

    // ---- createAdmin ----

    @Test
    public void testCreateAdmin_returnsRowsFromDao() {
        Admin admin = new Admin();
        admin.setAdminName("newadmin");
        when(adminDao.insertAdmin(admin)).thenReturn(1);

        int rows = adminService.createAdmin(admin);

        assertEquals(1, rows);
        verify(adminDao, times(1)).insertAdmin(admin);
    }

    @Test
    public void testCreateAdmin_returnsZeroWhenInsertFails() {
        Admin admin = new Admin();
        when(adminDao.insertAdmin(admin)).thenReturn(0);

        int rows = adminService.createAdmin(admin);

        assertEquals(0, rows);
        verify(adminDao).insertAdmin(admin);
    }

    @Test
    public void testCreateAdmin_delegatesToDao() {
        Admin admin = new Admin();
        adminService.createAdmin(admin);
        verify(adminDao).insertAdmin(admin);
        verifyNoMoreInteractions(adminDao);
    }

    // ---- modifyAdmin ----

    @Test
    public void testModifyAdmin_returnsRowsFromDao() {
        Admin admin = new Admin();
        admin.setId(1L);
        admin.setEmail("new@example.com");
        when(adminDao.updateAdmin(admin)).thenReturn(1);

        int rows = adminService.modifyAdmin(admin);

        assertEquals(1, rows);
        verify(adminDao, times(1)).updateAdmin(admin);
    }

    @Test
    public void testModifyAdmin_returnsZeroWhenNotFound() {
        Admin admin = new Admin();
        admin.setId(999L);
        when(adminDao.updateAdmin(admin)).thenReturn(0);

        int rows = adminService.modifyAdmin(admin);

        assertEquals(0, rows);
        verify(adminDao).updateAdmin(admin);
    }

    @Test
    public void testModifyAdmin_delegatesToDao() {
        Admin admin = new Admin();
        adminService.modifyAdmin(admin);
        verify(adminDao).updateAdmin(admin);
        verifyNoMoreInteractions(adminDao);
    }

    // ---- removeAdmin ----

    @Test
    public void testRemoveAdmin_returnsRowsFromDao() {
        when(adminDao.deleteAdminById(1L)).thenReturn(1);

        int rows = adminService.removeAdmin(1L);

        assertEquals(1, rows);
        verify(adminDao, times(1)).deleteAdminById(1L);
    }

    @Test
    public void testRemoveAdmin_returnsZeroWhenNotFound() {
        when(adminDao.deleteAdminById(999L)).thenReturn(0);

        int rows = adminService.removeAdmin(999L);

        assertEquals(0, rows);
        verify(adminDao).deleteAdminById(999L);
    }

    @Test
    public void testRemoveAdmin_delegatesToDao() {
        adminService.removeAdmin(3L);
        verify(adminDao).deleteAdminById(3L);
        verifyNoMoreInteractions(adminDao);
    }

    // ---- exception propagation ----

    @Test(expected = RuntimeException.class)
    public void testQueryAdminById_propagatesRuntimeException() {
        when(adminDao.queryAdminById(anyLong())).thenThrow(new RuntimeException("DB error"));
        adminService.queryAdminById(1L);
    }

    @Test(expected = RuntimeException.class)
    public void testCreateAdmin_propagatesRuntimeException() {
        Admin admin = new Admin();
        when(adminDao.insertAdmin(admin)).thenThrow(new RuntimeException("DB error"));
        adminService.createAdmin(admin);
    }

    @Test(expected = RuntimeException.class)
    public void testModifyAdmin_propagatesRuntimeException() {
        Admin admin = new Admin();
        when(adminDao.updateAdmin(admin)).thenThrow(new RuntimeException("DB error"));
        adminService.modifyAdmin(admin);
    }

    @Test(expected = RuntimeException.class)
    public void testRemoveAdmin_propagatesRuntimeException() {
        when(adminDao.deleteAdminById(anyLong())).thenThrow(new RuntimeException("DB error"));
        adminService.removeAdmin(1L);
    }
}
