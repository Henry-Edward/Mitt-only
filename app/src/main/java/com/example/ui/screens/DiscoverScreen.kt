package com.example.ui.screens

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.Undo
import androidx.compose.material.icons.outlined.FavoriteBorder
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.Close
import androidx.compose.material.icons.rounded.Favorite
import androidx.compose.material.icons.rounded.LocalBar
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.LocationOn
import androidx.compose.material.icons.rounded.School
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.Verified
import androidx.compose.material.icons.rounded.VolumeOff
import androidx.compose.material.icons.rounded.VolumeUp
import androidx.compose.material.icons.rounded.Work
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalBottomSheet
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.VerticalDivider
import androidx.compose.material3.rememberModalBottomSheetState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.RingeStrings
import com.example.model.AppLanguage
import com.example.model.MittPhoto
import com.example.model.MittProfile
import com.example.model.MittPrompt
import com.example.model.MittVitals
import com.example.ui.theme.HingeOnlineGreen
import com.example.ui.theme.HingePlum
import com.example.ui.theme.HingeRose
import com.example.ui.theme.HingeVerifiedBlue
import com.example.viewmodel.PendingLikeTarget

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun DiscoverScreen(
    language: AppLanguage,
    profile: MittProfile,
    canUndo: Boolean,
    soundEnabled: Boolean,
    passNotice: String?,
    pendingLikeTarget: PendingLikeTarget?,
    onLikeItem: (String) -> Unit,
    onPassProfile: () -> Unit,
    onUndoPass: () -> Unit,
    onToggleSound: (Boolean) -> Unit,
    onDismissLikeSheet: () -> Unit,
    onSubmitLike: (String, Boolean) -> Unit,
) {
    val listState = rememberLazyListState()

    // Scroll back to top smoothly when switching to the next Mitt Romney
    LaunchedEffect(profile.id) {
        listState.scrollToItem(0)
    }

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 600.dp),
        ) {
            // Hinge-style editorial top header
            DiscoverTopHeader(
                language = language,
                profile = profile,
                canUndo = canUndo,
                soundEnabled = soundEnabled,
                onUndo = onUndoPass,
                onToggleSound = onToggleSound,
            )

            AnimatedVisibility(
                visible = passNotice != null,
                enter = fadeIn(),
                exit = fadeOut(),
            ) {
                Surface(
                    color = MaterialTheme.colorScheme.secondaryContainer,
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = passNotice.orEmpty(),
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.onSecondaryContainer,
                        modifier = Modifier.padding(horizontal = 16.dp, vertical = 8.dp),
                    )
                }
            }

            LazyColumn(
                state = listState,
                contentPadding = PaddingValues(start = 16.dp, end = 16.dp, top = 8.dp, bottom = 108.dp),
                verticalArrangement = Arrangement.spacedBy(16.dp),
                modifier = Modifier.fillMaxSize(),
            ) {
                // Photo 1
                profile.photos.getOrNull(0)?.let { photo ->
                    item(key = "${profile.id}_photo_0") {
                        HingePhotoCard(
                            photo = photo,
                            language = language,
                            testTag = "like_photo_0",
                            onLikeClick = { onLikeItem(photo.caption.resolve(language)) },
                        )
                    }
                }

                // Hinge Iconic Vitals Strip Card
                item(key = "${profile.id}_vitals") {
                    HingeVitalsCard(
                        vitals = profile.vitals,
                        language = language,
                    )
                }

                // Prompt 1
                profile.prompts.getOrNull(0)?.let { prompt ->
                    item(key = "${profile.id}_prompt_0") {
                        HingePromptCard(
                            prompt = prompt,
                            language = language,
                            testTag = "like_prompt_0",
                            onLikeClick = { onLikeItem(prompt.answer.resolve(language)) },
                        )
                    }
                }

                // Photo 2
                profile.photos.getOrNull(1)?.let { photo ->
                    item(key = "${profile.id}_photo_1") {
                        HingePhotoCard(
                            photo = photo,
                            language = language,
                            testTag = "like_photo_1",
                            onLikeClick = { onLikeItem(photo.caption.resolve(language)) },
                        )
                    }
                }

                // Prompt 2
                profile.prompts.getOrNull(1)?.let { prompt ->
                    item(key = "${profile.id}_prompt_1") {
                        HingePromptCard(
                            prompt = prompt,
                            language = language,
                            testTag = "like_prompt_1",
                            onLikeClick = { onLikeItem(prompt.answer.resolve(language)) },
                        )
                    }
                }

                // Photo 3
                profile.photos.getOrNull(2)?.let { photo ->
                    item(key = "${profile.id}_photo_2") {
                        HingePhotoCard(
                            photo = photo,
                            language = language,
                            testTag = "like_photo_2",
                            onLikeClick = { onLikeItem(photo.caption.resolve(language)) },
                        )
                    }
                }

                // Prompt 3
                profile.prompts.getOrNull(2)?.let { prompt ->
                    item(key = "${profile.id}_prompt_2") {
                        HingePromptCard(
                            prompt = prompt,
                            language = language,
                            testTag = "like_prompt_2",
                            onLikeClick = { onLikeItem(prompt.answer.resolve(language)) },
                        )
                    }
                }
            }
        }

        // Hinge's iconic floating circular Pass (X) button anchored bottom-start
        Surface(
            onClick = onPassProfile,
            shape = CircleShape,
            color = MaterialTheme.colorScheme.surface,
            shadowElevation = 8.dp,
            border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
            modifier = Modifier
                .align(Alignment.BottomStart)
                .padding(start = 20.dp, bottom = 20.dp)
                .size(60.dp)
                .testTag("pass_mitt_button"),
        ) {
            Box(contentAlignment = Alignment.Center) {
                Icon(
                    imageVector = Icons.Rounded.Close,
                    contentDescription = stringResource(R.string.cd_pass_profile),
                    tint = MaterialTheme.colorScheme.onSurface,
                    modifier = Modifier.size(30.dp),
                )
            }
        }
    }

    if (pendingLikeTarget != null) {
        val sheetState = rememberModalBottomSheetState(skipPartiallyExpanded = true)
        var commentText by remember(pendingLikeTarget) { mutableStateOf("") }

        ModalBottomSheet(
            onDismissRequest = onDismissLikeSheet,
            sheetState = sheetState,
            containerColor = MaterialTheme.colorScheme.surface,
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .padding(horizontal = 24.dp)
                    .padding(bottom = 32.dp),
            ) {
                Text(
                    text = RingeStrings.sendLikeTitle(
                        language,
                        pendingLikeTarget.profile.displayName.resolve(language),
                    ),
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onSurface,
                )
                Spacer(modifier = Modifier.height(10.dp))
                Surface(
                    shape = RoundedCornerShape(14.dp),
                    color = MaterialTheme.colorScheme.background,
                    border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                    modifier = Modifier.fillMaxWidth(),
                ) {
                    Text(
                        text = "\"${pendingLikeTarget.targetLabel}\"",
                        style = MaterialTheme.typography.bodyLarge,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                        modifier = Modifier.padding(14.dp),
                    )
                }
                Spacer(modifier = Modifier.height(16.dp))
                OutlinedTextField(
                    value = commentText,
                    onValueChange = { commentText = it },
                    placeholder = { Text(RingeStrings.addCommentHint(language)) },
                    shape = RoundedCornerShape(14.dp),
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("like_comment_input"),
                    maxLines = 3,
                )
                Spacer(modifier = Modifier.height(18.dp))
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(12.dp),
                ) {
                    FilledTonalButton(
                        onClick = { onSubmitLike(commentText, true) },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.filledTonalButtonColors(
                            containerColor = HingeRose.copy(alpha = 0.16f),
                            contentColor = HingeRose,
                        ),
                        modifier = Modifier
                            .weight(1f)
                            .height(52.dp)
                            .testTag("confirm_send_rose_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.LocalFlorist,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(RingeStrings.sendRoseButton(language))
                    }

                    Button(
                        onClick = { onSubmitLike(commentText, false) },
                        shape = RoundedCornerShape(50),
                        colors = ButtonDefaults.buttonColors(
                            containerColor = HingePlum,
                            contentColor = Color.White,
                        ),
                        modifier = Modifier
                            .weight(1.2f)
                            .height(52.dp)
                            .testTag("confirm_send_like_button"),
                    ) {
                        Icon(
                            imageVector = Icons.Rounded.Favorite,
                            contentDescription = null,
                            modifier = Modifier.size(18.dp),
                        )
                        Spacer(modifier = Modifier.width(6.dp))
                        Text(RingeStrings.sendLikeButton(language))
                    }
                }
            }
        }
    }
}

