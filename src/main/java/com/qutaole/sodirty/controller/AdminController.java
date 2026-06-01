package com.qutaole.sodirty.controller;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.annotation.Resource;

import org.apache.log4j.Logger;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;

import com.alibaba.fastjson.JSON;
import com.qutaole.sodirty.model.Admin;
import com.qutaole.sodirty.service.AdminService;

/**
 * 后端管理员 Controller
 * @author legendhu
 * @date 2026年6月1日
 */
@Controller
@RequestMapping("/admin")
public class AdminController {
	private Logger log = Logger.getLogger(AdminController.class);

	@Resource(name = "adminService")
	private AdminService adminService;

	@RequestMapping("/querybyid")
	@ResponseBody
	public Map<String, Object> queryById(Long id) {
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			Admin admin = adminService.queryAdminById(id);
			result.put("admin", admin);
			result.put("code", 200);
			result.put("msg", "查询成功");
		} catch (Throwable e) {
			log.error("查询管理员异常", e);
			result.put("code", 500);
			result.put("msg", "查询失败");
		}
		log.info("返回结果:" + JSON.toJSONString(result));
		return result;
	}

	@RequestMapping("/queryalladmins")
	@ResponseBody
	public Map<String, Object> queryAllAdmins(Admin admin, Integer pageNum, Integer pageSize) {
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			List<Admin> admins = adminService.queryAdminsByCond(admin, pageNum, pageSize);
			result.put("admins", admins);
			result.put("code", 200);
			result.put("msg", "查询成功");
		} catch (Throwable e) {
			log.error("查询管理员列表异常", e);
			result.put("code", 500);
			result.put("msg", "查询失败");
		}
		log.info("返回结果:" + JSON.toJSONString(result));
		return result;
	}

	@RequestMapping("/create")
	@ResponseBody
	public Map<String, Object> create(Admin admin) {
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			int rows = adminService.createAdmin(admin);
			result.put("rows", rows);
			result.put("id", admin.getId());
			result.put("code", 200);
			result.put("msg", "新增成功");
		} catch (Throwable e) {
			log.error("新增管理员异常", e);
			result.put("code", 500);
			result.put("msg", "新增失败");
		}
		log.info("返回结果:" + JSON.toJSONString(result));
		return result;
	}

	@RequestMapping("/update")
	@ResponseBody
	public Map<String, Object> update(Admin admin) {
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			int rows = adminService.modifyAdmin(admin);
			result.put("rows", rows);
			result.put("code", 200);
			result.put("msg", "修改成功");
		} catch (Throwable e) {
			log.error("修改管理员异常", e);
			result.put("code", 500);
			result.put("msg", "修改失败");
		}
		log.info("返回结果:" + JSON.toJSONString(result));
		return result;
	}

	@RequestMapping("/delete")
	@ResponseBody
	public Map<String, Object> delete(Long id) {
		Map<String, Object> result = new HashMap<String, Object>();
		try {
			int rows = adminService.removeAdmin(id);
			result.put("rows", rows);
			result.put("code", 200);
			result.put("msg", "删除成功");
		} catch (Throwable e) {
			log.error("删除管理员异常", e);
			result.put("code", 500);
			result.put("msg", "删除失败");
		}
		log.info("返回结果:" + JSON.toJSONString(result));
		return result;
	}

}
