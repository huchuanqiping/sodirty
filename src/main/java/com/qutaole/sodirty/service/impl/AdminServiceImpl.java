package com.qutaole.sodirty.service.impl;

import java.util.List;

import javax.annotation.Resource;

import org.springframework.stereotype.Service;

import com.qutaole.sodirty.dao.AdminDao;
import com.qutaole.sodirty.model.Admin;
import com.qutaole.sodirty.service.AdminService;

/**
 * 后端管理员 Service 实现
 * @author legendhu
 * @date 2026年6月1日
 */
@Service("adminService")
public class AdminServiceImpl implements AdminService {

	@Resource(name = "adminDao")
	private AdminDao adminDao;

	@Override
	public Admin queryAdminById(Long adminId) {
		return adminDao.queryAdminById(adminId);
	}

	@Override
	public List<Admin> queryAdminsByCond(Admin admin, Integer pageNum, Integer pageSize) {
		return adminDao.queryAdminsByCond(admin, pageNum, pageSize);
	}

	@Override
	public int createAdmin(Admin admin) {
		return adminDao.insertAdmin(admin);
	}

	@Override
	public int modifyAdmin(Admin admin) {
		return adminDao.updateAdmin(admin);
	}

	@Override
	public int removeAdmin(Long adminId) {
		return adminDao.deleteAdminById(adminId);
	}

}
