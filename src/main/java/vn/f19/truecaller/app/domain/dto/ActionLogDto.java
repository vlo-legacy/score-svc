package vn.f19.truecaller.app.domain.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import vn.f19.truecaller.app.common.enums.ActionLogStatus;
import vn.f19.truecaller.app.common.enums.Service;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ActionLogDto {
    private Service service = Service.SCORE;
    private String action;
    private String userId;
    private String phone;
    private LocalDateTime actionTime = LocalDateTime.now();
    private String ipAddress;
    private Object details;
    private ActionLogStatus status = ActionLogStatus.SUCCESS;

    public ActionLogDto(String action, String userId, String phone, String details) {
        this.userId = userId;
        this.phone = phone;
        this.action = action;
        this.details = details;
    }

    public ActionLogDto(String action, String userId) {
        this.userId = userId;
        this.action = action;
    }
}
