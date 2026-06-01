package com.qutaole.sodirty.dao.impl;

import com.qutaole.sodirty.dao.pagination.PaginationInfo;
import com.qutaole.sodirty.dao.pagination.PaginationList;
import com.qutaole.sodirty.model.Admin;
import org.apache.ibatis.session.SqlSession;
import org.junit.Before;
import org.junit.Test;
import org.mockito.ArgumentCaptor;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import static org.junit.Assert.*;
import static org.mockito.Matchers.*;
import static org.mockito.Mockito.*;

/**
 * Unit tests for AdminDaoImpl.
 *
 * Uses a test subclass that overrides getSqlSession() to return a mock,
 * allowing verification of MyBatis statement IDs and parameters without
 * a real database or Spring context.
 */
public class AdminDaoImplTest {

    @Mock
    private SqlSession sqlSession;

    private AdminDaoImpl adminDao;

    /**
     * Testable subclass that replaces getSqlSession() with a mock.
     */
    private class TestableAdminDaoImpl extends AdminDaoImpl {
        private final SqlSession mockSqlSession;

        TestableAdminDaoImpl(SqlSession mockSqlSession) {
            this.mockSqlSession = mockSqlSession;
        }

        @Override
        public SqlSession getSqlSession() {
            return mockSqlSession;
        }
    }

    @Before
    public void setUp() {
        MockitoAnnotations.initMocks(this);
        adminDao = new TestableAdminDaoImpl(sqlSession);
    }

    // ---- queryAdminById ----

    @Test
    public void testQueryAdminById_callsSelectOneWithCorrectStatementAndId() {
        Admin expected = new Admin();
        expected.setId(1L);
        when(sqlSession.selectOne("selectAdminByPrimaryKey", 1L)).thenReturn(expected);

        Admin result = adminDao.queryAdminById(1L);

        assertSame(expected, result);
        verify(sqlSession).selectOne("selectAdminByPrimaryKey", 1L);
    }

    @Test
    public void testQueryAdminById_returnsNullWhenNotFound() {
        when(sqlSession.selectOne(eq("selectAdminByPrimaryKey"), any())).thenReturn(null);

        Admin result = adminDao.queryAdminById(42L);

        assertNull(result);
    }

    // ---- insertAdmin ----

    @Test
    public void testInsertAdmin_callsInsertWithCorrectStatementAndAdmin() {
        Admin admin = new Admin();
        admin.setAdminName("newadmin");
        when(sqlSession.insert("insertAdmin", admin)).thenReturn(1);

        int rows = adminDao.insertAdmin(admin);

        assertEquals(1, rows);
        verify(sqlSession).insert("insertAdmin", admin);
    }

    @Test
    public void testInsertAdmin_returnsZeroOnFailure() {
        Admin admin = new Admin();
        when(sqlSession.insert("insertAdmin", admin)).thenReturn(0);

        int rows = adminDao.insertAdmin(admin);

        assertEquals(0, rows);
    }

    // ---- updateAdmin ----

    @Test
    public void testUpdateAdmin_callsUpdateWithCorrectStatementAndAdmin() {
        Admin admin = new Admin();
        admin.setId(1L);
        admin.setEmail("updated@test.com");
        when(sqlSession.update("updateAdmin", admin)).thenReturn(1);

        int rows = adminDao.updateAdmin(admin);

        assertEquals(1, rows);
        verify(sqlSession).update("updateAdmin", admin);
    }

    @Test
    public void testUpdateAdmin_returnsZeroWhenNotFound() {
        Admin admin = new Admin();
        admin.setId(999L);
        when(sqlSession.update("updateAdmin", admin)).thenReturn(0);

        int rows = adminDao.updateAdmin(admin);

        assertEquals(0, rows);
    }

    // ---- deleteAdminById ----

    @Test
    public void testDeleteAdminById_callsDeleteWithCorrectStatementAndId() {
        when(sqlSession.delete("deleteAdminByPrimaryKey", 1L)).thenReturn(1);

        int rows = adminDao.deleteAdminById(1L);

        assertEquals(1, rows);
        verify(sqlSession).delete("deleteAdminByPrimaryKey", 1L);
    }

    @Test
    public void testDeleteAdminById_returnsZeroWhenNotFound() {
        when(sqlSession.delete("deleteAdminByPrimaryKey", 999L)).thenReturn(0);

        int rows = adminDao.deleteAdminById(999L);

        assertEquals(0, rows);
    }

