package martinezruiz.javier.teatrocallejero.ui;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import martinezruiz.javier.teatrocallejero.persistence.FireBaseRepositoryImp;
import martinezruiz.javier.teatrocallejero.persistence.LocationsRepository;

public class ViewModelFactory implements ViewModelProvider.Factory {
    private final FireBaseRepositoryImp repository;
    private final LocationsRepository locationsRepository;

    public ViewModelFactory(FireBaseRepositoryImp repository, LocationsRepository locationsRepository) {
        this.repository = repository;
        this.locationsRepository = locationsRepository;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {
        if (modelClass.isAssignableFrom(OngoingViewModel.class)) {
            return (T) new OngoingViewModel(repository, locationsRepository);
        }
        throw new IllegalArgumentException("Unknown ViewModel class");
    }
}
