package com.arogyasahaya.data.repository;

import com.arogyasahaya.data.dao.MedicineDao;
import com.arogyasahaya.data.dao.MedicineDoseLogDao;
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
public final class MedicineRepository_Factory implements Factory<MedicineRepository> {
  private final Provider<MedicineDao> medicineDaoProvider;

  private final Provider<MedicineDoseLogDao> doseLogDaoProvider;

  public MedicineRepository_Factory(Provider<MedicineDao> medicineDaoProvider,
      Provider<MedicineDoseLogDao> doseLogDaoProvider) {
    this.medicineDaoProvider = medicineDaoProvider;
    this.doseLogDaoProvider = doseLogDaoProvider;
  }

  @Override
  public MedicineRepository get() {
    return newInstance(medicineDaoProvider.get(), doseLogDaoProvider.get());
  }

  public static MedicineRepository_Factory create(Provider<MedicineDao> medicineDaoProvider,
      Provider<MedicineDoseLogDao> doseLogDaoProvider) {
    return new MedicineRepository_Factory(medicineDaoProvider, doseLogDaoProvider);
  }

  public static MedicineRepository newInstance(MedicineDao medicineDao,
      MedicineDoseLogDao doseLogDao) {
    return new MedicineRepository(medicineDao, doseLogDao);
  }
}
