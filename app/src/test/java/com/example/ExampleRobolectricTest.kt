package com.example

import android.content.Context
import androidx.test.core.app.ApplicationProvider
import com.example.viewmodel.DeliveryViewModel
import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test
import org.junit.runner.RunWith
import org.robolectric.RobolectricTestRunner
import org.robolectric.annotation.Config

@RunWith(RobolectricTestRunner::class)
@Config(sdk = [36])
class ExampleRobolectricTest {

    @Test
    fun `read string from context`() {
        val context = ApplicationProvider.getApplicationContext<Context>()
        val appName = context.getString(R.string.app_name)
        assertEquals("Lieferservice", appName)
    }

    @Test
    fun `toggle favorite updates favorite list`() {
        val viewModel = DeliveryViewModel()
        val testRestaurantId = "rest_4"

        // Ensure initially not favorite
        if (viewModel.isFavorite(testRestaurantId)) {
            viewModel.toggleFavorite(testRestaurantId)
        }
        assertFalse(viewModel.isFavorite(testRestaurantId))

        // Toggle to favorite
        viewModel.toggleFavorite(testRestaurantId)
        assertTrue(viewModel.isFavorite(testRestaurantId))
        assertTrue(viewModel.favoriteRestaurantIds.value.contains(testRestaurantId))

        // Toggle again to remove
        viewModel.toggleFavorite(testRestaurantId)
        assertFalse(viewModel.isFavorite(testRestaurantId))
        assertFalse(viewModel.favoriteRestaurantIds.value.contains(testRestaurantId))
    }
}

