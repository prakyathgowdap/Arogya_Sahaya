package com.arogyasahaya;

import android.app.Activity;
import android.app.Service;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.SavedStateHandle;
import androidx.lifecycle.ViewModel;
import com.arogyasahaya.data.dao.AshaEventDao;
import com.arogyasahaya.data.dao.MedicineDao;
import com.arogyasahaya.data.dao.MedicineDoseLogDao;
import com.arogyasahaya.data.dao.UserProfileDao;
import com.arogyasahaya.data.dao.VitalLogDao;
import com.arogyasahaya.data.database.ArogyaDatabase;
import com.arogyasahaya.data.repository.AshaRepository;
import com.arogyasahaya.data.repository.MedicineRepository;
import com.arogyasahaya.data.repository.UserProfileRepository;
import com.arogyasahaya.data.repository.VitalRepository;
import com.arogyasahaya.di.DatabaseModule_ProvideAshaEventDaoFactory;
import com.arogyasahaya.di.DatabaseModule_ProvideDatabaseFactory;
import com.arogyasahaya.di.DatabaseModule_ProvideMedicineDaoFactory;
import com.arogyasahaya.di.DatabaseModule_ProvideMedicineDoseLogDaoFactory;
import com.arogyasahaya.di.DatabaseModule_ProvideUserProfileDaoFactory;
import com.arogyasahaya.di.DatabaseModule_ProvideVitalLogDaoFactory;
import com.arogyasahaya.notifications.AlarmScheduler;
import com.arogyasahaya.ui.MainActivity;
import com.arogyasahaya.ui.SplashActivity;
import com.arogyasahaya.ui.asha.AshaFragment;
import com.arogyasahaya.ui.chat.ChatbotFragment;
import com.arogyasahaya.ui.home.HomeFragment;
import com.arogyasahaya.ui.medicine.AddEditMedicineFragment;
import com.arogyasahaya.ui.medicine.MedicineFragment;
import com.arogyasahaya.ui.onboarding.OnboardingActivity;
import com.arogyasahaya.ui.profile.ProfileFragment;
import com.arogyasahaya.ui.vitals.VitalLogFragment;
import com.arogyasahaya.viewmodel.AshaViewModel;
import com.arogyasahaya.viewmodel.AshaViewModel_HiltModules;
import com.arogyasahaya.viewmodel.HomeViewModel;
import com.arogyasahaya.viewmodel.HomeViewModel_HiltModules;
import com.arogyasahaya.viewmodel.MedicineViewModel;
import com.arogyasahaya.viewmodel.MedicineViewModel_HiltModules;
import com.arogyasahaya.viewmodel.ProfileViewModel;
import com.arogyasahaya.viewmodel.ProfileViewModel_HiltModules;
import com.arogyasahaya.viewmodel.VitalViewModel;
import com.arogyasahaya.viewmodel.VitalViewModel_HiltModules;
import dagger.hilt.android.ActivityRetainedLifecycle;
import dagger.hilt.android.ViewModelLifecycle;
import dagger.hilt.android.internal.builders.ActivityComponentBuilder;
import dagger.hilt.android.internal.builders.ActivityRetainedComponentBuilder;
import dagger.hilt.android.internal.builders.FragmentComponentBuilder;
import dagger.hilt.android.internal.builders.ServiceComponentBuilder;
import dagger.hilt.android.internal.builders.ViewComponentBuilder;
import dagger.hilt.android.internal.builders.ViewModelComponentBuilder;
import dagger.hilt.android.internal.builders.ViewWithFragmentComponentBuilder;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories;
import dagger.hilt.android.internal.lifecycle.DefaultViewModelFactories_InternalFactoryFactory_Factory;
import dagger.hilt.android.internal.managers.ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory;
import dagger.hilt.android.internal.managers.SavedStateHandleHolder;
import dagger.hilt.android.internal.modules.ApplicationContextModule;
import dagger.hilt.android.internal.modules.ApplicationContextModule_ProvideContextFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.IdentifierNameString;
import dagger.internal.KeepFieldType;
import dagger.internal.LazyClassKeyMap;
import dagger.internal.MapBuilder;
import dagger.internal.Preconditions;
import dagger.internal.Provider;
import java.util.Collections;
import java.util.Map;
import java.util.Set;
import javax.annotation.processing.Generated;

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
public final class DaggerArogyaApp_HiltComponents_SingletonC {
  private DaggerArogyaApp_HiltComponents_SingletonC() {
  }

