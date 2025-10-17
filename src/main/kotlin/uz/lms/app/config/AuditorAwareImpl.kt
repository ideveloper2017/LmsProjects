package uz.lms.app.config

import org.springframework.data.domain.AuditorAware
import org.springframework.security.core.Authentication
import org.springframework.security.core.context.SecurityContextHolder
import org.springframework.stereotype.Component
import uz.lms.app.entity.user.User
import java.util.*

@Component("auditorAwareImpl")
class AuditorAwareImpl : AuditorAware<String> {

    override fun getCurrentAuditor(): Optional<String> {
        val authentication: Authentication? = SecurityContextHolder.getContext().authentication

        if (authentication == null || !authentication.isAuthenticated) {
            return Optional.of("system")
        }

        val principal = authentication.principal

        return if (principal is User) {
            Optional.of(principal.username)
        } else {
            Optional.of("system")
        }
    }
}
