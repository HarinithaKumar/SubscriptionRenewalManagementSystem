package com.wipro.renewal.service;

import java.sql.Date;
import java.util.List;

import com.wipro.renewal.bean.RenewalBean;
import com.wipro.renewal.dao.RenewalDAO;
import com.wipro.renewal.util.InvalidInputException;

public class Administrator {
	public String addRecord(RenewalBean bean) throws InvalidInputException {
		if (bean.getSubscriberName() != null && bean.getSubscriptionId() != null && bean.getRenewalDate() != null) {
			RenewalDAO _renewalDAO = new RenewalDAO();
			if (bean.getSubscriberName().length() < 2) {
				return "INVALID SUBSCRIBER NAME";
			}
			if (bean.getSubscriptionId().length() < 2) {
				return "INVALID SUBSCRIPTION ID";
			}
			if (bean.getAmount() <= 0) {
				return "INVALID AMOUNT";
			}
			if (_renewalDAO.recordExists(bean.getSubscriptionId(), new Date(bean.getRenewalDate().getTime()))) {
				return "ALREADY EXISTS";
			}
			String _renewalId = _renewalDAO.generateRenewalID(bean.getSubscriptionId(),
					new Date(bean.getRenewalDate().getTime()));

			if (_renewalId != null) {
				bean.setRenewalId(_renewalId);
				return _renewalDAO.createRecord(bean);
			}
			return "FAIL";
		} else {
			throw new InvalidInputException();
		}
	}

	public RenewalBean viewRecord(String subscriptionId, java.util.Date renewalDate) {
		RenewalDAO _renewalDAO = new RenewalDAO();
		return _renewalDAO.fetchRecord(subscriptionId, new Date(renewalDate.getTime()));
	}

	public List<RenewalBean> viewAllRecords() {
		RenewalDAO _renewalDAO = new RenewalDAO();
		return _renewalDAO.fetchAllRecords();
	}
}
