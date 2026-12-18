package com.factory.nutrilensaimacrotracker.viewmodel

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.factory.nutrilensaimacrotracker.NutriLensApp
import com.factory.nutrilensaimacrotracker.data.database.DailyTotals
import com.factory.nutrilensaimacrotracker.data.model.DailyGoal
import com.factory.nutrilensaimacrotracker.data.model.FoodEntry
import com.factory.nutrilensaimacrotracker.data.model.computeStreak
import com.factory.nutrilensaimacrotracker.data.repository.FoodRepository
import com.factory.nutrilensaimacrotracker.data.repository.GoalRepository
import kotlinx.coroutines.ExperimentalCoroutinesApi
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch
import java.time.Clock
import java.time.LocalDate
import java.time.format.DateTimeFormatter

@OptIn(ExperimentalCoroutinesApi::class)
class HomeViewModel(
    application: Application,
    private val clock: Clock
) : AndroidViewModel(application) {

    // Used by the default ViewModel factory, which looks up an (Application) constructor.
    constructor(application: Application) : this(application, Clock.systemDefaultZone())

    private val database = (application as NutriLensApp).database
    private val foodRepository = FoodRepository(database.foodEntryDao())
    private val goalRepository = GoalRepository(database.dailyGoalDao())

    private val currentDate = MutableStateFlow(today())

    val todayEntries: StateFlow<List<FoodEntry>> = currentDate
        .flatMapLatest { foodRepository.getFoodEntriesForDate(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val todayTotals: StateFlow<DailyTotals> = currentDate
        .flatMapLatest { foodRepository.getDailyTotalsForDate(it) }
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DailyTotals(0f, 0f, 0f, 0f))

    val dailyGoal: StateFlow<DailyGoal> = goalRepository
        .getGoal()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), DailyGoal())

    val streak: StateFlow<Int> = combine(foodRepository.getAllLoggedDates(), currentDate) { dates, date ->
        computeStreak(
            dates.mapNotNull { runCatching { LocalDate.parse(it) }.getOrNull() },
            LocalDate.parse(date)
        )
    }.stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), 0)

    /** Re-reads the date so Home follows the new day after midnight. No-op if unchanged. */
    fun refreshDate() {
        currentDate.value = today()
    }

    fun deleteFoodEntry(entry: FoodEntry) {
        viewModelScope.launch {
            foodRepository.deleteFoodEntry(entry)
        }
    }

    private fun today(): String =
        LocalDate.now(clock).format(DateTimeFormatter.ISO_LOCAL_DATE)
}
