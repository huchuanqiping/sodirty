package com.qutaole.sodirty.dao.impl;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.springframework.stereotype.Repository;

import com.qutaole.sodirty.dao.AdminDao;
import com.qutaole.sodirty.dao.pagination.PaginationInfo;
import com.qutaole.sodirty.dao.pagination.PaginationList;
import com.qutaole.sodirty.model.Admin;

/**
 * 后端管理员 DAO 实现
 * @author legendhu
 * @date 2026年6月1日
 */
@Repository("adminDao")
public class AdminDaoImpl extends BaseDaoImpl implements AdminDao {

	@Override
	public Admin queryAdminById(Long id) {
		return selectOne("selectAdminByPrimaryKey", id);
	}

	@Override
	public List<Admin> queryAdminsByCond(Admin admin, Integer pageNum, Integer pageSize) {
		PaginationInfo pageInfo = null;
		if (null != pageNum && pageNum > 0) {
			if (pageSize == null || pageSize <= 0) {
				pageSize = PaginationInfo.defaultRecordPerPage;
			}
			pageInfo = new PaginationInfo(pageNum, pageSize);
		}
		Map<String, Object> params = new HashMap<String, Object>();
		if (null != admin.getStatus()) {
			params.put("status", admin.getStatus());
		}
		if (null != admin.getAdminName()) {
			params.put("adminName", admin.getAdminName());
		}
		if (null != admin.getRole()) {
			params.put("role", admin.getRole());
		}
		PaginationList<Admin> paginationList = selectPaginationList("selectAdminsByCond", params, pageInfo);
		return paginationList;
	}

	@Override
	public int insertAdmin(Admin admin) {
		return insert("insertAdmin", admin);
	}

	@Override
	public int updateAdmin(Admin admin) {
		return update("updateAdmin", admin);
	}

	@Override
	public int deleteAdminById(Long id) {
		return delete("deleteAdminByPrimaryKey", id);
	}

}
