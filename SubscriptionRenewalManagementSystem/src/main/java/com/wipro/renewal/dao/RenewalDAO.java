package com.wipro.renewal.dao;

import java.sql.Connection;
import java.sql.Date;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.List;

import com.wipro.renewal.bean.RenewalBean;
import com.wipro.renewal.util.DBUtil;

public class RenewalDAO {
	private Connection con = DBUtil.getDBConnection();

	public String createRecord(RenewalBean bean) {
		try {
			PreparedStatement ps = con.prepareStatement("insert into renewal_tb values (?,?,?,?,?,?,?)");
			ps.setString(1, bean.getRenewalId());
			ps.setString(2, bean.getSubscriberName());
			ps.setString(3, bean.getSubscriptionId());
			ps.setDate(4, new Date(bean.getRenewalDate().getTime()));
			ps.setDouble(5, bean.getAmount());
			ps.setString(6, bean.getStatus());
			ps.setString(7, bean.getRemarks());
			int row = ps.executeUpdate();
			if (row > 0) {
				return bean.getRenewalId();
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return "FAIL";
	}

	public RenewalBean fetchRecord(String subscriptionId, Date renewalDate) {
		try {
			PreparedStatement ps = con
					.prepareStatement("select * from renewal_tb where subscriptionid = ? and renewaldate=?");
			ps.setString(1, subscriptionId);
			ps.setDate(2, renewalDate);
			ResultSet rs = ps.executeQuery();
			if (rs.next()) {
				RenewalBean _renewalBean = new RenewalBean();
				_renewalBean.setRenewalId(rs.getString(1));
				_renewalBean.setSubscriberName(rs.getString(2));
				_renewalBean.setSubscriptionId(rs.getString(3));
				_renewalBean.setRenewalDate(rs.getDate(4));
				_renewalBean.setAmount(rs.getDouble(5));
				_renewalBean.setStatus(rs.getString(6));
				_renewalBean.setRemarks(rs.getString(7));
				return _renewalBean;
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	public String generateRenewalID(String subscriptionId, Date renewalDate) {
		try {
			DateFormat f = new SimpleDateFormat("yyyyMMdd");
			String temp = f.format(renewalDate);
			PreparedStatement ps = con.prepareStatement("select renewal_seq.nextval from dual");
			ResultSet rs = ps.executeQuery();
			int _id = 0;
			if (rs.next()) {
				_id = rs.getInt(1);
				return temp + subscriptionId.substring(0, 2).toUpperCase() + _id;
			}

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return null;
	}

	public boolean recordExists(String subscriptionId, Date renewalDate) {
		RenewalBean _renewalBean = fetchRecord(subscriptionId, renewalDate);
		if (_renewalBean != null) {
			return true;
		}
		return false;
	}

	public List<RenewalBean> fetchAllRecords() {
		List<RenewalBean> _allRecords = new ArrayList<>();
		try {
			PreparedStatement ps = con.prepareStatement("select * from renewal_tb");
			ResultSet rs = ps.executeQuery();
			while (rs.next()) {
				RenewalBean _renewalBean = new RenewalBean();
				_renewalBean.setRenewalId(rs.getString(1));
				_renewalBean.setSubscriberName(rs.getString(2));
				_renewalBean.setSubscriptionId(rs.getString(3));
				_renewalBean.setRenewalDate(rs.getDate(4));
				_renewalBean.setAmount(rs.getDouble(5));
				_renewalBean.setStatus(rs.getString(6));
				_renewalBean.setRemarks(rs.getString(7));
				_allRecords.add(_renewalBean);
			}
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return _allRecords;

	}
}
