import kotlinx.datetime.Instant
import kotlinx.serialization.Serializable

@Serializable
data class DataFollow(
    val user_id: String,
    val target_id: Long,
    val target_type: String,
    val followed_at: Instant? = null
)