@Composable
private fun DiscoverTopHeader(
    language: AppLanguage,
    profile: MittProfile,
    canUndo: Boolean,
    soundEnabled: Boolean,
    onUndo: () -> Unit,
    onToggleSound: (Boolean) -> Unit,
) {
    Column(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.background)
            .padding(start = 18.dp, end = 8.dp, top = 12.dp, bottom = 8.dp),
    ) {
        Row(
            modifier = Modifier.fillMaxWidth(),
            verticalAlignment = Alignment.CenterVertically,
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Text(
                        text = profile.displayName.resolve(language),
                        style = MaterialTheme.typography.headlineLarge,
                        color = MaterialTheme.colorScheme.onBackground,
                    )
                    Icon(
                        imageVector = Icons.Rounded.Verified,
                        contentDescription = RingeStrings.verifiedMitt(language),
                        tint = HingeVerifiedBlue,
                        modifier = Modifier.size(22.dp),
                    )
                }
                Row(
                    verticalAlignment = Alignment.CenterVertically,
                    horizontalArrangement = Arrangement.spacedBy(6.dp),
                ) {
                    Box(
                        modifier = Modifier
                            .size(8.dp)
                            .clip(CircleShape)
                            .background(HingeOnlineGreen),
                    )
                    Text(
                        text = "${RingeStrings.discoverActiveToday(language)}  •  ${profile.subtitleTag.resolve(language)}",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                }
            }

            if (canUndo) {
                IconButton(
                    onClick = onUndo,
                    modifier = Modifier.testTag("undo_pass_button"),
                ) {
                    Icon(
                        imageVector = Icons.AutoMirrored.Rounded.Undo,
                        contentDescription = RingeStrings.undoPass(language),
                        tint = MaterialTheme.colorScheme.onBackground,
                    )
                }
            }

            IconButton(
                onClick = { onToggleSound(!soundEnabled) },
                modifier = Modifier.testTag("toggle_sound_header_button"),
            ) {
                Icon(
                    imageVector = if (soundEnabled) Icons.Rounded.VolumeUp else Icons.Rounded.VolumeOff,
                    contentDescription = stringResource(R.string.cd_sound_toggle),
                    tint = if (soundEnabled) HingePlum else MaterialTheme.colorScheme.onSurfaceVariant,
                )
            }
        }
    }
}

