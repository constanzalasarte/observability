package observability.service
import org.slf4j.LoggerFactory
import org.springframework.http.ResponseEntity
import org.springframework.web.bind.annotation.*

@RestController
class Controller(private val service: ServiceLogic) {
    private val log = LoggerFactory.getLogger(Controller::class.java)

    @GetMapping("service")
    fun getErrorAtThe5thRequest(): ResponseEntity<String> {
        log.info("Logging from the observability controller")
        return this.service.getErrorAtThe5thRequest()
    }
    @GetMapping("throw-exception")
    fun throwException(): ResponseEntity<String> {
        log.info("Calling throw-exception of service")
        return this.service.throwException()
    }
}
