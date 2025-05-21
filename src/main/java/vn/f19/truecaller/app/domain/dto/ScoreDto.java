package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import vn.f19.truecaller.app.common.enums.OtpStep;
import vn.f19.truecaller.app.domain.payload.request.PhoneRequest;

@Data
@AllArgsConstructor
public class ScoreDto {

    private PhoneRequest phoneRequest;
    private OtpStep step;
    private Integer retryCount;
}
