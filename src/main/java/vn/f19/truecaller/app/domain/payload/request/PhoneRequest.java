package vn.f19.truecaller.app.domain.payload.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class PhoneRequest {

    @NotBlank(message = "Số điện thoại không được để trống")
    @Size(max = 12, message = "Số điện thoại không được dài quá 12 ký tự")
    @Pattern(
            regexp = "^(0|\\+84)(3[2-9]|5[6|8|9]|7[0|6-9]|8[1-6|8|9]|9[0-9])\\d{7}$",
            message = "Số điện thoại không hợp lệ"
    )
    private String phone;

    private String fullName;

}
