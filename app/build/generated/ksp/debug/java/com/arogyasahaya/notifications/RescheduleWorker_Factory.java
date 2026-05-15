package com.arogyasahaya.notifications;

import android.content.Context;
import androidx.work.WorkerParameters;
import com.arogyasahaya.data.repository.MedicineRepository;
import dagger.internal.DaggerGenerated;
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
public final class RescheduleWorker_Factory {
  private final Provider<MedicineRepository> medicineRepositoryProvider;

  private final Provider<AlarmScheduler> alarmSchedulerProvider;

  public RescheduleWorker_Factory(Provider<MedicineRepository> medicineRepositoryProvider,
      Provider<AlarmScheduler> alarmSchedulerProvider) {
    this.medicineRepositoryProvider = medicineRepositoryProvider;
    this.alarmSchedulerProvider = alarmSchedulerProvider;
  }

  public RescheduleWorker get(Context context, WorkerParameters workerParams) {
    return newInstance(context, workerParams, medicineRepositoryProvider.get(), alarmSchedulerProvider.get());
  }

  public static RescheduleWorker_Factory create(
      Provider<MedicineRepository> medicineRepositoryProvider,
      Provider<AlarmScheduler> alarmSchedulerProvider) {
    return new RescheduleWorker_Factory(medicineRepositoryProvider, alarmSchedulerProvider);
  }

  public static RescheduleWorker newInstance(Context context, WorkerParameters workerParams,
      MedicineRepository medicineRepository, AlarmScheduler alarmScheduler) {
    return new RescheduleWorker(context, workerParams, medicineRepository, alarmScheduler);
  }
}
