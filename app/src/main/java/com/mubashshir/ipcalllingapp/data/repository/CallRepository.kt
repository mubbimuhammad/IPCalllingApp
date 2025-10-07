package com.mubashshir.ipcalllingapp.data.repository

import com.mubashshir.ipcalllingapp.data.model.CallType
import com.mubashshir.ipcalllingapp.data.model.CallUser
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.flow
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class CallRepository @Inject constructor() {

    fun getRecentCalls(): Flow<List<CallUser>> = flow {
        // Mock data - replace with actual API call
        emit(listOf(
            CallUser("1", "Kenny Omega", "+91 9865-223331", null, "09:30 PM", CallType.INCOMING, true),
            CallUser("2", "Marsh", "+91 9865-223332", null, "06:25 PM", CallType.OUTGOING, false),
            CallUser("3", "David Wiley", "+91 9865-223333", null, "01:15 PM", CallType.MISSED, true),
            CallUser("4", "Adam", "+91 9865-223334", null, "05:30 PM", CallType.VIDEO, true),
            CallUser("5", "Jack Kels", "+91 9865-223335", null, "09:30 PM", CallType.INCOMING, false)
        ))
    }

    fun getContacts(): Flow<List<CallUser>> = flow {
        emit(listOf(
            CallUser("1", "IP 1 Calling", "+91 9865-223331", null, "12:30 PM", CallType.INCOMING, true),
            CallUser("2", "IP 2 Calling", "+91 9865-223332", null, "01:40 PM", CallType.INCOMING, true),
            CallUser("3", "IP 3 Calling", "+91 9865-223333", null, "02:30 PM", CallType.INCOMING, false),
            CallUser("4", "IP 4 Calling", "+91 9865-223334", null, "03:30 PM", CallType.INCOMING, true)
        ))
    }
}