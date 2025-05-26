package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;
import vn.f19.truecaller.app.common.contraints.phonenumber.PhoneNumberConstraint;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.app.domain.payload.request.OtpCheckRequest;
import vn.f19.truecaller.app.domain.payload.request.PhoneRequest;
import vn.f19.truecaller.app.service.ScoreService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;
import vn.f19.truecaller.fw.web.rest.error.BadRequestException;

@Slf4j
@RestController
@RequestMapping("/v1/scores")
@RequiredArgsConstructor
@Validated
@Tag(name = "Score Management", description = "APIs for managing user scores and OTP verification")
public class ScoreController {

    private final ScoreService service;

    @Operation(
        summary = "Get user score",
        description = "Calculate and return user score based on phone number and other parameters"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "Score calculated successfully",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BaseResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid request parameters",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BaseResponse.class)
            )
        )
    })
    @GetMapping
    public BaseResponse<?> getScore(
        @Parameter(description = "User's phone number", required = true)
        @RequestParam @NotNull @PhoneNumberConstraint String phone,
        
        @Parameter(description = "User's full name (optional)")
        @RequestParam(required = false)
        @Size(max = 200, message = "Họ tên không được dài quá 200 ký tự") String fullName,
        
        @Parameter(description = "OTP verification step", required = true)
        @RequestParam @NotNull OtpStep step,
        
        @Parameter(description = "Number of retry attempts", required = true)
        @RequestParam @NotNull Integer retryCount
    ) {
        if (step == null) {
            throw new BadRequestException("Step cannot be null");
        }
        if (retryCount == null) {
            throw new BadRequestException("Retry count cannot be null");
        }
        return BaseResponse.ok(service.getScore(new PhoneRequest(phone, fullName), step, retryCount));
    }

    @Operation(
        summary = "Check OTP verification",
        description = "Verify OTP and return verification result"
    )
    @ApiResponses(value = {
        @ApiResponse(
            responseCode = "200",
            description = "OTP verification completed",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BaseResponse.class)
            )
        ),
        @ApiResponse(
            responseCode = "400",
            description = "Invalid OTP or request parameters",
            content = @Content(
                mediaType = "application/json",
                schema = @Schema(implementation = BaseResponse.class)
            )
        )
    })
    @GetMapping("/otp-check")
    public BaseResponse<?> checkOtp(
        @Parameter(description = "OTP verification request parameters")
        @Validated @ModelAttribute OtpCheckRequest request
    ) {
        if (request == null) {
            throw new BadRequestException("Request cannot be null");
        }
        log.info("Request POST /scores/otp-check: {}", request);
        var response = service.checkOtp(request);
        log.info("Response POST /scores/otp-check: {}", response);
        return BaseResponse.ok(response);
    }
}