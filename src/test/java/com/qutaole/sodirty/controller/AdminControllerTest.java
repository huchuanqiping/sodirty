package com.qutaole.sodirty.controller;

import com.qutaole.sodirty.model.Admin;
import com.qutaole.sodirty.service.AdminService;
import org.junit.Before;
import org.junit.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AdminController.
 * AdminService is mocked; tests verify HTTP response structure (code/msg/data keys).
 */
public class AdminControllerTest {

    @Mock
    private AdminService adminService;

    @InjectMocks
    private AdminController adminController;

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
    }

    // ---- queryById ----

    @Test
    public void testQueryById_success() {
        Admin admin = new Admin();
        admin.setId(1L);
        admin.setAdminName("testadmin");
        when(adminService.queryAdminById(1L)).thenReturn(admin);

        Map<String, Object> result = adminController.queryById(1L);

        assertEquals(200, result.get("code"));
        assertEquals("查询成功", result.get("msg"));
        assertSame(admin, result.get("admin"));
    }

    @Test
    public void testQueryById_adminNotFound_returnsNullAdmin() {
        when(adminService.queryAdminById(999L)).thenReturn(null);

        Map<String, Object> result = adminController.queryById(999L);

        assertEquals(200, result.get("code"));
        assertEquals("查询成功", result.get("msg"));
        assertNull(result.get("admin"));
    }

    @Test
    public void testQueryById_serviceThrowsException_returns500() {
        when(adminService.queryAdminById(anyLong())).thenThrow(new RuntimeException("DB error"));

        Map<String, Object> result = adminController.queryById(1L);

        assertEquals(500, result.get("code"));
        assertEquals("查询失败", result.get("msg"));
        assertFalse(result.containsKey("admin"));
    }

    @Test
    public void testQueryById_responseAlwaysContainsCodeAndMsg() {
        when(adminService.queryAdminById(1L)).thenReturn(new Admin());

        Map<String, Object> result = adminController.queryById(1L);

        assertTrue(result.containsKey("code"));
        assertTrue(result.containsKey("msg"));
    }

    // ---- queryAllAdmins ----

    @Test
    public void testQueryAllAdmins_success() {
        Admin filter = new Admin();
        filter.setStatus(1);
        List<Admin> admins = Arrays.asList(new Admin(), new Admin());
        when(adminService.queryAdminsByCond(any(Admin.class), eq(1), eq(10))).thenReturn(admins);

        Map<String, Object> result = adminController.queryAllAdmins(filter, 1, 10);

        assertEquals(200, result.get("code"));
        assertEquals("查询成功", result.get("msg"));
        assertSame(admins, result.get("admins"));
    }

    @Test
    public void testQueryAllAdmins_emptyList() {
        Admin filter = new Admin();
        when(adminService.queryAdminsByCond(any(Admin.class), eq(1), eq(20)))
                .thenReturn(Collections.<Admin>emptyList());

        Map<String, Object> result = adminController.queryAllAdmins(filter, 1, 20);

        assertEquals(200, result.get("code"));
        List<?> returnedAdmins = (List<?>) result.get("admins");
        assertNotNull(returnedAdmins);
        assertTrue(returnedAdmins.isEmpty());
    }

    @Test
    public void testQueryAllAdmins_serviceThrowsException_returns500() {
        Admin filter = new Admin();
        when(adminService.queryAdminsByCond(any(Admin.class), anyInt(), anyInt()))
                .thenThrow(new RuntimeException("DB error"));

        Map<String, Object> result = adminController.queryAllAdmins(filter, 1, 10);

        assertEquals(500, result.get("code"));
        assertEquals("查询失败", result.get("msg"));
        assertFalse(result.containsKey("admins"));
    }

    @Test
    public void testQueryAllAdmins_nullPagination() {
        Admin filter = new Admin();
        when(adminService.queryAdminsByCond(any(Admin.class), isNull(Integer.class), isNull(Integer.class)))
                .thenReturn(Collections.<Admin>emptyList());

        Map<String, Object> result = adminController.queryAllAdmins(filter, null, null);

        assertEquals(200, result.get("code"));
    }

    // ---- create ----

    @Test
    public void testCreate_success() {
        Admin admin = new Admin();
        admin.setAdminName("newadmin");
        when(adminService.createAdmin(admin)).thenAnswer(invocation -> {
            Admin a = (Admin) invocation.getArguments()[0];
            a.setId(10L);
            return 1;
        });

        Map<String, Object> result = adminController.create(admin);

        assertEquals(200, result.get("code"));
        assertEquals("新增成功", result.get("msg"));
        assertEquals(1, result.get("rows"));
        assertEquals(10L, result.get("id"));
    }

    @Test
    public void testCreate_serviceThrowsException_returns500() {
        Admin admin = new Admin();
        when(adminService.createAdmin(any(Admin.class))).thenThrow(new RuntimeException("Insert error"));

        Map<String, Object> result = adminController.create(admin);

        assertEquals(500, result.get("code"));
        assertEquals("新增失败", result.get("msg"));
        assertFalse(result.containsKey("rows"));
    }

    @Test
    public void testCreate_includesIdInResponse() {
        Admin admin = new Admin();
        admin.setId(5L);
        when(adminService.createAdmin(admin)).thenReturn(1);

        Map<String, Object> result = adminController.create(admin);

        assertEquals(200, result.get("code"));
        assertEquals(5L, result.get("id"));
    }

    @Test
    public void testCreate_returnsRowCountInResponse() {
        Admin admin = new Admin();
        when(adminService.createAdmin(admin)).thenReturn(1);

        Map<String, Object> result = adminController.create(admin);

        assertEquals(1, result.get("rows"));
    }

    // ---- update ----

    @Test
    public void testUpdate_success() {
        Admin admin = new Admin();
        admin.setId(1L);
        admin.setEmail("updated@example.com");
        when(adminService.modifyAdmin(admin)).thenReturn(1);

        Map<String, Object> result = adminController.update(admin);

        assertEquals(200, result.get("code"));
        assertEquals("修改成功", result.get("msg"));
        assertEquals(1, result.get("rows"));
    }

    @Test
    public void testUpdate_notFound_returnsZeroRows() {
        Admin admin = new Admin();
        admin.setId(999L);
        when(adminService.modifyAdmin(admin)).thenReturn(0);

        Map<String, Object> result = adminController.update(admin);

        assertEquals(200, result.get("code"));
        assertEquals(0, result.get("rows"));
    }

    @Test
    public void testUpdate_serviceThrowsException_returns500() {
        Admin admin = new Admin();
        when(adminService.modifyAdmin(any(Admin.class))).thenThrow(new RuntimeException("Update error"));

        Map<String, Object> result = adminController.update(admin);

        assertEquals(500, result.get("code"));
        assertEquals("修改失败", result.get("msg"));
        assertFalse(result.containsKey("rows"));
    }

    // ---- delete ----

    @Test
    public void testDelete_success() {
        when(adminService.removeAdmin(1L)).thenReturn(1);

        Map<String, Object> result = adminController.delete(1L);

        assertEquals(200, result.get("code"));
        assertEquals("删除成功", result.get("msg"));
        assertEquals(1, result.get("rows"));
    }

    @Test
    public void testDelete_notFound_returnsZeroRows() {
        when(adminService.removeAdmin(999L)).thenReturn(0);

        Map<String, Object> result = adminController.delete(999L);

        assertEquals(200, result.get("code"));
        assertEquals(0, result.get("rows"));
    }

    @Test
    public void testDelete_serviceThrowsException_returns500() {
        when(adminService.removeAdmin(anyLong())).thenThrow(new RuntimeException("Delete error"));

        Map<String, Object> result = adminController.delete(1L);

        assertEquals(500, result.get("code"));
        assertEquals("删除失败", result.get("msg"));
        assertFalse(result.containsKey("rows"));
    }

    @Test
    public void testDelete_verifyServiceCalled() {
        when(adminService.removeAdmin(7L)).thenReturn(1);

        adminController.delete(7L);

        verify(adminService, times(1)).removeAdmin(7L);
    }

    // ---- response structure boundary tests ----

    @Test
    public void testQueryById_errorResponseDoesNotContainAdminKey() {
        when(adminService.queryAdminById(anyLong())).thenThrow(new RuntimeException());

        Map<String, Object> result = adminController.queryById(1L);

        assertFalse(result.containsKey("admin"));
        assertTrue(result.containsKey("code"));
        assertTrue(result.containsKey("msg"));
    }

    @Test
    public void testCreate_errorResponseDoesNotContainIdOrRowsKeys() {
        when(adminService.createAdmin(any(Admin.class))).thenThrow(new RuntimeException());

        Map<String, Object> result = adminController.create(new Admin());

        assertFalse(result.containsKey("rows"));
        assertFalse(result.containsKey("id"));
    }
}