@Composable
private fun HingePhotoCard(
    photo: MittPhoto,
    language: AppLanguage,
    testTag: String,
    onLikeClick: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 2.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Box(
            modifier = Modifier
                .fillMaxWidth()
                .aspectRatio(3f / 3.7f),
        ) {
            Image(
                painter = painterResource(id = photo.imageRes),
                contentDescription = photo.caption.resolve(language),
                contentScale = ContentScale.Crop,
                modifier = Modifier.fillMaxSize(),
            )

            // Bottom subtle dark vignette for crisp caption legibility
            Box(
                modifier = Modifier
                    .fillMaxWidth()
                    .height(110.dp)
                    .align(Alignment.BottomCenter)
                    .background(
                        Brush.verticalGradient(
                            colors = listOf(Color.Transparent, Color.Black.copy(alpha = 0.62f))
                        )
                    ),
            )

            // Top editorial caption badge
            Surface(
                shape = RoundedCornerShape(50),
                color = Color.Black.copy(alpha = 0.56f),
                modifier = Modifier
                    .align(Alignment.TopStart)
                    .padding(14.dp),
            ) {
                Text(
                    text = photo.badge.resolve(language),
                    style = MaterialTheme.typography.labelSmall,
                    color = Color.White,
                    modifier = Modifier.padding(horizontal = 12.dp, vertical = 6.dp),
                )
            }

            // Bottom caption text + floating Hinge Heart Like button
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .align(Alignment.BottomCenter)
                    .padding(14.dp),
                verticalAlignment = Alignment.Bottom,
                horizontalArrangement = Arrangement.SpaceBetween,
            ) {
                Text(
                    text = photo.caption.resolve(language),
                    style = MaterialTheme.typography.titleSmall,
                    color = Color.White,
                    modifier = Modifier
                        .weight(1f)
                        .padding(end = 12.dp, bottom = 6.dp),
                )

                HingeFloatingLikeButton(
                    testTag = testTag,
                    onClick = onLikeClick,
                )
            }
        }
    }
}

