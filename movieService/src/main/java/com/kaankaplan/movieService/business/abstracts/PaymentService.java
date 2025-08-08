package com.samiwogdev.movieService.business.abstracts;

import com.samiwogdev.movieService.entity.dto.TicketInformationDto;

public interface PaymentService {

    void sendTicketDetail(TicketInformationDto ticketInformationDto);
}
