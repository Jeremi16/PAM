package com.itera.pam.p7.data
import app.cash.sqldelight.db.SqlDriver
import app.cash.sqldelight.driver.jdbc.sqlite.JdbcSqliteDriver
import com.itera.pam.p7.db.AppDatabase
actual class DatabaseDriverFactory {
    actual fun createDriver(): SqlDriver {
        val driver = JdbcSqliteDriver("jdbc:sqlite:catatan.db")
        AppDatabase.Schema.create(driver)
        return driver
    }
}
