package com.fittrackpro.app.data;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\b\bg\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\nJ\u0014\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\fH\'J\u0014\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\fH\'J\u001c\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f2\u0006\u0010\u0010\u001a\u00020\u0011H\'J\u001c\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\r0\f2\u0006\u0010\u0013\u001a\u00020\u0011H\'J$\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\f2\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0011H\'J\u001c\u0010\u0016\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\r0\f2\u0006\u0010\u0010\u001a\u00020\u0011H\'J\u0016\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a7@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0018\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a7@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u0019"}, d2 = {"Lcom/fittrackpro/app/data/FitTrackDao;", "", "deleteBodyWeight", "", "bodyWeightEntry", "Lcom/fittrackpro/app/data/BodyWeightEntry;", "(Lcom/fittrackpro/app/data/BodyWeightEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteWorkout", "workoutEntry", "Lcom/fittrackpro/app/data/WorkoutEntry;", "(Lcom/fittrackpro/app/data/WorkoutEntry;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBodyWeights", "Landroidx/lifecycle/LiveData;", "", "getAllWorkouts", "getBodyWeightsByDate", "date", "", "getBodyWeightsSince", "startDate", "getWorkoutsBetweenDates", "endDate", "getWorkoutsByDate", "insertBodyWeight", "insertWorkout", "app_debug"})
@androidx.room.Dao()
public abstract interface FitTrackDao {
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertWorkout(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.WorkoutEntry workoutEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteWorkout(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.WorkoutEntry workoutEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM workout_entries ORDER BY date DESC, id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getAllWorkouts();
    
    @androidx.room.Query(value = "SELECT * FROM workout_entries WHERE date = :date ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getWorkoutsByDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date);
    
    @androidx.room.Query(value = "SELECT * FROM workout_entries WHERE date BETWEEN :startDate AND :endDate ORDER BY date DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.WorkoutEntry>> getWorkoutsBetweenDates(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate, @org.jetbrains.annotations.NotNull()
    java.lang.String endDate);
    
    @androidx.room.Insert(onConflict = 1)
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object insertBodyWeight(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.BodyWeightEntry bodyWeightEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Delete()
    @org.jetbrains.annotations.Nullable()
    public abstract java.lang.Object deleteBodyWeight(@org.jetbrains.annotations.NotNull()
    com.fittrackpro.app.data.BodyWeightEntry bodyWeightEntry, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion);
    
    @androidx.room.Query(value = "SELECT * FROM body_weight_entries ORDER BY date DESC, id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.BodyWeightEntry>> getAllBodyWeights();
    
    @androidx.room.Query(value = "SELECT * FROM body_weight_entries WHERE date = :date ORDER BY id DESC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.BodyWeightEntry>> getBodyWeightsByDate(@org.jetbrains.annotations.NotNull()
    java.lang.String date);
    
    @androidx.room.Query(value = "SELECT * FROM body_weight_entries WHERE date >= :startDate ORDER BY date ASC, id ASC")
    @org.jetbrains.annotations.NotNull()
    public abstract androidx.lifecycle.LiveData<java.util.List<com.fittrackpro.app.data.BodyWeightEntry>> getBodyWeightsSince(@org.jetbrains.annotations.NotNull()
    java.lang.String startDate);
}