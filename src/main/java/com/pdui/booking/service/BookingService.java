package com.pdui.booking.service;

import com.pdui.booking.domain.*;
import com.pdui.booking.repository.BookingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BookingService {

    private final BookingRepository bookingRepository;
    private final PricingService pricingService;

    public Booking createBooking(BookingDetails bookingDetails) {
        Money total = bookingDetails.getVoucher()
                .map(voucher -> pricingService.priceFor(bookingDetails.getRoom(), bookingDetails.getStay(), voucher))
                .orElseGet(() -> pricingService.priceFor(bookingDetails.getRoom(), bookingDetails.getStay()));
        Booking newBooking = new Booking(
                BookingId.generate(),
                bookingDetails.getGuest(),
                bookingDetails.getRoom(),
                bookingDetails.getStay(),
                total);
        return bookingRepository.save(newBooking);
    }

    public Booking getBooking(BookingId bookingId) {
        return bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFound("Booking with id " + bookingId + " not found"));
    }

    public List<Booking> getAllBookings() {
        return bookingRepository.findAll();
    }

    public Booking confirmBooking(BookingId bookingId, PaymentMethod paymentMethod) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFound("Booking with id " + bookingId + " not found"));
        booking.confirm(paymentMethod);
        return booking;
    }

    public Booking cancelBooking(BookingId bookingId, String reason) {
        Booking booking = bookingRepository.findById(bookingId)
                .orElseThrow(() -> new BookingNotFound("Booking with id " + bookingId + " not found"));
        booking.cancel(reason);
        return booking;
    }

}
