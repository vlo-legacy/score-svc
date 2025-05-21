package vn.f19.truecaller.fw.utils;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Component;
import vn.f19.truecaller.app.domain.dto.ActionLogDto;

@Component
@RequiredArgsConstructor
public class RequestUtils {

    public ActionLogDto getRequestInfo(String methodService) {
        String userId = null;
        return new ActionLogDto(methodService, userId);
    }
}