@Composable
private fun HingePromptCard(
    prompt: MittPrompt,
    language: AppLanguage,
    testTag: String,
    onLikeClick: () -> Unit,
) {
    Card(
        shape = RoundedCornerShape(20.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        elevation = CardDefaults.cardElevation(defaultElevation = 1.dp),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .padding(start = 22.dp, end = 18.dp, top = 22.dp, bottom = 16.dp),
        ) {
            Text(
                text = prompt.question.resolve(language),
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
            )
            Spacer(modifier = Modifier.height(10.dp))
            Text(
                text = prompt.answer.resolve(language),
                style = MaterialTheme.typography.headlineMedium,
                color = MaterialTheme.colorScheme.onSurface,
            )
            Spacer(modifier = Modifier.height(12.dp))
            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.End,
            ) {
                HingeFloatingLikeButton(
                    testTag = testTag,
                    onClick = onLikeClick,
                )
            }
        }
    }
}

@Composable
private fun HingeVitalsCard(
    vitals: MittVitals,
    language: AppLanguage,
) {
    Card(
        shape = RoundedCornerShape(18.dp),
        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier.fillMaxWidth(),
    ) {
        Column(modifier = Modifier.padding(vertical = 14.dp)) {
            Row(
                modifier = Modifier
                    .fillMaxWidth()
                    .horizontalScroll(rememberScrollState())
                    .padding(horizontal = 16.dp),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(14.dp),
            ) {
                VitalInlineItem(Icons.Rounded.Cake, "${vitals.age}")
                VerticalDivider(modifier = Modifier.height(20.dp), color = MaterialTheme.colorScheme.outline)
                VitalInlineItem(Icons.Rounded.Straighten, vitals.height.resolve(language))
                VerticalDivider(modifier = Modifier.height(20.dp), color = MaterialTheme.colorScheme.outline)
                VitalInlineItem(Icons.Rounded.LocationOn, vitals.location.resolve(language))
                VerticalDivider(modifier = Modifier.height(20.dp), color = MaterialTheme.colorScheme.outline)
                VitalInlineItem(Icons.Rounded.LocalBar, vitals.drink.resolve(language))
            }
            HorizontalDivider(
                modifier = Modifier.padding(vertical = 12.dp, horizontal = 16.dp),
                color = MaterialTheme.colorScheme.outlineVariant,
            )
            Column(
                modifier = Modifier.padding(horizontal = 16.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp),
            ) {
                VitalRowDetail(Icons.Rounded.Work, vitals.job.resolve(language))
                VitalRowDetail(Icons.Rounded.School, vitals.education.resolve(language))
                VitalRowDetail(Icons.Rounded.Favorite, vitals.lookingFor.resolve(language))
            }
        }
    }
}

@Composable
private fun VitalInlineItem(icon: ImageVector, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(6.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.onSurfaceVariant,
            modifier = Modifier.size(18.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.titleSmall,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun VitalRowDetail(icon: ImageVector, label: String) {
    Row(
        verticalAlignment = Alignment.CenterVertically,
        horizontalArrangement = Arrangement.spacedBy(10.dp),
    ) {
        Icon(
            imageVector = icon,
            contentDescription = null,
            tint = MaterialTheme.colorScheme.primary,
            modifier = Modifier.size(18.dp),
        )
        Text(
            text = label,
            style = MaterialTheme.typography.bodyMedium,
            color = MaterialTheme.colorScheme.onSurface,
        )
    }
}

@Composable
private fun HingeFloatingLikeButton(
    testTag: String,
    onClick: () -> Unit,
) {
    Surface(
        onClick = onClick,
        shape = CircleShape,
        color = MaterialTheme.colorScheme.surface,
        shadowElevation = 5.dp,
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
        modifier = Modifier
            .size(50.dp)
            .testTag(testTag),
    ) {
        Box(contentAlignment = Alignment.Center) {
            Icon(
                imageVector = Icons.Outlined.FavoriteBorder,
                contentDescription = stringResource(R.string.cd_like_item),
                tint = HingeRose,
                modifier = Modifier.size(26.dp),
            )
        }
    }
}
