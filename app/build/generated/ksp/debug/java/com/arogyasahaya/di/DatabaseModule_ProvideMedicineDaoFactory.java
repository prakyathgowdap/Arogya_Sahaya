package com.arogyasahaya.di;

import com.arogyasahaya.data.dao.MedicineDao;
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
public final class DatabaseModule_ProvideMedicineDaoFactory implements Factory<MedicineDao> {
  private final Provider<ArogyaDatabase> dbProvider;

  public DatabaseModule_ProvideMedicineDaoFactory(Provider<ArogyaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public MedicineDao get() {
    return provideMedicineDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideMedicineDaoFactory create(
      Provider<ArogyaDatabase> dbProvider) {
    return new DatabaseModule_ProvideMedicineDaoFactory(dbProvider);
  }

  public static MedicineDao provideMedicineDao(ArogyaDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideMedicineDao(db));
  }
}