  public static Builder builder() {
    return new Builder();
  }

  public static final class Builder {
    private ApplicationContextModule applicationContextModule;

    private Builder() {
    }

    public Builder applicationContextModule(ApplicationContextModule applicationContextModule) {
      this.applicationContextModule = Preconditions.checkNotNull(applicationContextModule);
      return this;
    }

    public ArogyaApp_HiltComponents.SingletonC build() {
      Preconditions.checkBuilderRequirement(applicationContextModule, ApplicationContextModule.class);
      return new SingletonCImpl(applicationContextModule);
    }
  }

  private static final class ActivityRetainedCBuilder implements ArogyaApp_HiltComponents.ActivityRetainedC.Builder {
    private final SingletonCImpl singletonCImpl;

    private SavedStateHandleHolder savedStateHandleHolder;

    private ActivityRetainedCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ActivityRetainedCBuilder savedStateHandleHolder(
        SavedStateHandleHolder savedStateHandleHolder) {
      this.savedStateHandleHolder = Preconditions.checkNotNull(savedStateHandleHolder);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.ActivityRetainedC build() {
      Preconditions.checkBuilderRequirement(savedStateHandleHolder, SavedStateHandleHolder.class);
      return new ActivityRetainedCImpl(singletonCImpl, savedStateHandleHolder);
    }
  }

  private static final class ActivityCBuilder implements ArogyaApp_HiltComponents.ActivityC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private Activity activity;

    private ActivityCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ActivityCBuilder activity(Activity activity) {
      this.activity = Preconditions.checkNotNull(activity);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.ActivityC build() {
      Preconditions.checkBuilderRequirement(activity, Activity.class);
      return new ActivityCImpl(singletonCImpl, activityRetainedCImpl, activity);
    }
  }

  private static final class FragmentCBuilder implements ArogyaApp_HiltComponents.FragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private Fragment fragment;

    private FragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public FragmentCBuilder fragment(Fragment fragment) {
      this.fragment = Preconditions.checkNotNull(fragment);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.FragmentC build() {
      Preconditions.checkBuilderRequirement(fragment, Fragment.class);
      return new FragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragment);
    }
  }

  private static final class ViewWithFragmentCBuilder implements ArogyaApp_HiltComponents.ViewWithFragmentC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private View view;

