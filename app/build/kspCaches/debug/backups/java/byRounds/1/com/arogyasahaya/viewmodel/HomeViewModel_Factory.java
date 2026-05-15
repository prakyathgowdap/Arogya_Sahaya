package com.arogyasahaya.viewmodel;

import com.arogyasahaya.data.repository.MedicineRepository;
import com.arogyasahaya.data.repository.UserProfileRepository;
import com.arogyasahaya.data.repository.VitalRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class HomeViewModel_Factory implements Factory<HomeViewModel> {
  private final Provider<MedicineRepository> medicineRepositoryProvider;

  private final Provider<UserProfileRepository> profileRepositoryProvider;

  private final Provider<VitalRepository> vitalRepositoryProvider;

  public HomeViewModel_Factory(Provider<MedicineRepository> medicineRepositoryProvider,
      Provider<UserProfileRepository> profileRepositoryProvider,
      Provider<VitalRepository> vitalRepositoryProvider) {
    this.medicineRepositoryProvider = medicineRepositoryProvider;
    this.profileRepositoryProvider = profileRepositoryProvider;
    this.vitalRepositoryProvider = vitalRepositoryProvider;
  }

  @Override
  public HomeViewModel get() {
    return newInstance(medicineRepositoryProvider.get(), profileRepositoryProvider.get(), vitalRepositoryProvider.get());
  }

  public static HomeViewModel_Factory create(
      Provider<MedicineRepository> medicineRepositoryProvider,
      Provider<UserProfileRepository> profileRepositoryProvider,
      Provider<VitalRepository> vitalRepositoryProvider) {
    return new HomeViewModel_Factory(medicineRepositoryProvider, profileRepositoryProvider, vitalRepositoryProvider);
  }

  public static HomeViewModel newInstance(MedicineRepository medicineRepository,
      UserProfileRepository profileRepository, VitalRepository vitalRepository) {
    return new HomeViewModel(medicineRepository, profileRepository, vitalRepository);
  }
}
