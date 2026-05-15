package com.arogyasahaya.viewmodel;

import com.arogyasahaya.data.repository.UserProfileRepository;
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
public final class ProfileViewModel_Factory implements Factory<ProfileViewModel> {
  private final Provider<UserProfileRepository> profileRepositoryProvider;

  public ProfileViewModel_Factory(Provider<UserProfileRepository> profileRepositoryProvider) {
    this.profileRepositoryProvider = profileRepositoryProvider;
  }

  @Override
  public ProfileViewModel get() {
    return newInstance(profileRepositoryProvider.get());
  }

  public static ProfileViewModel_Factory create(
      Provider<UserProfileRepository> profileRepositoryProvider) {
    return new ProfileViewModel_Factory(profileRepositoryProvider);
  }

  public static ProfileViewModel newInstance(UserProfileRepository profileRepository) {
    return new ProfileViewModel(profileRepository);
  }
}
