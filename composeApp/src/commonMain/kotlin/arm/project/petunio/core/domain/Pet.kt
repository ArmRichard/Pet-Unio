package arm.project.petunio.core.domain

data class Pet(
    val id: String,
    val name: String,
    val birthDate: String? = null,
    val species: String,
    val status: Status = Status.Healthy,
    val pictureURL: String? = null
)
