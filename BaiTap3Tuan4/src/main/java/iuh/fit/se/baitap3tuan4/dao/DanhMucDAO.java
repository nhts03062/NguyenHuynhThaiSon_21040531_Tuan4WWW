package iuh.fit.se.baitap3tuan4.dao;

import java.util.List;

import bai3.models.DanhMuc;

public interface DanhMucDAO {
	public List<DanhMuc> getAllDanhMuc();
	public DanhMuc getDanhMucByMa(String maDanhMuc);
}
