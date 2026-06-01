package com.qutaole.sodirty.dao;

import java.util.List;

import com.qutaole.sodirty.model.Admin;

/**
 * 后端管理员 DAO
 * @author legendhu
 * @date 2026年6月1日
 */
public interface AdminDao {

	public Admin queryAdminById(Long id);

	public List<Admin> queryAdminsByCond(Admin admin, Integer pageNum, Integer pageSize);

	public int insertAdmin(Admin admin);

	public int updateAdmin(Admin admin);

	public int deleteAdminById(Long id);

}
