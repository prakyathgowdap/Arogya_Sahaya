package com.arogyasahaya.viewmodel;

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
public final class VitalViewModel_Factory implements Factory<VitalViewModel> {
  private final Provider<VitalRepository> vitalRepositoryProvider;

  public VitalViewModel_Factory(Provider<VitalRepository> vitalRepositoryProvider) {
    this.vitalRepositoryProvider = vitalRepositoryProvider;
  }

  @Override
  public VitalViewModel get() {
    return newInstance(vitalRepositoryProvider.get());
  }

  public static VitalViewModel_Factory create(Provider<VitalRepository> vitalRepositoryProvider) {
    return new VitalViewModel_Factory(vitalRepositoryProvider);
  }

  public static VitalViewModel newInstance(VitalRepository vitalRepository) {
    return new VitalViewModel(vitalRepository);
  }
}
