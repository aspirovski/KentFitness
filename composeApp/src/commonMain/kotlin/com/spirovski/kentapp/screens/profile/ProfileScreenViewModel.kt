package com.spirovski.kentapp.screens.profile

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dev.icerock.moko.permissions.Permission
import dev.icerock.moko.permissions.PermissionState
import dev.icerock.moko.permissions.PermissionsController
import dev.icerock.moko.permissions.notifications.REMOTE_NOTIFICATION
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import org.koin.core.component.KoinComponent

class ProfileScreenViewModel(val permissionController: PermissionsController) : ViewModel(), KoinComponent {

    private val mutableState = MutableStateFlow(ViewState(isNotificationPermi = false))
    val state = mutableState.asStateFlow()

    val permissionState = MutableStateFlow(PermissionState.NotDetermined)

    val permissionType = Permission.REMOTE_NOTIFICATION

    fun requestNotificationPermission() {
        viewModelScope.launch {
            try {
                permissionController.getPermissionState(permissionType)
                permissionController.providePermission(permissionType)

                val isGranted = permissionController.isPermissionGranted(permissionType)

                mutableState.update { it.copy(isNotificationPermi = isGranted)}

            }  catch(e: Exception) {
                e.printStackTrace()
            } finally {
                permissionState.update { permissionController.getPermissionState(permissionType) }
            }
        }
    }
    // ViewState
    // isLoading
    // error
    // model
    data class ViewState(
        val isNotificationPermi: Boolean
    )
}