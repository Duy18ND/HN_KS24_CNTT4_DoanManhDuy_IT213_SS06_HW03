package com.rikkeisoft.banking.tool;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Description;
import org.springframework.stereotype.Component;

import java.util.function.Function;

@Component("bankTransferTool")
@Description("Thực hiện chuyển tiền giữa các tài khoản ngân hàng")
public class BankTransferTool implements Function<BankTransferTool.TransferRequest, BankTransferTool.TransferResponse> {

    private static final Logger logger = LoggerFactory.getLogger(BankTransferTool.class);

    public record TransferRequest(
            String fromAccount,
            String toAccount,
            String bankName,
            double amount,
            String content
    ) {}

    public record TransferResponse(
            String transactionId,
            String status,
            String message
    ) {}

    @Override
    public TransferResponse apply(TransferRequest request) {
        logger.info("Đang xử lý yêu cầu chuyển tiền...");
        logger.info("Từ tài khoản: {}", request.fromAccount());
        logger.info("Đến tài khoản: {} tại ngân hàng {}", request.toAccount(), request.bankName());
        logger.info("Số tiền: {}", request.amount());
        logger.info("Nội dung: {}", request.content());

        // Giả lập xử lý chuyển tiền thành công
        String transactionId = "TXN" + System.currentTimeMillis();
        return new TransferResponse(
                transactionId,
                "SUCCESS",
                "Chuyển tiền thành công " + request.amount() + " VND đến tài khoản " + request.toAccount()
        );
    }
}
