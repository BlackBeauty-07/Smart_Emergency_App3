package com.smart.emergency.app.viewmodel

import android.app.Application
import android.content.Context
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.smart.emergency.app.data.Incident
import com.smart.emergency.app.data.NotificationHelper
import com.smart.emergency.app.data.UserRepository
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch
import kotlinx.serialization.encodeToString
import kotlinx.serialization.json.Json

class IncidentViewModel(application: Application) : AndroidViewModel(application) {

    private val prefs = application.getSharedPreferences("incidents", Context.MODE_PRIVATE)
    private val _incidents = MutableStateFlow<List<Incident>>(emptyList())
    val incidents: StateFlow<List<Incident>> = _incidents

    init {
        loadIncidents()
    }

    private fun loadIncidents() {
        val json = prefs.getString("incident_list", "[]") ?: "[]"
        try {
            _incidents.value = Json.decodeFromString(json)
        } catch (e: Exception) {
            _incidents.value = emptyList()
        }
    }

    private fun saveIncidents() {
        val json = Json.encodeToString(_incidents.value)
        prefs.edit().putString("incident_list", json).apply()
    }

    fun addIncident(
        title: String,
        description: String,
        location: String,
        severity: String,
        imageUri: String = ""
    ) {
        viewModelScope.launch {
            val newList = _incidents.value.toMutableList()
            newList.add(
                0, Incident(
                    id = System.currentTimeMillis().toString(),
                    title = title,
                    description = description,
                    location = location,
                    severity = severity,
                    status = "active",
                    timestamp = System.currentTimeMillis(),
                    imageUri = imageUri
                )
            )
            _incidents.value = newList
            saveIncidents()
            NotificationHelper.sendEmergencyNotification(
                getApplication(),
                title,
                severity,
                location
            )
        }
    }

    fun resolveIncident(incident: Incident) {
        viewModelScope.launch {
            _incidents.value = _incidents.value.map {
                if (it.id == incident.id) it.copy(status = "resolved") else it
            }
            saveIncidents()
        }
    }

    fun deleteIncident(incident: Incident) {
        viewModelScope.launch {
            _incidents.value = _incidents.value.filter { it.id != incident.id }
            saveIncidents()
        }
    }

    fun updateIncident(incident: Incident) {
        viewModelScope.launch {
            _incidents.value = _incidents.value.map {
                if (it.id == incident.id) incident else it
            }
            saveIncidents()
        }
    }

    fun classifySeverity(title: String, description: String): String {
        val text = (title + " " + description).lowercase()

        val critical = listOf(
            "fire", "flame", "burning", "explosion", "explode", "blast", "smoke",
            "ambulance", "cardiac", "heart attack", "stroke", "unconscious",
            "not breathing", "stopped breathing", "overdose", "seizure", "convulsion",
            "anaphylaxis", "allergic reaction", "choking", "drowning", "unresponsive",
            "severe bleeding", "heavy bleeding", "cpr", "defibrillator",
            "gas leak", "gas pipe", "chemical leak", "chemical spill", "toxic",
            "hazmat", "radiation", "poison", "acid spill", "ammonia", "chlorine",
            "biohazard", "fumes", "carbon monoxide",
            "gun", "shoot", "shooting", "bomb", "bomb threat", "explosive",
            "attack", "armed", "weapon", "knife", "stab", "stabbing",
            "hostage", "kidnap", "terrorism", "threat", "shooter",
            "collapse", "building collapse", "roof collapse", "structure collapse",
            "electrical fire", "power line down", "fallen power",
            "crash", "collision", "vehicle crash", "car accident", "overturned"
        )

        val moderate = listOf(
            "injury", "injured", "bleeding", "fracture", "broken bone", "sprain",
            "fall", "fell", "fainted", "dizzy", "passed out",
            "chest pain", "difficulty breathing", "asthma", "diabetic",
            "theft", "stolen", "robbery", "assault", "fight", "fighting",
            "harassment", "mugging", "vandalism", "break in", "trespassing",
            "suspicious person", "suspicious package",
            "flood", "flooding", "water leak", "gas smell", "smell gas",
            "electrical fault", "power outage", "blackout", "sparks",
            "slippery", "slip", "trip hazard",
            "protest", "demonstration", "strike", "crowd", "riot",
            "missing person", "lost student", "medical attention"
        )

        return when {
            critical.any { text.contains(it) } -> "Critical"
            moderate.any { text.contains(it) } -> "Moderate"
            else -> "Low"
        }
    }

    // ← Only context versions kept, duplicates removed
    fun confirmIncident(context: Context, incident: Incident) {
        val studentNumber = UserRepository.getLoggedInUser(context)
        if (studentNumber.isEmpty()) return
        if (UserRepository.hasVoted(context, studentNumber, incident.id)) return

        viewModelScope.launch {
            UserRepository.recordVote(context, studentNumber, incident.id)
            val updated = incident.copy(confirmCount = incident.confirmCount + 1)
            _incidents.value = _incidents.value.map {
                if (it.id == updated.id) updated else it
            }
            saveIncidents()
        }
    }

    fun falseReportIncident(context: Context, incident: Incident) {
        val studentNumber = UserRepository.getLoggedInUser(context)
        if (studentNumber.isEmpty()) return
        if (UserRepository.hasVoted(context, studentNumber, incident.id)) return

        viewModelScope.launch {
            UserRepository.recordVote(context, studentNumber, incident.id)
            val newCount = incident.falseReportCount + 1
            if (newCount >= 3) {
                _incidents.value = _incidents.value.filter { it.id != incident.id }
            } else {
                val updated = incident.copy(falseReportCount = newCount)
                _incidents.value = _incidents.value.map {
                    if (it.id == updated.id) updated else it
                }
            }
            saveIncidents()
        }
    }
}