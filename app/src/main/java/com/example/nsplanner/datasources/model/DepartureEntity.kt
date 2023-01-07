package com.example.nsplanner.datasources.model

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity
data class DepartureEntity(
    @PrimaryKey val name: String,
)