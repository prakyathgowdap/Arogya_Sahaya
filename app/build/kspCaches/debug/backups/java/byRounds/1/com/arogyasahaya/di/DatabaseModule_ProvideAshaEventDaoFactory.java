package com.arogyasahaya.di;

import com.arogyasahaya.data.dao.AshaEventDao;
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
public final class DatabaseModule_ProvideAshaEventDaoFactory implements Factory<AshaEventDao> {
  private final Provider<ArogyaDatabase> dbProvider;

  public DatabaseModule_ProvideAshaEventDaoFactory(Provider<ArogyaDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public AshaEventDao get() {
    return provideAshaEventDao(dbProvider.get());
  }

  public static DatabaseModule_ProvideAshaEventDaoFactory create(
      Provider<ArogyaDatabase> dbProvider) {
    return new DatabaseModule_ProvideAshaEventDaoFactory(dbProvider);
  }

  public static AshaEventDao provideAshaEventDao(ArogyaDatabase db) {
    return Preconditions.checkNotNullFromProvides(DatabaseModule.INSTANCE.provideAshaEventDao(db));
  }
}
