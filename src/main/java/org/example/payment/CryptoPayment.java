package org.example.payment;

import org.example.model.PaymentResult;

public class CryptoPayment extends PaymentMethod {

    private String walletAddress;
    private String cryptoName;

    public CryptoPayment(String walletAddress, String cryptoName) {
        super("Crypto");
        this.walletAddress = walletAddress;
        this.cryptoName = cryptoName;
    }

    @Override
    public PaymentResult processPayment(double amount) {

        if (walletAddress == null || walletAddress.isBlank()) {
            return new PaymentResult(false, "Enter valid wallet address.");
        }

        if (cryptoName == null || cryptoName.isBlank()) {
            return new PaymentResult(false, "Enter valid cryptocurrency.");
        }

        return new PaymentResult(
                true,
                "Paid " + amount + "  using " + cryptoName +
                        " from wallet " + walletAddress
        );
    }
}