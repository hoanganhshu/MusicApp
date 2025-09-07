import kotlinx.serialization.Serializable

@Serializable

data class DataComment(
    val userName: String,
    val message: String,
    val time: Long = System.currentTimeMillis()
)
