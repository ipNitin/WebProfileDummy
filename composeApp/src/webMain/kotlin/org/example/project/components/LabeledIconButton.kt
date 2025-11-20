package org.example.project.components

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.MaterialTheme.typography
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.ColorFilter
import androidx.compose.ui.unit.dp
import org.example.project.theme.accentBg
import org.example.project.theme.whiteIcon

@Composable
fun LabeledIconButton(
    label: String,
    icon: String = label,
    active: Boolean, onClick: () -> Unit,
    stackedIcon: Boolean = false,
    modifier: Modifier = Modifier,
    scale: Float = 1f
) {
    if(stackedIcon){
        val color = if (active) Color(0xFF6FD1D8) else Color.White
        val activeScale = if(active) 1.15f else 1f
        Box(
            modifier = modifier
                .height(50.dp)
                .background(Color.Transparent, RoundedCornerShape(8.dp))
                .clickable { onClick() },
            contentAlignment = Alignment.Center
        ) {
            Column(
                horizontalAlignment = Alignment.CenterHorizontally,
                verticalArrangement = Arrangement.Center
            ){
                SvgIcon(icon, modifier = Modifier.size((18*activeScale).dp), ColorFilter.tint(color))
                Spacer(Modifier.height(3.dp))
                Text(
                    text = label,
                    color = color,
                    style = typography.labelMedium,
                    fontSize = typography.labelMedium.fontSize * scale*activeScale
                )
                if(active){
                    Box(
                        Modifier
//                            .width(100.dp*activeScale)
                            .fillMaxWidth()
                            .height(5.dp).padding(top = 3.dp)
                            .background(color, RoundedCornerShape(2.dp))
                    ){}
                }
            }

        }
    }else{
        val bg = if (active) accentBg else Color.Transparent
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .background(bg, RoundedCornerShape(8.dp))
                .clickable { onClick() }
                .padding(10.dp)
        ) {
            Row{
                SvgIcon(icon, modifier = Modifier.size(18.dp),whiteIcon)
                Spacer(Modifier.width(10.dp))
                Text(
                    text = label,
                    color = Color.White,
                    style = typography.headlineSmall,
                    fontSize = typography.headlineSmall.fontSize * scale
                )
            }

        }
    }

}