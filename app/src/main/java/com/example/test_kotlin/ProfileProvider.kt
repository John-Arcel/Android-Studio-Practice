package com.example.test_kotlin

import android.content.ContentProvider
import android.content.ContentValues
import android.database.Cursor
import android.net.Uri

class ProfileProvider : ContentProvider() {

    // Called when the provider is first created
    override fun onCreate(): Boolean {
        // Normally database initialization happens here
        return true
    }

    // Used to retrieve data from the provider
    override fun query(uri: Uri, projection: Array<out String>?,
                       selection: String?, selectionArgs: Array<out String>?,
                       sortOrder: String?): Cursor? {
        return null
    }

    // Used to insert new data
    override fun insert(uri: Uri, values: ContentValues?): Uri? {
        return null
    }

    // Used to delete data
    override fun delete(uri: Uri, selection: String?, selectionArgs: Array<out String>?): Int {
        return 0
    }

    // Used to update data
    override fun update(uri: Uri, values: ContentValues?, selection: String?, selectionArgs: Array<out String>?): Int {
        return 0
    }

    // Returns MIME type of data
    override fun getType(uri: Uri): String? {
        return null
    }
}