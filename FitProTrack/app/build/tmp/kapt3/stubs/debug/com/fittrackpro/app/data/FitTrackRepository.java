package com.fittrackpro.app.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\n\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rJ\u0012\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u000fJ\u0012\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000fJ\u001a\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u001a\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00100\u000f2\u0006\u0010\u0016\u001a\u00020\u0014J\"\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000f2\u0006\u0010\u0016\u001a\u00020\u00142\u0006\u0010\u0018\u001a\u00020\u0014J\u001a\u0010\u0019\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\f0\u00100\u000f2\u0006\u0010\u0013\u001a\u00020\u0014J\u0016\u0010\u001a\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\fH\u0086@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001c"}, d2 = {"Lcom/fittrackpro/app/data/FitTrackRepository;", "", "dao", "Lcom/fittrackpro/app/data/FitTrackDao;", "(Lcom/fittrackpro/app/data/FitTrackDao;)V", "deleteBodyWeight", "", "bodyWeightEntry", "Lcom/fittrackpro/app/data/BodyWeightEntry;", "(Lcom/fittrackpro/app/data/BodyWeightEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWorkout", "workoutEntry", "Lcom/fittrackpro/app/data/WorkoutEntry;", "(Lcom/fittrackpro/app/data/WorkoutEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBodyWeights", "Landroidx/lifecycle/LiveData;", "", "getAllWorkouts", "getBodyWeightsByDate", "date", "", "getBodyWeightsSince", "startDate", "getWorkoutsBetweenDates", "endDate", "getWorkoutsByDate", "insertBodyWeight", "insertWorkout", "app_debug"})
public final class FitTrackRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.fittrackpro.app.data.FitTrackDao dao = null;
    
    public FitTrackRepository(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.FitTrackDao dao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getAllWorkouts() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getWorkoutsByDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getWorkoutsBetweenDates(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertWorkout(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.WorkoutEntry workoutEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteWorkout(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.WorkoutEntry workoutEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.BodyWeightEntry>> getAllBodyWeights() {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.BodyWeightEntry>> getBodyWeightsByDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date) {
        return null;
    }
    
    @org.jetbrains.annotations.NotNull()
    public final androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.BodyWeightEntry>> getBodyWeightsSince(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertBodyWeight(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.BodyWeightEntry bodyWeightEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteBodyWeight(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.BodyWeightEntry bodyWeightEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}