package arm.project.petunio.family.data

import arm.project.petunio.core.data.Resource
import arm.project.petunio.core.domain.Family
import arm.project.petunio.core.domain.FamilyMember
import arm.project.petunio.core.domain.MemberRole
import arm.project.petunio.core.domain.Note
import arm.project.petunio.core.domain.Pet
import kotlinx.coroutines.flow.Flow

interface FamilyRepository {

    suspend fun getFamily(familyId: String): Resource<Family>
    suspend fun getPets(familyId: String): Resource<List<Pet>>
    suspend fun getNotes(familyId: String): Resource<List<Note>>
    suspend fun getNotesForPet(petId: String): Resource<List<Note>>

    suspend fun createFamily(family: Family): Resource<Family>
    suspend fun updateFamily(family: Family): Resource<Family>
    suspend fun deleteFamily(familyId: String): Resource<Boolean>

    suspend fun addPet(familyId: String, pet: Pet): Resource<Boolean>
    suspend fun updatePet(pet: Pet): Resource<Pet>
    suspend fun removePet(petId: String): Resource<Boolean>

    suspend fun addMember(familyId: String, member: FamilyMember): Resource<Boolean>
    suspend fun updateMemberRole(familyId: String, userId: String, role: MemberRole): Resource<FamilyMember>
    suspend fun removeMember(familyId: String, userId: String): Resource<Boolean>

    fun observeFamily(familyId: String): Flow<Family>
}

expect fun provideFamilyRepository(): FamilyRepository