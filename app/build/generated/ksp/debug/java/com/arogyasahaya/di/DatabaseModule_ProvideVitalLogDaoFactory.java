package com.arogyasahaya.di;

import com.arogyasahaya.data.dao.VitalLogDao;
import com.arogyasahaya.data.database.ArogyaDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class DatabaseModule_ProvideVitalLogDaoFactory implements Factory<VitalLogDao> {
  private final Provider<ArogyaDatabase> dbProvider;

  public DatabaseModule_ProvideVitalLogDaoFactory(Provider<ArogyaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public VitalLogDao get() {
    return provideVitalLogDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideVitalLogDaoFactory create(
      Provider<ArogyaDatabase> dbProvider) {
    return new DatabaseModule_ProvideVitalLogDaoFactory(dbProvider);
  }

  public static VitalLogDao provideVitalLogDao(ArogyaDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideVitalLogDao(db));
  }
}
