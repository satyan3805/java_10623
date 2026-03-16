package com.sat.tmf.had.model;

import com.sat.tmf.had.model.Booking;

import jakarta.servlet.jsp.tagext.TagSupport;
import jakarta.servlet.jsp.JspWriter;
import jakarta.servlet.jsp.JspException;

import java.util.List;

public class BookingTableTag extends TagSupport {
	private List<Booking> bookings;

	public void setBookings(List<Booking> bookings) {
		this.bookings = bookings;
	}

	@Override
	public int doStartTag() throws JspException {
		try {
			JspWriter out = pageContext.getOut();

			out.println("<table border='1'>");
			out.println("<tr>");
			out.println("<th>ID</th>");
			out.println("<th>Pickup</th>");
			out.println("<th>Drop</th>");
			out.println("<th>Status</th>");
			out.println("<th>Price</th>");
			out.println("</tr>");
			if (bookings != null) {
				for (Booking b : bookings) {
					out.println("<tr>");
					out.println("<td>" + b.getBookingId() + "</td>");
					out.println("<td>" + b.getPickupLocation() + "</td>");
					out.println("<td>" + b.getDropLocation() + "</td>");
					out.println("<td>" + b.getStatus() + "</td>");
					out.println("<td>" + b.getPrice() + "</td>");
					out.println("</tr>");
				}
			}
			out.println("</table>");
		} catch (Exception e) {
			throw new JspException(e);
		}

		return SKIP_BODY;
	}
}
