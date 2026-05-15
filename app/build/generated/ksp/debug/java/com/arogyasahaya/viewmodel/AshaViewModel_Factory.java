package com.arogyasahaya.viewmodel;

import com.arogyasahaya.data.repository.AshaRepository;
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
public final class AshaViewModel_Factory implements Factory<AshaViewModel> {
  private final Provider<AshaRepository> ashaRepositoryProvider;

  public AshaViewModel_Factory(Provider<AshaRepository> ashaRepositoryProvider) {
    this.ashaRepositoryProvider = ashaRepositoryProvider;
  }

  @Override
  public AshaViewModel get() {
    return newInstance(ashaRepositoryProvider.get());
  }

  public static AshaViewModel_Factory create(Provider<AshaRepository> ashaRepositoryProvider) {
    return new AshaViewModel_Factory(ashaRepositoryProvider);
  }

  public static AshaViewModel newInstance(AshaRepository ashaRepository) {
    return new AshaViewModel(ashaRepository);
  }
}
