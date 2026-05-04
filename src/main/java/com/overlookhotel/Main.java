package com.overlookhotel;

import com.overlookhotel.model.*;
import com.overlookhotel.service.EmployeeService;
import com.overlookhotel.service.ReservationService;
import com.overlookhotel.service.RoomService;
import com.overlookhotel.ui.UserInterface;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
        UserInterface ui = new UserInterface();
        ui.startMenu();
    }
}
