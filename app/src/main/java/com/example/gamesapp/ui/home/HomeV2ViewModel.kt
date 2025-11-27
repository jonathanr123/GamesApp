package com.example.gamesapp.ui.home

import android.util.Log
import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.gamesapp.core.DataStoreManager
import com.example.gamesapp.data.repository.RawgRepository
import com.example.gamesapp.domain.model.UserProfileItem
import com.example.gamesapp.utils.RawgApiResult
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch

class HomeV2ViewModel(
    private val repository: RawgRepository,
    private val dataStore: DataStoreManager
) : ViewModel() {

    private val _userProfile: MutableLiveData<UserProfileItem> = MutableLiveData(null)
    val userProfile: LiveData<UserProfileItem> = _userProfile

    private val _homeUiState: MutableState<HomeUiModel> = mutableStateOf(HomeUiModel())
    val homeUiState: MutableState<HomeUiModel> = _homeUiState

    init {
        fetchGamesPopular()
        fetchGamesTrending()
        fetchGamesLastYear()
        fetchGamesTagSpecific()
        fetchGamesPublisherSpecific()
        getUserProfile()
    }

    private fun fetchGamesPopular() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getListOfGamePopular()
                .catch {
                    homeUiState.value = homeUiState.value.copy(
                        listGamesMostPopular = GamesUiState.Error
                    )
                }
                .collect { response ->
                    when (response) {
                        is RawgApiResult.Success -> {
                            Log.d("HOMEV2", "${response.data?.result ?: "no hay"}")
                            homeUiState.value = homeUiState.value.copy(
                                listGamesMostPopular = GamesUiState.Success(response.data?.result ?: emptyList())
                            )
                        }

                        else ->
                            homeUiState.value = homeUiState.value.copy(
                                listGamesMostPopular = GamesUiState.Error
                            )
                    }
                }
        }
    }

    // Fetch games trending from the repository and update live data with the result
    private fun fetchGamesTrending() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getListOfGameTrending()
                .catch {
                    homeUiState.value = homeUiState.value.copy(
                        listGamesTrending = GamesUiState.Error
                    )
                }
                .collect { response ->
                    when (response) {
                        is RawgApiResult.Success -> {
                            homeUiState.value = homeUiState.value.copy(
                                listGamesTrending = GamesUiState.Success(response.data?.result ?: emptyList())
                            )
                        }

                        else ->
                            homeUiState.value = homeUiState.value.copy(
                                listGamesTrending = GamesUiState.Error
                            )
                    }
                }
        }
    }

    // Fetch games of the last year from the repository and update live data with the result
    private fun fetchGamesLastYear() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getListOfGameLastYear()
                .catch {
                    homeUiState.value = homeUiState.value.copy(
                        listGamesLastYear = GamesUiState.Error
                    )
                }
                .collect { response ->
                    when (response) {
                        is RawgApiResult.Success -> {
                            homeUiState.value = homeUiState.value.copy(
                                listGamesLastYear = GamesUiState.Success(response.data?.result ?: emptyList())
                            )
                        }

                        else ->
                            homeUiState.value = homeUiState.value.copy(
                                listGamesLastYear = GamesUiState.Error
                            )
                    }
                }
        }
    }

    // Fetch games of the tag specific from the repository and update live data with the result
    private fun fetchGamesTagSpecific() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getListOfGameTagSpecific()
                .catch {
                    homeUiState.value = homeUiState.value.copy(
                        listGamesBattleRoyal = GamesUiState.Error
                    )
                }
                .collect { response ->
                    when (response) {
                        is RawgApiResult.Success -> {
                            homeUiState.value = homeUiState.value.copy(
                                listGamesBattleRoyal = GamesUiState.Success(response.data?.result ?: emptyList())
                            )
                        }

                        else ->
                            homeUiState.value = homeUiState.value.copy(
                                listGamesBattleRoyal = GamesUiState.Error
                            )
                    }
                }
        }
    }

    // Fetch games published by specific publisher from the repository and update live data with the result
    private fun fetchGamesPublisherSpecific() {
        viewModelScope.launch(Dispatchers.IO) {
            repository.getListOfGamePublisherSpecific()
                .catch {
                    homeUiState.value = homeUiState.value.copy(
                        listGamesPublisher = GamesUiState.Error
                    )
                }
                .collect { response ->
                    when (response) {
                        is RawgApiResult.Success -> {
                            homeUiState.value = homeUiState.value.copy(
                                listGamesPublisher = GamesUiState.Success(response.data?.result ?: emptyList())
                            )
                        }

                        else ->
                            homeUiState.value = homeUiState.value.copy(
                                listGamesPublisher = GamesUiState.Error
                            )
                    }
                }
        }
    }

    // Save the attributes of UserProfile in the Datastore and call getUserProfile() function
    fun saveUserProfile(username: String, sex: String){
        viewModelScope.launch(Dispatchers.IO) {
            dataStore.saveDS("username", username)
            dataStore.saveDS("sex", sex)
            getUserProfile()
        }
    }

    // Get the attributes of UserProfile and update live data with the result
    private fun getUserProfile(){
        viewModelScope.launch(Dispatchers.IO) {
            val usernameDS = dataStore.getDS("username", "")
            val sexDS = dataStore.getDS("sex", "")
            val user = UserProfileItem(
                username = usernameDS,
                sex = sexDS
            )
            _userProfile.postValue(user)
        }
    }

    // Clear the attributes of UserProfile from the Datastore and call getUserProfile() function
    fun clearUserProfile(){
        viewModelScope.launch(Dispatchers.IO) {
            dataStore.clearDS()
            getUserProfile()
        }
    }

    fun refreshContent(){
        fetchGamesPopular()
        fetchGamesTrending()
        fetchGamesLastYear()
        fetchGamesTagSpecific()
        fetchGamesPublisherSpecific()
    }

}