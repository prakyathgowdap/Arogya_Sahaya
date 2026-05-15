package com.arogyasahaya.data.repository;

import com.arogyasahaya.data.dao.AshaEventDao;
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
public final class AshaRepository_Factory implements Factory<AshaRepository> {
  private final Provider<AshaEventDao> ashaEventDaoProvider;

  public AshaRepository_Factory(Provider<AshaEventDao> ashaEventDaoProvider) {
    this.ashaEventDaoProvider = ashaEventDaoProvider;
  }

  @Override
  public AshaRepository get() {
    return newInstance(ashaEventDaoProvider.get());
  }

  public static AshaRepository_Factory create(Provider<AshaEventDao> ashaEventDaoProvider) {
    return new AshaRepository_Factory(ashaEventDaoProvider);
  }

  public static AshaRepository newInstance(AshaEventDao ashaEventDao) {
    return new AshaRepository(ashaEventDao);
  }
}
