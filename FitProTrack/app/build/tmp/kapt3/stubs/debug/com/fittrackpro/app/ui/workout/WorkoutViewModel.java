package com.fittrackpro.app.ui.workout;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J&\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0014\u001a\u00020\u0015J\u000e\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0017\u001a\u00020\nR\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0018"}, d2 = {"Lcom/fittrackpro/app/ui/workout/WorkoutViewModel;", "Landroidx/lifecycle/AndroidViewModel;", "application", "Landroid/app/Application;", "(Landroid/app/Application;)V", "repository", "Lcom/fittrackpro/app/data/FitTrackRepository;", "todayWorkouts", "Landroidx/lifecycle/LiveData;", "", "Lcom/fittrackpro/app/data/WorkoutEntry;", "getTodayWorkouts", "()Landroidx/lifecycle/LiveData;", "addWorkout", "", "exerciseName", "", "sets", "", "reps", "weightKg", "", "deleteWorkout", "workoutEntry", "app_debug"})
public final class WorkoutViewModel extends androidx.lifecycle.AndroidViewModel {
    @org.jetbrains.annotations.NotNull()
    private final com.fittrackpro.app.data.FitTrackRepository repository = null;
    @org.jetbrains.annotations.NotNull()
    private final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> todayWorkouts = null;
    
    public WorkoutViewModel(@org.jetbrains.annotations.NotNull()
    android.app.Application application) {
        super(null);
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getTodayWorkouts() {
        return null;
    }
    
    public final void addWorkout(@org.jetbrains.annotations.NotNull()
    java.lang.String exerciseName, int sets, int reps, double weightKg) {
    }
    
    public final void deleteWorkout(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.WorkoutEntry workoutEntry) {
    }
}