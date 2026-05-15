package com.arogyasahaya.di;

import com.arogyasahaya.data.dao.MedicineDoseLogDao;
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
public final class DatabaseModule_ProvideMedicineDoseLogDaoFactory implements Factory<MedicineDoseLogDao> {
  private final Provider<ArogyaDatabase> dbProvider;

  public DatabaseModule_ProvideMedicineDoseLogDaoFactory(Provider<ArogyaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MedicineDoseLogDao get() {
    return provideMedicineDoseLogDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideMedicineDoseLogDaoFactory create(
      Provider<ArogyaDatabase> dbProvider) {
    return new DatabaseModule_ProvideMedicineDoseLogDaoFactory(dbProvider);
  }

  public static MedicineDoseLogDao provideMedicineDoseLogDao(ArogyaDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMedicineDoseLogDao(db));
  }
}
