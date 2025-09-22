package arm.project.petunio.family.data

class AndroidFamilyRepository: FamilyRepository {

}

actual fun provideFamilyRepository(): FamilyRepository = AndroidFamilyRepository()