    private ViewWithFragmentCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;
    }

    @Override
    public ViewWithFragmentCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.ViewWithFragmentC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewWithFragmentCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl, view);
    }
  }

  private static final class ViewCBuilder implements ArogyaApp_HiltComponents.ViewC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private View view;

    private ViewCBuilder(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
    }

    @Override
    public ViewCBuilder view(View view) {
      this.view = Preconditions.checkNotNull(view);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.ViewC build() {
      Preconditions.checkBuilderRequirement(view, View.class);
      return new ViewCImpl(singletonCImpl, activityRetainedCImpl, activityCImpl, view);
    }
  }

  private static final class ViewModelCBuilder implements ArogyaApp_HiltComponents.ViewModelC.Builder {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private SavedStateHandle savedStateHandle;

    private ViewModelLifecycle viewModelLifecycle;

    private ViewModelCBuilder(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
    }

    @Override
    public ViewModelCBuilder savedStateHandle(SavedStateHandle handle) {
      this.savedStateHandle = Preconditions.checkNotNull(handle);
      return this;
    }

    @Override
    public ViewModelCBuilder viewModelLifecycle(ViewModelLifecycle viewModelLifecycle) {
      this.viewModelLifecycle = Preconditions.checkNotNull(viewModelLifecycle);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.ViewModelC build() {
      Preconditions.checkBuilderRequirement(savedStateHandle, SavedStateHandle.class);
      Preconditions.checkBuilderRequirement(viewModelLifecycle, ViewModelLifecycle.class);
      return new ViewModelCImpl(singletonCImpl, activityRetainedCImpl, savedStateHandle, viewModelLifecycle);
    }
  }

  private static final class ServiceCBuilder implements ArogyaApp_HiltComponents.ServiceC.Builder {
    private final SingletonCImpl singletonCImpl;

    private Service service;

    private ServiceCBuilder(SingletonCImpl singletonCImpl) {
      this.singletonCImpl = singletonCImpl;
    }

    @Override
    public ServiceCBuilder service(Service service) {
      this.service = Preconditions.checkNotNull(service);
      return this;
    }

    @Override
    public ArogyaApp_HiltComponents.ServiceC build() {
      Preconditions.checkBuilderRequirement(service, Service.class);
      return new ServiceCImpl(singletonCImpl, service);
    }
  }

  private static final class ViewWithFragmentCImpl extends ArogyaApp_HiltComponents.ViewWithFragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl;

    private final ViewWithFragmentCImpl viewWithFragmentCImpl = this;

    private ViewWithFragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        FragmentCImpl fragmentCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;
      this.fragmentCImpl = fragmentCImpl;


    }
  }

  private static final class FragmentCImpl extends ArogyaApp_HiltComponents.FragmentC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final FragmentCImpl fragmentCImpl = this;

    private FragmentCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, ActivityCImpl activityCImpl,
        Fragment fragmentParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }

    @Override
    public void injectAshaFragment(AshaFragment ashaFragment) {
    }

    @Override
    public void injectChatbotFragment(ChatbotFragment chatbotFragment) {
    }

    @Override
    public void injectHomeFragment(HomeFragment homeFragment) {
    }

    @Override
    public void injectAddEditMedicineFragment(AddEditMedicineFragment addEditMedicineFragment) {
    }

    @Override
    public void injectMedicineFragment(MedicineFragment medicineFragment) {
    }

    @Override
    public void injectProfileFragment(ProfileFragment profileFragment) {
    }

    @Override
    public void injectVitalLogFragment(VitalLogFragment vitalLogFragment) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return activityCImpl.getHiltInternalFactoryFactory();
    }

    @Override
    public ViewWithFragmentComponentBuilder viewWithFragmentComponentBuilder() {
      return new ViewWithFragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl, fragmentCImpl);
    }
  }

  private static final class ViewCImpl extends ArogyaApp_HiltComponents.ViewC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl;

    private final ViewCImpl viewCImpl = this;

    private ViewCImpl(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
        ActivityCImpl activityCImpl, View viewParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;
      this.activityCImpl = activityCImpl;


    }
  }

  private static final class ActivityCImpl extends ArogyaApp_HiltComponents.ActivityC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ActivityCImpl activityCImpl = this;

    private ActivityCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, Activity activityParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;


    }

    @Override
    public void injectMainActivity(MainActivity mainActivity) {
    }

    @Override
    public void injectSplashActivity(SplashActivity splashActivity) {
    }

    @Override
    public void injectOnboardingActivity(OnboardingActivity onboardingActivity) {
    }

    @Override
    public DefaultViewModelFactories.InternalFactoryFactory getHiltInternalFactoryFactory() {
      return DefaultViewModelFactories_InternalFactoryFactory_Factory.newInstance(getViewModelKeys(), new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl));
    }

    @Override
    public Map<Class<?>, Boolean> getViewModelKeys() {
      return LazyClassKeyMap.<Boolean>of(MapBuilder.<String, Boolean>newMapBuilder(5).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_AshaViewModel, AshaViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_HomeViewModel, HomeViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_MedicineViewModel, MedicineViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_ProfileViewModel, ProfileViewModel_HiltModules.KeyModule.provide()).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_VitalViewModel, VitalViewModel_HiltModules.KeyModule.provide()).build());
    }

    @Override
    public ViewModelComponentBuilder getViewModelComponentBuilder() {
      return new ViewModelCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public FragmentComponentBuilder fragmentComponentBuilder() {
      return new FragmentCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @Override
    public ViewComponentBuilder viewComponentBuilder() {
      return new ViewCBuilder(singletonCImpl, activityRetainedCImpl, activityCImpl);
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_arogyasahaya_viewmodel_VitalViewModel = "com.arogyasahaya.viewmodel.VitalViewModel";

      static String com_arogyasahaya_viewmodel_AshaViewModel = "com.arogyasahaya.viewmodel.AshaViewModel";

      static String com_arogyasahaya_viewmodel_MedicineViewModel = "com.arogyasahaya.viewmodel.MedicineViewModel";

      static String com_arogyasahaya_viewmodel_HomeViewModel = "com.arogyasahaya.viewmodel.HomeViewModel";

      static String com_arogyasahaya_viewmodel_ProfileViewModel = "com.arogyasahaya.viewmodel.ProfileViewModel";

      @KeepFieldType
      VitalViewModel com_arogyasahaya_viewmodel_VitalViewModel2;

      @KeepFieldType
      AshaViewModel com_arogyasahaya_viewmodel_AshaViewModel2;

      @KeepFieldType
      MedicineViewModel com_arogyasahaya_viewmodel_MedicineViewModel2;

      @KeepFieldType
      HomeViewModel com_arogyasahaya_viewmodel_HomeViewModel2;

      @KeepFieldType
      ProfileViewModel com_arogyasahaya_viewmodel_ProfileViewModel2;
    }
  }

  private static final class ViewModelCImpl extends ArogyaApp_HiltComponents.ViewModelC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl;

    private final ViewModelCImpl viewModelCImpl = this;

    private Provider<AshaViewModel> ashaViewModelProvider;

    private Provider<HomeViewModel> homeViewModelProvider;

    private Provider<MedicineViewModel> medicineViewModelProvider;

    private Provider<ProfileViewModel> profileViewModelProvider;

    private Provider<VitalViewModel> vitalViewModelProvider;

    private ViewModelCImpl(SingletonCImpl singletonCImpl,
        ActivityRetainedCImpl activityRetainedCImpl, SavedStateHandle savedStateHandleParam,
        ViewModelLifecycle viewModelLifecycleParam) {
      this.singletonCImpl = singletonCImpl;
      this.activityRetainedCImpl = activityRetainedCImpl;

      initialize(savedStateHandleParam, viewModelLifecycleParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandle savedStateHandleParam,
        final ViewModelLifecycle viewModelLifecycleParam) {
      this.ashaViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 0);
      this.homeViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 1);
      this.medicineViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 2);
      this.profileViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 3);
      this.vitalViewModelProvider = new SwitchingProvider<>(singletonCImpl, activityRetainedCImpl, viewModelCImpl, 4);
    }

    @Override
    public Map<Class<?>, javax.inject.Provider<ViewModel>> getHiltViewModelMap() {
      return LazyClassKeyMap.<javax.inject.Provider<ViewModel>>of(MapBuilder.<String, javax.inject.Provider<ViewModel>>newMapBuilder(5).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_AshaViewModel, ((Provider) ashaViewModelProvider)).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_HomeViewModel, ((Provider) homeViewModelProvider)).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_MedicineViewModel, ((Provider) medicineViewModelProvider)).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_ProfileViewModel, ((Provider) profileViewModelProvider)).put(LazyClassKeyProvider.com_arogyasahaya_viewmodel_VitalViewModel, ((Provider) vitalViewModelProvider)).build());
    }

    @Override
    public Map<Class<?>, Object> getHiltViewModelAssistedMap() {
      return Collections.<Class<?>, Object>emptyMap();
    }

    @IdentifierNameString
    private static final class LazyClassKeyProvider {
      static String com_arogyasahaya_viewmodel_AshaViewModel = "com.arogyasahaya.viewmodel.AshaViewModel";

      static String com_arogyasahaya_viewmodel_MedicineViewModel = "com.arogyasahaya.viewmodel.MedicineViewModel";

      static String com_arogyasahaya_viewmodel_VitalViewModel = "com.arogyasahaya.viewmodel.VitalViewModel";

      static String com_arogyasahaya_viewmodel_HomeViewModel = "com.arogyasahaya.viewmodel.HomeViewModel";

      static String com_arogyasahaya_viewmodel_ProfileViewModel = "com.arogyasahaya.viewmodel.ProfileViewModel";

      @KeepFieldType
      AshaViewModel com_arogyasahaya_viewmodel_AshaViewModel2;

      @KeepFieldType
      MedicineViewModel com_arogyasahaya_viewmodel_MedicineViewModel2;

      @KeepFieldType
      VitalViewModel com_arogyasahaya_viewmodel_VitalViewModel2;

      @KeepFieldType
      HomeViewModel com_arogyasahaya_viewmodel_HomeViewModel2;

      @KeepFieldType
      ProfileViewModel com_arogyasahaya_viewmodel_ProfileViewModel2;
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final ViewModelCImpl viewModelCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          ViewModelCImpl viewModelCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.viewModelCImpl = viewModelCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.arogyasahaya.viewmodel.AshaViewModel 
          return (T) new AshaViewModel(singletonCImpl.ashaRepositoryProvider.get());

          case 1: // com.arogyasahaya.viewmodel.HomeViewModel 
          return (T) new HomeViewModel(singletonCImpl.medicineRepositoryProvider.get(), singletonCImpl.userProfileRepositoryProvider.get(), singletonCImpl.vitalRepositoryProvider.get());

          case 2: // com.arogyasahaya.viewmodel.MedicineViewModel 
          return (T) new MedicineViewModel(singletonCImpl.medicineRepositoryProvider.get(), singletonCImpl.alarmSchedulerProvider.get());

          case 3: // com.arogyasahaya.viewmodel.ProfileViewModel 
          return (T) new ProfileViewModel(singletonCImpl.userProfileRepositoryProvider.get());

          case 4: // com.arogyasahaya.viewmodel.VitalViewModel 
          return (T) new VitalViewModel(singletonCImpl.vitalRepositoryProvider.get());

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ActivityRetainedCImpl extends ArogyaApp_HiltComponents.ActivityRetainedC {
    private final SingletonCImpl singletonCImpl;

    private final ActivityRetainedCImpl activityRetainedCImpl = this;

    private Provider<ActivityRetainedLifecycle> provideActivityRetainedLifecycleProvider;

    private ActivityRetainedCImpl(SingletonCImpl singletonCImpl,
        SavedStateHandleHolder savedStateHandleHolderParam) {
      this.singletonCImpl = singletonCImpl;

      initialize(savedStateHandleHolderParam);

    }

    @SuppressWarnings("unchecked")
    private void initialize(final SavedStateHandleHolder savedStateHandleHolderParam) {
      this.provideActivityRetainedLifecycleProvider = DoubleCheck.provider(new SwitchingProvider<ActivityRetainedLifecycle>(singletonCImpl, activityRetainedCImpl, 0));
    }

    @Override
    public ActivityComponentBuilder activityComponentBuilder() {
      return new ActivityCBuilder(singletonCImpl, activityRetainedCImpl);
    }

    @Override
    public ActivityRetainedLifecycle getActivityRetainedLifecycle() {
      return provideActivityRetainedLifecycleProvider.get();
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final ActivityRetainedCImpl activityRetainedCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, ActivityRetainedCImpl activityRetainedCImpl,
          int id) {
        this.singletonCImpl = singletonCImpl;
        this.activityRetainedCImpl = activityRetainedCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // dagger.hilt.android.ActivityRetainedLifecycle 
          return (T) ActivityRetainedComponentManager_LifecycleModule_ProvideActivityRetainedLifecycleFactory.provideActivityRetainedLifecycle();

          default: throw new AssertionError(id);
        }
      }
    }
  }

  private static final class ServiceCImpl extends ArogyaApp_HiltComponents.ServiceC {
    private final SingletonCImpl singletonCImpl;

    private final ServiceCImpl serviceCImpl = this;

    private ServiceCImpl(SingletonCImpl singletonCImpl, Service serviceParam) {
      this.singletonCImpl = singletonCImpl;


    }
  }

  private static final class SingletonCImpl extends ArogyaApp_HiltComponents.SingletonC {
    private final ApplicationContextModule applicationContextModule;

    private final SingletonCImpl singletonCImpl = this;

    private Provider<ArogyaDatabase> provideDatabaseProvider;

    private Provider<AshaRepository> ashaRepositoryProvider;

    private Provider<MedicineRepository> medicineRepositoryProvider;

    private Provider<UserProfileRepository> userProfileRepositoryProvider;

    private Provider<VitalRepository> vitalRepositoryProvider;

    private Provider<AlarmScheduler> alarmSchedulerProvider;

    private SingletonCImpl(ApplicationContextModule applicationContextModuleParam) {
      this.applicationContextModule = applicationContextModuleParam;
      initialize(applicationContextModuleParam);

    }

    private AshaEventDao ashaEventDao() {
      return DatabaseModule_ProvideAshaEventDaoFactory.provideAshaEventDao(provideDatabaseProvider.get());
    }

    private MedicineDao medicineDao() {
      return DatabaseModule_ProvideMedicineDaoFactory.provideMedicineDao(provideDatabaseProvider.get());
    }

    private MedicineDoseLogDao medicineDoseLogDao() {
      return DatabaseModule_ProvideMedicineDoseLogDaoFactory.provideMedicineDoseLogDao(provideDatabaseProvider.get());
    }

    private UserProfileDao userProfileDao() {
      return DatabaseModule_ProvideUserProfileDaoFactory.provideUserProfileDao(provideDatabaseProvider.get());
    }

    private VitalLogDao vitalLogDao() {
      return DatabaseModule_ProvideVitalLogDaoFactory.provideVitalLogDao(provideDatabaseProvider.get());
    }

    @SuppressWarnings("unchecked")
    private void initialize(final ApplicationContextModule applicationContextModuleParam) {
      this.provideDatabaseProvider = DoubleCheck.provider(new SwitchingProvider<ArogyaDatabase>(singletonCImpl, 1));
      this.ashaRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<AshaRepository>(singletonCImpl, 0));
      this.medicineRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<MedicineRepository>(singletonCImpl, 2));
      this.userProfileRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<UserProfileRepository>(singletonCImpl, 3));
      this.vitalRepositoryProvider = DoubleCheck.provider(new SwitchingProvider<VitalRepository>(singletonCImpl, 4));
      this.alarmSchedulerProvider = DoubleCheck.provider(new SwitchingProvider<AlarmScheduler>(singletonCImpl, 5));
    }

    @Override
    public void injectArogyaApp(ArogyaApp arogyaApp) {
    }

    @Override
    public Set<Boolean> getDisableFragmentGetContextFix() {
      return Collections.<Boolean>emptySet();
    }

    @Override
    public ActivityRetainedComponentBuilder retainedComponentBuilder() {
      return new ActivityRetainedCBuilder(singletonCImpl);
    }

    @Override
    public ServiceComponentBuilder serviceComponentBuilder() {
      return new ServiceCBuilder(singletonCImpl);
    }

    private static final class SwitchingProvider<T> implements Provider<T> {
      private final SingletonCImpl singletonCImpl;

      private final int id;

      SwitchingProvider(SingletonCImpl singletonCImpl, int id) {
        this.singletonCImpl = singletonCImpl;
        this.id = id;
      }

      @SuppressWarnings("unchecked")
      @Override
      public T get() {
        switch (id) {
          case 0: // com.arogyasahaya.data.repository.AshaRepository 
          return (T) new AshaRepository(singletonCImpl.ashaEventDao());

          case 1: // com.arogyasahaya.data.database.ArogyaDatabase 
          return (T) DatabaseModule_ProvideDatabaseFactory.provideDatabase(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          case 2: // com.arogyasahaya.data.repository.MedicineRepository 
          return (T) new MedicineRepository(singletonCImpl.medicineDao(), singletonCImpl.medicineDoseLogDao());

          case 3: // com.arogyasahaya.data.repository.UserProfileRepository 
          return (T) new UserProfileRepository(singletonCImpl.userProfileDao());

          case 4: // com.arogyasahaya.data.repository.VitalRepository 
          return (T) new VitalRepository(singletonCImpl.vitalLogDao());

          case 5: // com.arogyasahaya.notifications.AlarmScheduler 
          return (T) new AlarmScheduler(ApplicationContextModule_ProvideContextFactory.provideContext(singletonCImpl.applicationContextModule));

          default: throw new AssertionError(id);
        }
      }
    }
  }
}
