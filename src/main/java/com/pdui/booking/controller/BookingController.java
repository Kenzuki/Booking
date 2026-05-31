package com.pdui.booking.controller;

import com.pdui.booking.controller.dto.*;
import com.pdui.booking.domain.*;
import com.pdui.booking.service.BookingService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.Currency;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/api/bookings")
@RequiredArgsConstructor
public class BookingController {

    private final BookingService bookingService;

    @PostMapping
    public BookingDto createBooking(@RequestBody CreateBookingDto createBooking) {
        Booking createdBooking = bookingService.createBooking(toBookingDetails(createBooking));
        return BookingDto.fromDomain(createdBooking);
    }

    private BookingDetails toBookingDetails(CreateBookingDto createBooking) {
        GuestDetailsDto guestDto = createBooking.getGuest();
        RoomDto roomDto = createBooking.getRoom();
        MoneyDto roomPrice = roomDto.getPrice();
        MoneyDto voucher = createBooking.getVoucher();

        return new BookingDetails(
                new GuestDetails(guestDto.getFullName(), guestDto.getEmail(), guestDto.getSpecialRequests()),
                new Room(
                        RoomType.valueOf(roomDto.getRoomType()),
                        new Money(roomPrice.getAmount(), Currency.getInstance(roomPrice.getCurrency())),
                        roomDto.getBedrooms(),
                        roomDto.isBalcony(),
                        roomDto.isKitchen()
                ),
                new DateRange(createBooking.getStayFrom(), createBooking.getStayTo()),
                voucher != null ?
                        new Money(voucher.getAmount(), Currency.getInstance(voucher.getCurrency()))
                        : null
        );
    }

    @GetMapping("/{bookingId}")
    public BookingDto getBooking(@PathVariable UUID bookingId) {
        Booking foundBooking = bookingService.getBooking(new BookingId(bookingId));
        return BookingDto.fromDomain(foundBooking);
    }

    @GetMapping("")
    public List<BookingDto> getAllBookings() {
        return bookingService.getAllBookings()
                .stream()
                .map(BookingDto::fromDomain)
                .toList();
    }

    @PostMapping("/{bookingId}/confirmation")
    public BookingDto confirmBooking(@PathVariable UUID bookingId, @RequestBody ConfirmBookingDto confirmBooking) {
        Booking confirmedBooking = bookingService.confirmBooking(
                new BookingId(bookingId), PaymentMethod.valueOf(confirmBooking.getPaymentMethod()));
        return BookingDto.fromDomain(confirmedBooking);
    }

    @PostMapping("/{bookingId}/cancellation")
    public BookingDto cancelBooking(@PathVariable UUID bookingId, @RequestBody CancelBookingDto cancelBooking) {
        Booking canceledBooking = bookingService.cancelBooking(new BookingId(bookingId), cancelBooking.getReason());
        return BookingDto.fromDomain(canceledBooking);
    }

}
