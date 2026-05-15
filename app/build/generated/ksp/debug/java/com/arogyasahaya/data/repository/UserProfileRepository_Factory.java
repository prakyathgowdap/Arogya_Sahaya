package com.arogyasahaya.data.repository;

import com.arogyasahaya.data.dao.UserProfileDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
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
public final class UserProfileRepository_Factory implements Factory<UserProfileRepository> {
  private final Provider<UserProfileDao> profileDaoProvider;

  public UserProfileRepository_Factory(Provider<UserProfileDao> profileDaoProvider) {
    this.profileDaoProvider = profileDaoProvider;
  }

  @Override
  public UserProfileRepository get() {
    return newInstance(profileDaoProvider.get());
  }

  public static UserProfileRepository_Factory create(Provider<UserProfileDao> profileDaoProvider) {
    return new UserProfileRepository_Factory(profileDaoProvider);
  }

  public static UserProfileRepository newInstance(UserProfileDao profileDao) {
    return new UserProfileRepository(profileDao);
  }
}
