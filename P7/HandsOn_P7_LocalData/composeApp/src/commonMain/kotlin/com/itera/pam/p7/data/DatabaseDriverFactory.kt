package com.itera.pam.p7.data
import app.cash.sqldelight.db.SqlDriver
expect class DatabaseDriverFactory { fun createDriver(): SqlDriver }
