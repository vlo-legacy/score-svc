package vn.f19.vlo.app.service;

import lombok.AllArgsConstructor;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.stereotype.Component;
import vn.f19.vlo.app.client.kafka.KafkaProducerService;
import vn.f19.vlo.app.domain.dto.ActionLogDto;
import vn.f19.vlo.app.domain.payload.request.PhoneRequest;
import vn.f19.vlo.fw.log.PayloadDto;
import vn.f19.vlo.fw.utils.RequestUtils;

@Aspect
@Component
@AllArgsConstructor
public class ActionLogAspect {
    private final KafkaProducerService kafkaProducer;
    private final RequestUtils requestUtils;

    @Pointcut("execution(* vn.f19.vlo.app.service..*(..))")
    public void saveMethod() {
    }

    @AfterReturning(pointcut = "saveMethod()", returning = "returnValue")
    public void saveLog(JoinPoint joinPoint, Object returnValue) {
        String methodName = joinPoint.getSignature().getName();
        ActionLogDto actionLogDto = requestUtils.getRequestInfo(methodName);
        Object[] args = joinPoint.getArgs();
        if (args != null && args.length > 0 && args[0] instanceof PhoneRequest || args[0] instanceof PhoneRequest) {
            actionLogDto.setPhone(((PhoneRequest) args[0]).getPhone());
            actionLogDto.setDetails(new PayloadDto(args[0], returnValue));
        } else {
            actionLogDto.setDetails(new PayloadDto(null, returnValue));
        }
        kafkaProducer.sendActionLog(actionLogDto);
    }

}
