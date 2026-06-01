package com.qutaole.sodirty.service;

import java.util.List;

import com.qutaole.sodirty.model.Admin;

/**
 * 后端管理员 Service
 * @author legendhu
 * @date 2026年6月1日
 */
public interface AdminService {

	public Admin queryAdminById(Long adminId);

	public List<Admin> queryAdminsByCond(Admin admin, Integer pageNum, Integer pageSize);

	public int createAdmin(Admin admin);

	public int modifyAdmin(Admin admin);

	public int removeAdmin(Long adminId);

}