    // ---- queryAdminsByCond - parameter building ----

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_includesStatusInParamsWhenNotNull() {
        Admin filter = new Admin();
        filter.setStatus(1);
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, null, null);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertTrue(params.containsKey("status"));
        assertEquals(1, params.get("status"));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_includesAdminNameInParamsWhenNotNull() {
        Admin filter = new Admin();
        filter.setAdminName("john");
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, null, null);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertTrue(params.containsKey("adminName"));
        assertEquals("john", params.get("adminName"));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_includesRoleInParamsWhenNotNull() {
        Admin filter = new Admin();
        filter.setRole(2);
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, null, null);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertTrue(params.containsKey("role"));
        assertEquals(2, params.get("role"));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_omitsNullFieldsFromParams() {
        Admin filter = new Admin();
        // All fields null
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, null, null);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertFalse(params.containsKey("status"));
        assertFalse(params.containsKey("adminName"));
        assertFalse(params.containsKey("role"));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_allFilterFieldsPopulated() {
        Admin filter = new Admin();
        filter.setStatus(1);
        filter.setAdminName("admin");
        filter.setRole(3);
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, null, null);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertEquals(1, params.get("status"));
        assertEquals("admin", params.get("adminName"));
        assertEquals(3, params.get("role"));
    }

    // ---- queryAdminsByCond - pagination logic ----

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_withValidPageNum_includesPaginationInfoInParams() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, 1, 10);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertNotNull(params.get("paginationInfo"));
        PaginationInfo pageInfo = (PaginationInfo) params.get("paginationInfo");
        assertEquals(Integer.valueOf(1), pageInfo.getCurrentPage());
        assertEquals(Integer.valueOf(10), pageInfo.getRecordPerPage());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_withNullPageNum_noPaginationInfoInParams() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, null, 10);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        // paginationInfo should be null (passed as null to selectPaginationList)
        assertNull(params.get("paginationInfo"));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_withZeroPageNum_noPaginationInfoInParams() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, 0, 10);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        assertNull(params.get("paginationInfo"));
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_withNullPageSize_usesDefaultPageSize() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, 2, null);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        PaginationInfo pageInfo = (PaginationInfo) params.get("paginationInfo");
        assertNotNull(pageInfo);
        assertEquals(PaginationInfo.defaultRecordPerPage, pageInfo.getRecordPerPage());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_withZeroPageSize_usesDefaultPageSize() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, 1, 0);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        PaginationInfo pageInfo = (PaginationInfo) params.get("paginationInfo");
        assertNotNull(pageInfo);
        assertEquals(PaginationInfo.defaultRecordPerPage, pageInfo.getRecordPerPage());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_withNegativePageSize_usesDefaultPageSize() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        adminDao.queryAdminsByCond(filter, 1, -5);

        ArgumentCaptor<Map> paramsCaptor = ArgumentCaptor.forClass(Map.class);
        verify(sqlSession).selectList(eq("selectAdminsByCond"), paramsCaptor.capture());
        Map<String, Object> params = paramsCaptor.getValue();
        PaginationInfo pageInfo = (PaginationInfo) params.get("paginationInfo");
        assertNotNull(pageInfo);
        assertEquals(PaginationInfo.defaultRecordPerPage, pageInfo.getRecordPerPage());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_returnsListFromSqlSession() {
        Admin filter = new Admin();
        Admin a1 = new Admin();
        a1.setId(1L);
        Admin a2 = new Admin();
        a2.setId(2L);
        List<Admin> dbResult = new ArrayList<Admin>();
        dbResult.add(a1);
        dbResult.add(a2);
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class))).thenReturn(dbResult);

        List<Admin> result = adminDao.queryAdminsByCond(filter, null, null);

        assertNotNull(result);
        assertEquals(2, result.size());
    }

    @Test
    @SuppressWarnings("unchecked")
    public void testQueryAdminsByCond_returnsPaginationList() {
        Admin filter = new Admin();
        when(sqlSession.selectList(eq("selectAdminsByCond"), any(Map.class)))
                .thenReturn(new ArrayList<Admin>());

        List<Admin> result = adminDao.queryAdminsByCond(filter, null, null);

        assertTrue(result instanceof PaginationList);
    }
}