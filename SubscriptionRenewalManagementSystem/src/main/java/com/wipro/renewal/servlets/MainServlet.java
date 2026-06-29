package com.wipro.renewal.servlets;

import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.List;

import javax.servlet.RequestDispatcher;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import com.wipro.renewal.bean.RenewalBean;
import com.wipro.renewal.service.Administrator;
import com.wipro.renewal.util.InvalidInputException;

@WebServlet("/MainServlet")
public class MainServlet extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		String operation = request.getParameter("operation");
		if (operation.equalsIgnoreCase("newRecord")) {
			try {
				String result = addRecord(request);
				if (result.length() == 12) {
					response.sendRedirect("Success.html");
				} else {
					response.sendRedirect("Error.html");
				}
			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			} catch (InvalidInputException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
		} else if (operation.equalsIgnoreCase("viewRecord")) {

			try {
				RenewalBean _renewalBean;
				_renewalBean = viewRecord(request);
				if (_renewalBean != null) {
					request.setAttribute("renewalbean", _renewalBean);
				} else {
					request.setAttribute("message", "No matching records exists! Please try again!");
				}

			} catch (ParseException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			RequestDispatcher rd = request.getRequestDispatcher("/displayRenewal.jsp");
			rd.forward(request, response);
		} else {
			List<RenewalBean> _allRecords;
			_allRecords = viewAllRecords(request);
			if (_allRecords != null) {
				request.setAttribute("allrecords", _allRecords);
			} else {
				request.setAttribute("message", "No Records Available");
			}
			RequestDispatcher rd = request.getRequestDispatcher("/displayAllRenewals.jsp");
			rd.forward(request, response);
		}

	}

	public String addRecord(HttpServletRequest request) throws ParseException, InvalidInputException {
		Administrator administrator = new Administrator();
		RenewalBean _renewalBean = new RenewalBean();
		_renewalBean.setRenewalId(request.getParameter("renewalid"));
		_renewalBean.setSubscriberName(request.getParameter("subscribername"));
		_renewalBean.setSubscriptionId(request.getParameter("subscriptionid"));
		SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		_renewalBean.setRenewalDate(sdf.parse(request.getParameter("renewaldate")));
		_renewalBean.setAmount(Double.parseDouble(request.getParameter("amount")));
		_renewalBean.setStatus(request.getParameter("status"));
		_renewalBean.setRemarks(request.getParameter("remarks"));
		return administrator.addRecord(_renewalBean);
	}

	public RenewalBean viewRecord(HttpServletRequest request) throws ParseException {
		Administrator administrator = new Administrator();
		SimpleDateFormat sdf = new SimpleDateFormat("yyy-MM-dd");
		return administrator.viewRecord(request.getParameter("subscriptionid"),
				sdf.parse(request.getParameter("renewaldate")));
	}

	public List<RenewalBean> viewAllRecords(HttpServletRequest request) {
		Administrator administrator = new Administrator();
		return administrator.viewAllRecords();
	}
}
