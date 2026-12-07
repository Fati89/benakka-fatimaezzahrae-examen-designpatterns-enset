package benakka.aspects;

import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.context.annotation.EnableAspectJAutoProxy;
import org.springframework.stereotype.Component;

import java.util.logging.Logger;

@Component
@Aspect
@EnableAspectJAutoProxy
public class LogAspect {

    Logger logger=Logger.getLogger(LogAspect.class.getName());
    @Around("@annotation(benakka.aspects.Log)")
    public Object log(ProceedingJoinPoint proceedingJoinPoint) throws Throwable {

        String methode = proceedingJoinPoint.getSignature().getName();
        logger.info("Appel de la méthode : " + methode);
        try {
            Object result = proceedingJoinPoint.proceed();
            logger.info("Méthode " + methode + " : SUCCÈS");
            return result;

        } catch (Exception e) {
            logger.info("Méthode " + methode + " : EXCEPTION - " + e.getMessage());
            throw e;
        }
    }
}