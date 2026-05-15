package com.arogyasahaya.data.repository;

import com.arogyasahaya.data.dao.VitalLogDao;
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
public final class VitalRepository_Factory implements Factory<VitalRepository> {
  private final Provider<VitalLogDao> vitalLogDaoProvider;

  public VitalRepository_Factory(Provider<VitalLogDao> vitalLogDaoProvider) {
    this.vitalLogDaoProvider = vitalLogDaoProvider;
  }

  @Override
  public VitalRepository get() {
    return newInstance(vitalLogDaoProvider.get());
  }

  public static VitalRepository_Factory create(Provider<VitalLogDao> vitalLogDaoProvider) {
    return new VitalRepository_Factory(vitalLogDaoProvider);
  }

  public static VitalRepository newInstance(VitalLogDao vitalLogDao) {
    return new VitalRepository(vitalLogDao);
  }
}
