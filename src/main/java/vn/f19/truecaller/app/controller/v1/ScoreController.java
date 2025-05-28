package vn.f19.truecaller.app.controller.v1;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import vn.f19.truecaller.app.domain.payload.request.PhoneRequest;
import vn.f19.truecaller.app.domain.payload.request.ScoreRequest;
import vn.f19.truecaller.app.service.ScoreService;
import vn.f19.truecaller.fw.web.rest.base.BaseResponse;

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
    @PostMapping("/calculate")
    public BaseResponse<?> getScore(@Valid @RequestBody ScoreRequest request) {
        PhoneRequest phoneRequest = new PhoneRequest();
        phoneRequest.setPhone(request.getPhone());
        phoneRequest.setTransactionId(request.getTransactionId());
        phoneRequest.setStep(request.getStep());
        return BaseResponse.ok(service.getScore(phoneRequest, request.getStep(), request.getRetryCount()));
    }

}