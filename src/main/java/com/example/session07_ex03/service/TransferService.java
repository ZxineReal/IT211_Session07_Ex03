package com.example.session07_ex03.service;

import com.example.session07_ex03.annotation.RequiresOTP;

public class TransferService {
    @RequiresOTP
    public String withdraw(double amount, String otp) {
        return "Rút tiền thành công";
    }

    @RequiresOTP
    public String transfer(String toUser, double amount, String otp) {
        return "Chuyển khoản thành công";
    }
}
