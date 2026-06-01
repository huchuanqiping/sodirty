package com.qutaole.sodirty.model;

import org.junit.Test;

import java.util.Date;

import static org.junit.Assert.*;

/**
 * Unit tests for Admin model POJO.
 */
public class AdminTest {

    @Test
    public void testDefaultConstructor() {
        Admin admin = new Admin();
        assertNull(admin.getId());
        assertNull(admin.getAdminName());
        assertNull(admin.getPassword());
        assertNull(admin.getRealName());
        assertNull(admin.getEmail());
        assertNull(admin.getMobile());
        assertNull(admin.getRole());
        assertNull(admin.getStatus());
        assertNull(admin.getLastLoginTime());
        assertNull(admin.getCreateTime());
        assertNull(admin.getUpdateTime());
    }

    @Test
    public void testSetAndGetId() {
        Admin admin = new Admin();
        admin.setId(42L);
        assertEquals(Long.valueOf(42L), admin.getId());
    }

    @Test
    public void testSetAndGetAdminName() {
        Admin admin = new Admin();
        admin.setAdminName("testadmin");
        assertEquals("testadmin", admin.getAdminName());
    }

    @Test
    public void testSetAndGetPassword() {
        Admin admin = new Admin();
        admin.setPassword("secret123");
        assertEquals("secret123", admin.getPassword());
    }

    @Test
    public void testSetAndGetRealName() {
        Admin admin = new Admin();
        admin.setRealName("Zhang San");
        assertEquals("Zhang San", admin.getRealName());
    }

    @Test
    public void testSetAndGetEmail() {
        Admin admin = new Admin();
        admin.setEmail("admin@example.com");
        assertEquals("admin@example.com", admin.getEmail());
    }

    @Test
    public void testSetAndGetMobile() {
        Admin admin = new Admin();
        admin.setMobile("13800138000");
        assertEquals("13800138000", admin.getMobile());
    }

    @Test
    public void testSetAndGetRole() {
        Admin admin = new Admin();
        admin.setRole(1);
        assertEquals(Integer.valueOf(1), admin.getRole());
    }

    @Test
    public void testSetAndGetStatus() {
        Admin admin = new Admin();
        admin.setStatus(0);
        assertEquals(Integer.valueOf(0), admin.getStatus());

        admin.setStatus(1);
        assertEquals(Integer.valueOf(1), admin.getStatus());
    }

    @Test
    public void testSetAndGetLastLoginTime() {
        Admin admin = new Admin();
        Date now = new Date();
        admin.setLastLoginTime(now);
        assertEquals(now, admin.getLastLoginTime());
    }

    @Test
    public void testSetAndGetCreateTime() {
        Admin admin = new Admin();
        Date now = new Date();
        admin.setCreateTime(now);
        assertEquals(now, admin.getCreateTime());
    }

    @Test
    public void testSetAndGetUpdateTime() {
        Admin admin = new Admin();
        Date now = new Date();
        admin.setUpdateTime(now);
        assertEquals(now, admin.getUpdateTime());
    }

    @Test
    public void testSetNullFields() {
        Admin admin = new Admin();
        admin.setId(1L);
        admin.setAdminName("name");
        admin.setPassword("pass");

        admin.setId(null);
        admin.setAdminName(null);
        admin.setPassword(null);

        assertNull(admin.getId());
        assertNull(admin.getAdminName());
        assertNull(admin.getPassword());
    }

    @Test
    public void testAllFieldsPopulated() {
        Admin admin = new Admin();
        Date now = new Date();

        admin.setId(1L);
        admin.setAdminName("admin");
        admin.setPassword("pass");
        admin.setRealName("Real Name");
        admin.setEmail("a@b.com");
        admin.setMobile("13000000000");
        admin.setRole(2);
        admin.setStatus(1);
        admin.setLastLoginTime(now);
        admin.setCreateTime(now);
        admin.setUpdateTime(now);

        assertEquals(Long.valueOf(1L), admin.getId());
        assertEquals("admin", admin.getAdminName());
        assertEquals("pass", admin.getPassword());
        assertEquals("Real Name", admin.getRealName());
        assertEquals("a@b.com", admin.getEmail());
        assertEquals("13000000000", admin.getMobile());
        assertEquals(Integer.valueOf(2), admin.getRole());
        assertEquals(Integer.valueOf(1), admin.getStatus());
        assertEquals(now, admin.getLastLoginTime());
        assertEquals(now, admin.getCreateTime());
        assertEquals(now, admin.getUpdateTime());
    }

    @Test
    public void testRoleZero() {
        Admin admin = new Admin();
        admin.setRole(0);
        assertEquals(Integer.valueOf(0), admin.getRole());
    }

    @Test
    public void testStatusZero() {
        Admin admin = new Admin();
        admin.setStatus(0);
        assertEquals(Integer.valueOf(0), admin.getStatus());
    }

    @Test
    public void testLargeIdValue() {
        Admin admin = new Admin();
        admin.setId(Long.MAX_VALUE);
        assertEquals(Long.valueOf(Long.MAX_VALUE), admin.getId());
    }
}