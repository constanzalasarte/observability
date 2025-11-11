package observability.service
import observability.expection.NotFoundException
import org.slf4j.LoggerFactory
import org.springframework.http.HttpStatus
import org.springframework.http.ResponseEntity
import org.springframework.stereotype.Service

@Service
class ServiceLogic {
    private val log = LoggerFactory.getLogger(ServiceLogic::class.java)
    private var qtyOfRequest = 0

    fun getErrorAtThe5thRequest(): ResponseEntity<String> {
        qtyOfRequest += 1
        if(qtyOfRequest % 5 == 0) {
            log.info("Returning not found response")
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("Error occurred")
        }
        return ResponseEntity.ok().build()
    }
    fun throwException(): ResponseEntity<String> {
        log.error("Throwing exception")
        throw NotFoundException("Not found")
    }
}