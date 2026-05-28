package re.edu.hackathon.aop;

import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* re.edu.hackathon.service.*.*(..))")
    public void serviceLog() {
    }

    @Before("serviceLog()")
    public void writeLog(org.aspectj.lang.JoinPoint joinPoint) {
        logger.info("Phương thức : {} - Gọi với tham số: {}",
                joinPoint.getSignature().getName(),
                java.util.Arrays.toString(joinPoint.getArgs()));
    }

}
