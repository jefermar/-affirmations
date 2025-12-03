package Screen

import androidx.compose.runtime.Composable
import com.example.affirmations.data.Datasource
import com.example.affirmations.ui.components.AffirmationList

@Composable
fun Screen2() {
    AffirmationList(
        affirmationList = Datasource().loadAffirmations()
    )
}
