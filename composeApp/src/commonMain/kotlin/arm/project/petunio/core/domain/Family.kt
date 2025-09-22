package arm.project.petunio.core.domain

data class Family(
    val id: String,
    val name: String,
    val createdAt: String? = null,
    val members: List<FamilyMember>,
    val pets: List<Pet>
)
