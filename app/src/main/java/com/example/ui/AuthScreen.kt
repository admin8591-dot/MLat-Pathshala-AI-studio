package com.example.ui

import androidx.activity.compose.BackHandler
import androidx.compose.animation.AnimatedContent
import androidx.compose.animation.core.tween
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.imePadding
import androidx.compose.foundation.layout.navigationBarsPadding
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.rounded.ArrowBack
import androidx.compose.material.icons.rounded.Email
import androidx.compose.material.icons.rounded.ErrorOutline
import androidx.compose.material.icons.rounded.LocationCity
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.Map
import androidx.compose.material.icons.rounded.Person
import androidx.compose.material.icons.rounded.Phone
import androidx.compose.material.icons.rounded.Visibility
import androidx.compose.material.icons.rounded.VisibilityOff
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.MenuAnchorType
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.ImeAction
import androidx.compose.ui.text.input.KeyboardCapitalization
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.R
import com.example.data.UserProfile

enum class AuthStep {
    LOGIN,
    SIGNUP,
    OTP,
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun AuthScreen(
    onLoginSuccess: (UserProfile) -> Unit,
) {
    var authStep by remember { mutableStateOf(AuthStep.LOGIN) }

    // Login state
    var loginEmail by remember { mutableStateOf("") }
    var loginPassword by remember { mutableStateOf("") }
    var loginPasswordVisible by remember { mutableStateOf(false) }

    // First-time Sign Up state (Name, Mobile No, Optional Email, State, City, Password)
    var fullName by remember { mutableStateOf("") }
    var mobileNumber by remember { mutableStateOf("") }
    var signUpEmail by remember { mutableStateOf("") }
    var selectedState by remember { mutableStateOf("") }
    var city by remember { mutableStateOf("") }
    var signUpPassword by remember { mutableStateOf("") }
    var signUpPasswordVisible by remember { mutableStateOf(false) }
    var stateDropdownExpanded by remember { mutableStateOf(false) }

    // OTP & feedback state
    var otpCode by remember { mutableStateOf("") }
    var errorMessage by remember { mutableStateOf<String?>(null) }
    var showForgotDialog by remember { mutableStateOf(false) }
    var forgotInput by remember { mutableStateOf("") }
    var forgotSent by remember { mutableStateOf(false) }

    BackHandler(enabled = authStep != AuthStep.LOGIN) {
        errorMessage = null
        authStep = if (authStep == AuthStep.OTP) AuthStep.SIGNUP else AuthStep.LOGIN
    }

    val primaryGlow = MaterialTheme.colorScheme.primary.copy(alpha = 0.08f)
    val tealGlow = MaterialTheme.colorScheme.secondary.copy(alpha = 0.07f)

    Box(
        modifier = Modifier
            .fillMaxSize()
            .background(MaterialTheme.colorScheme.background)
            .drawBehind {
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(primaryGlow, Color.Transparent),
                        center = Offset(size.width * 0.12f, size.height * 0.06f),
                        radius = size.width * 0.85f,
                    ),
                    radius = size.width * 0.85f,
                    center = Offset(size.width * 0.12f, size.height * 0.06f),
                )
                drawCircle(
                    brush = Brush.radialGradient(
                        colors = listOf(tealGlow, Color.Transparent),
                        center = Offset(size.width * 0.92f, size.height * 0.14f),
                        radius = size.width * 0.65f,
                    ),
                    radius = size.width * 0.65f,
                    center = Offset(size.width * 0.92f, size.height * 0.14f),
                )
            }
            .statusBarsPadding()
            .navigationBarsPadding()
            .imePadding(),
        contentAlignment = Alignment.TopCenter,
    ) {
        Column(
            modifier = Modifier
                .fillMaxSize()
                .widthIn(max = 480.dp)
                .verticalScroll(rememberScrollState())
                .padding(horizontal = 20.dp, vertical = 20.dp),
            horizontalAlignment = Alignment.CenterHorizontally,
        ) {
            AuthBrandHeader()

            Spacer(modifier = Modifier.height(22.dp))

            if (authStep != AuthStep.OTP) {
                AuthModeSegmentedControl(
                    isSignUp = authStep == AuthStep.SIGNUP,
                    onSelectSignIn = {
                        errorMessage = null
                        authStep = AuthStep.LOGIN
                    },
                    onSelectSignUp = {
                        errorMessage = null
                        authStep = AuthStep.SIGNUP
                    },
                )
                Spacer(modifier = Modifier.height(18.dp))
            }

            Surface(
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(24.dp),
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline),
                shadowElevation = 2.dp,
            ) {
                AnimatedContent(
                    targetState = authStep,
                    transitionSpec = {
                        fadeIn(animationSpec = tween(220)) togetherWith fadeOut(animationSpec = tween(180))
                    },
                    label = "auth_step_transition",
                ) { step ->
                    Column(
                        modifier = Modifier
                            .fillMaxWidth()
                            .padding(22.dp),
                    ) {
                        when (step) {
                            AuthStep.LOGIN -> {
                                Text(
                                    text = stringResource(id = R.string.auth_welcome_title),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = stringResource(id = R.string.auth_welcome_subtitle),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )

                                Spacer(modifier = Modifier.height(20.dp))

                                SocialLogoButtonRow(
                                    onGoogleClick = {
                                        onLoginSuccess(
                                            UserProfile(
                                                name = "Aarav Sharma",
                                                email = "aarav.sharma@gmail.com",
                                                mobile = "+91 9876543210",
                                                enrolledCourse = "B.Sc. MLT Final Year",
                                                state = "Odisha",
                                                city = "Bhubaneswar",
                                            )
                                        )
                                    },
                                    onAppleClick = {
                                        onLoginSuccess(
                                            UserProfile(
                                                name = "Aarav Sharma",
                                                email = "aarav.mlt@icloud.com",
                                                mobile = "+91 9876543210",
                                                enrolledCourse = "B.Sc. MLT Final Year",
                                                state = "Odisha",
                                                city = "Bhubaneswar",
                                            )
                                        )
                                    },
                                )

                                Spacer(modifier = Modifier.height(18.dp))
                                AuthDivider(text = stringResource(id = R.string.auth_or_email))
                                Spacer(modifier = Modifier.height(18.dp))

                                AuthInputField(
                                    value = loginEmail,
                                    onValueChange = {
                                        loginEmail = it
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_email_label),
                                    placeholder = "student@mltpathshala.org",
                                    leadingIcon = Icons.Rounded.Email,
                                    leadingIconDescription = stringResource(id = R.string.cd_email_icon),
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Email,
                                        imeAction = ImeAction.Next,
                                    ),
                                    modifier = Modifier.testTag("login_email_input"),
                                )

                                Spacer(modifier = Modifier.height(14.dp))

                                AuthInputField(
                                    value = loginPassword,
                                    onValueChange = {
                                        loginPassword = it
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_password_label),
                                    placeholder = "Enter your password",
                                    leadingIcon = Icons.Rounded.Lock,
                                    leadingIconDescription = stringResource(id = R.string.cd_password_icon),
                                    visualTransformation = if (loginPasswordVisible) {
                                        VisualTransformation.None
                                    } else {
                                        PasswordVisualTransformation()
                                    },
                                    trailingContent = {
                                        IconButton(onClick = { loginPasswordVisible = !loginPasswordVisible }) {
                                            Icon(
                                                imageVector = if (loginPasswordVisible) {
                                                    Icons.Rounded.VisibilityOff
                                                } else {
                                                    Icons.Rounded.Visibility
                                                },
                                                contentDescription = stringResource(id = R.string.cd_toggle_password),
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    },
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Password,
                                        imeAction = ImeAction.Done,
                                    ),
                                    modifier = Modifier.testTag("login_password_input"),
                                )

                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.CenterEnd,
                                ) {
                                    TextButton(
                                        onClick = {
                                            forgotInput = loginEmail
                                            forgotSent = false
                                            showForgotDialog = true
                                        },
                                        modifier = Modifier.testTag("forgot_password_button"),
                                    ) {
                                        Text(
                                            text = stringResource(id = R.string.auth_forgot_password),
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                }

                                ErrorBanner(errorMessage = errorMessage)

                                Spacer(modifier = Modifier.height(6.dp))

                                Button(
                                    onClick = {
                                        when {
                                            loginEmail.isBlank() -> errorMessage = "Please enter your email address."
                                            loginPassword.length < 4 -> errorMessage = "Please enter your password."
                                            else -> {
                                                val derivedName = loginEmail
                                                    .substringBefore("@")
                                                    .replace(".", " ")
                                                    .replace("_", " ")
                                                    .split(" ")
                                                    .filter { it.isNotBlank() }
                                                    .joinToString(" ") { part ->
                                                        part.replaceFirstChar { it.uppercase() }
                                                    }
                                                    .ifBlank { "MLT Student" }
                                                onLoginSuccess(
                                                    UserProfile(
                                                        name = derivedName,
                                                        email = loginEmail.trim(),
                                                        mobile = "+91 9876543210",
                                                        enrolledCourse = "B.Sc. MLT Final Year",
                                                    )
                                                )
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("login_submit_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                    ),
                                ) {
                                    Icon(
                                        imageVector = Icons.Rounded.Email,
                                        contentDescription = null,
                                        modifier = Modifier.size(18.dp),
                                    )
                                    Spacer(modifier = Modifier.width(8.dp))
                                    Text(
                                        text = stringResource(id = R.string.auth_sign_in_cta),
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }

                            AuthStep.SIGNUP -> {
                                Text(
                                    text = stringResource(id = R.string.auth_signup_title),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Spacer(modifier = Modifier.height(4.dp))
                                Text(
                                    text = stringResource(id = R.string.auth_signup_subtitle),
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )

                                Spacer(modifier = Modifier.height(18.dp))

                                SocialLogoButtonRow(
                                    onGoogleClick = {
                                        onLoginSuccess(
                                            UserProfile(
                                                name = fullName.ifBlank { "Aarav Sharma" },
                                                email = signUpEmail.ifBlank { "aarav.sharma@gmail.com" },
                                                mobile = if (mobileNumber.length == 10) "+91 $mobileNumber" else "+91 9876543210",
                                                enrolledCourse = "DMLT / B.Sc. MLT",
                                                state = selectedState,
                                                city = city,
                                            )
                                        )
                                    },
                                    onAppleClick = {
                                        onLoginSuccess(
                                            UserProfile(
                                                name = fullName.ifBlank { "Aarav Sharma" },
                                                email = signUpEmail.ifBlank { "aarav.mlt@icloud.com" },
                                                mobile = if (mobileNumber.length == 10) "+91 $mobileNumber" else "+91 9876543210",
                                                enrolledCourse = "DMLT / B.Sc. MLT",
                                                state = selectedState,
                                                city = city,
                                            )
                                        )
                                    },
                                )

                                Spacer(modifier = Modifier.height(16.dp))
                                AuthDivider(text = stringResource(id = R.string.auth_or_details))
                                Spacer(modifier = Modifier.height(16.dp))

                                // 1. Full Name
                                AuthInputField(
                                    value = fullName,
                                    onValueChange = {
                                        fullName = it
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_full_name_label),
                                    placeholder = "e.g. Rahul Verma",
                                    leadingIcon = Icons.Rounded.Person,
                                    leadingIconDescription = stringResource(id = R.string.cd_person_icon),
                                    keyboardOptions = KeyboardOptions(
                                        capitalization = KeyboardCapitalization.Words,
                                        imeAction = ImeAction.Next,
                                    ),
                                    modifier = Modifier.testTag("signup_name_input"),
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                // 2. Mobile Number
                                AuthInputField(
                                    value = mobileNumber,
                                    onValueChange = { input ->
                                        mobileNumber = input.filter { it.isDigit() }.take(10)
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_mobile_label),
                                    placeholder = "10-digit mobile number",
                                    leadingIcon = Icons.Rounded.Phone,
                                    leadingIconDescription = stringResource(id = R.string.cd_phone_icon),
                                    prefixText = "+91",
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Phone,
                                        imeAction = ImeAction.Next,
                                    ),
                                    modifier = Modifier.testTag("signup_mobile_input"),
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                // 3. Email (Optional)
                                AuthInputField(
                                    value = signUpEmail,
                                    onValueChange = {
                                        signUpEmail = it
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_email_label),
                                    placeholder = "name@gmail.com",
                                    leadingIcon = Icons.Rounded.Email,
                                    leadingIconDescription = stringResource(id = R.string.cd_email_icon),
                                    optionalBadge = true,
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Email,
                                        imeAction = ImeAction.Next,
                                    ),
                                    modifier = Modifier.testTag("signup_email_input"),
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                // 4. State Dropdown
                                Column(modifier = Modifier.fillMaxWidth()) {
                                    Text(
                                        text = stringResource(id = R.string.auth_state_label),
                                        style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                        color = MaterialTheme.colorScheme.onSurface,
                                    )
                                    Spacer(modifier = Modifier.height(6.dp))
                                    ExposedDropdownMenuBox(
                                        expanded = stateDropdownExpanded,
                                        onExpandedChange = { stateDropdownExpanded = it },
                                    ) {
                                        OutlinedTextField(
                                            value = selectedState,
                                            onValueChange = {},
                                            readOnly = true,
                                            placeholder = {
                                                Text(
                                                    text = "Select your state",
                                                    style = MaterialTheme.typography.bodyLarge,
                                                    color = MaterialTheme.colorScheme.onSurfaceVariant.copy(alpha = 0.65f),
                                                )
                                            },
                                            leadingIcon = {
                                                Icon(
                                                    imageVector = Icons.Rounded.Map,
                                                    contentDescription = stringResource(id = R.string.cd_state_icon),
                                                    tint = MaterialTheme.colorScheme.primary,
                                                    modifier = Modifier.size(20.dp),
                                                )
                                            },
                                            trailingIcon = {
                                                ExposedDropdownMenuDefaults.TrailingIcon(expanded = stateDropdownExpanded)
                                            },
                                            shape = RoundedCornerShape(14.dp),
                                            colors = OutlinedTextFieldDefaults.colors(
                                                focusedContainerColor = MaterialTheme.colorScheme.surface,
                                                unfocusedContainerColor = MaterialTheme.colorScheme.background,
                                                focusedBorderColor = MaterialTheme.colorScheme.primary,
                                                unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                                            ),
                                            modifier = Modifier
                                                .fillMaxWidth()
                                                .menuAnchor(MenuAnchorType.PrimaryNotEditable)
                                                .testTag("signup_state_dropdown"),
                                        )
                                        ExposedDropdownMenu(
                                            expanded = stateDropdownExpanded,
                                            onDismissRequest = { stateDropdownExpanded = false },
                                            containerColor = MaterialTheme.colorScheme.surface,
                                        ) {
                                            INDIAN_STATES.forEach { stateName ->
                                                DropdownMenuItem(
                                                    text = {
                                                        Text(
                                                            text = stateName,
                                                            style = MaterialTheme.typography.bodyLarge,
                                                        )
                                                    },
                                                    onClick = {
                                                        selectedState = stateName
                                                        stateDropdownExpanded = false
                                                        errorMessage = null
                                                    },
                                                )
                                            }
                                        }
                                    }
                                }

                                Spacer(modifier = Modifier.height(12.dp))

                                // 5. City
                                AuthInputField(
                                    value = city,
                                    onValueChange = {
                                        city = it
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_city_label),
                                    placeholder = "e.g. Bhubaneswar, Lucknow, Pune",
                                    leadingIcon = Icons.Rounded.LocationCity,
                                    leadingIconDescription = stringResource(id = R.string.cd_city_icon),
                                    keyboardOptions = KeyboardOptions(
                                        capitalization = KeyboardCapitalization.Words,
                                        imeAction = ImeAction.Next,
                                    ),
                                    modifier = Modifier.testTag("signup_city_input"),
                                )

                                Spacer(modifier = Modifier.height(12.dp))

                                // 6. Password
                                AuthInputField(
                                    value = signUpPassword,
                                    onValueChange = {
                                        signUpPassword = it
                                        errorMessage = null
                                    },
                                    label = stringResource(id = R.string.auth_password_label),
                                    placeholder = "Create password (min 6 chars)",
                                    leadingIcon = Icons.Rounded.Lock,
                                    leadingIconDescription = stringResource(id = R.string.cd_password_icon),
                                    visualTransformation = if (signUpPasswordVisible) {
                                        VisualTransformation.None
                                    } else {
                                        PasswordVisualTransformation()
                                    },
                                    trailingContent = {
                                        IconButton(onClick = { signUpPasswordVisible = !signUpPasswordVisible }) {
                                            Icon(
                                                imageVector = if (signUpPasswordVisible) {
                                                    Icons.Rounded.VisibilityOff
                                                } else {
                                                    Icons.Rounded.Visibility
                                                },
                                                contentDescription = stringResource(id = R.string.cd_toggle_password),
                                                tint = MaterialTheme.colorScheme.onSurfaceVariant,
                                            )
                                        }
                                    },
                                    keyboardOptions = KeyboardOptions(
                                        keyboardType = KeyboardType.Password,
                                        imeAction = ImeAction.Done,
                                    ),
                                    modifier = Modifier.testTag("signup_password_input"),
                                )

                                Spacer(modifier = Modifier.height(12.dp))
                                ErrorBanner(errorMessage = errorMessage)
                                Spacer(modifier = Modifier.height(8.dp))

                                Button(
                                    onClick = {
                                        when {
                                            fullName.trim().length < 2 ->
                                                errorMessage = "Please enter your full name."
                                            mobileNumber.length != 10 ->
                                                errorMessage = "Please enter a valid 10-digit mobile number."
                                            selectedState.isBlank() ->
                                                errorMessage = "Please select your state."
                                            city.trim().length < 2 ->
                                                errorMessage = "Please enter your city."
                                            signUpPassword.length < 6 ->
                                                errorMessage = "Password must be at least 6 characters."
                                            else -> {
                                                errorMessage = null
                                                otpCode = ""
                                                authStep = AuthStep.OTP
                                            }
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("signup_submit_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                    ),
                                ) {
                                    Text(
                                        text = stringResource(id = R.string.auth_sign_up_cta),
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }
                            }

                            AuthStep.OTP -> {
                                IconButton(
                                    onClick = {
                                        errorMessage = null
                                        authStep = AuthStep.SIGNUP
                                    },
                                    modifier = Modifier.testTag("otp_back_button"),
                                ) {
                                    Icon(
                                        imageVector = Icons.AutoMirrored.Rounded.ArrowBack,
                                        contentDescription = "Back to sign up",
                                    )
                                }

                                Spacer(modifier = Modifier.height(4.dp))

                                Text(
                                    text = stringResource(id = R.string.auth_otp_title),
                                    style = MaterialTheme.typography.headlineMedium,
                                    color = MaterialTheme.colorScheme.onSurface,
                                )
                                Spacer(modifier = Modifier.height(6.dp))
                                Text(
                                    text = "Enter the 4-digit code sent to +91 $mobileNumber to complete registration for ${fullName.trim()}.",
                                    style = MaterialTheme.typography.bodyMedium,
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                )

                                Spacer(modifier = Modifier.height(24.dp))

                                OtpCodeInput(
                                    otpValue = otpCode,
                                    onOtpChange = {
                                        otpCode = it
                                        errorMessage = null
                                    },
                                )

                                Spacer(modifier = Modifier.height(16.dp))
                                ErrorBanner(errorMessage = errorMessage)
                                Spacer(modifier = Modifier.height(12.dp))

                                Button(
                                    onClick = {
                                        if (otpCode.length < 4) {
                                            errorMessage = "Please enter the 4-digit OTP code."
                                        } else {
                                            onLoginSuccess(
                                                UserProfile(
                                                    name = fullName.trim(),
                                                    email = signUpEmail.trim().ifBlank { "Not added" },
                                                    mobile = "+91 $mobileNumber",
                                                    enrolledCourse = "DMLT / B.Sc. MLT",
                                                    state = selectedState,
                                                    city = city.trim(),
                                                )
                                            )
                                        }
                                    },
                                    modifier = Modifier
                                        .fillMaxWidth()
                                        .height(54.dp)
                                        .testTag("otp_verify_button"),
                                    shape = RoundedCornerShape(14.dp),
                                    colors = ButtonDefaults.buttonColors(
                                        containerColor = MaterialTheme.colorScheme.primary,
                                        contentColor = MaterialTheme.colorScheme.onPrimary,
                                    ),
                                ) {
                                    Text(
                                        text = stringResource(id = R.string.auth_otp_cta),
                                        style = MaterialTheme.typography.labelLarge,
                                    )
                                }

                                Spacer(modifier = Modifier.height(8.dp))
                                Box(
                                    modifier = Modifier.fillMaxWidth(),
                                    contentAlignment = Alignment.Center,
                                ) {
                                    TextButton(
                                        onClick = {
                                            otpCode = "1234"
                                            errorMessage = null
                                        },
                                    ) {
                                        Text(
                                            text = "Resend / Auto-fill Demo Code",
                                            style = MaterialTheme.typography.labelMedium.copy(fontWeight = FontWeight.SemiBold),
                                            color = MaterialTheme.colorScheme.primary,
                                        )
                                    }
                                }
                            }
                        }
                    }
                }
            }

            Spacer(modifier = Modifier.height(18.dp))

            if (authStep != AuthStep.OTP) {
                Row(
                    horizontalArrangement = Arrangement.Center,
                    verticalAlignment = Alignment.CenterVertically,
                ) {
                    Text(
                        text = if (authStep == AuthStep.LOGIN) {
                            "New to MLT Pathshala? "
                        } else {
                            "Already have an account? "
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    Text(
                        text = if (authStep == AuthStep.LOGIN) "Create Account" else "Sign In",
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary,
                        modifier = Modifier
                            .clickable {
                                errorMessage = null
                                authStep = if (authStep == AuthStep.LOGIN) AuthStep.SIGNUP else AuthStep.LOGIN
                            }
                            .padding(vertical = 8.dp, horizontal = 4.dp)
                            .testTag("switch_auth_mode_text"),
                    )
                }
            }

            Spacer(modifier = Modifier.height(12.dp))
        }
    }

    if (showForgotDialog) {
        AlertDialog(
            onDismissRequest = { showForgotDialog = false },
            containerColor = MaterialTheme.colorScheme.surface,
            title = {
                Text(
                    text = "Reset Password",
                    style = MaterialTheme.typography.titleLarge,
                )
            },
            text = {
                Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                    Text(
                        text = if (forgotSent) {
                            "If an account exists for $forgotInput, password reset instructions have been prepared."
                        } else {
                            "Enter your registered email or mobile number to receive reset instructions."
                        },
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant,
                    )
                    if (!forgotSent) {
                        OutlinedTextField(
                            value = forgotInput,
                            onValueChange = { forgotInput = it },
                            placeholder = { Text("Email or mobile number") },
                            singleLine = true,
                            shape = RoundedCornerShape(12.dp),
                            modifier = Modifier.fillMaxWidth(),
                        )
                    }
                }
            },
            confirmButton = {
                Button(
                    onClick = {
                        if (!forgotSent && forgotInput.isNotBlank()) {
                            forgotSent = true
                        } else {
                            showForgotDialog = false
                        }
                    },
                    shape = RoundedCornerShape(10.dp),
                ) {
                    Text(if (forgotSent) "Done" else "Send Reset Link")
                }
            },
            dismissButton = {
                if (!forgotSent) {
                    TextButton(onClick = { showForgotDialog = false }) {
                        Text("Cancel")
                    }
                }
            },
        )
    }
}

@Composable
private fun ErrorBanner(errorMessage: String?) {
    if (errorMessage != null) {
        Surface(
            modifier = Modifier
                .fillMaxWidth()
                .padding(bottom = 10.dp),
            shape = RoundedCornerShape(12.dp),
            color = MaterialTheme.colorScheme.errorContainer,
        ) {
            Row(
                modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                Icon(
                    imageVector = Icons.Rounded.ErrorOutline,
                    contentDescription = null,
                    tint = MaterialTheme.colorScheme.error,
                    modifier = Modifier.size(18.dp),
                )
                Spacer(modifier = Modifier.width(8.dp))
                Text(
                    text = errorMessage,
                    style = MaterialTheme.typography.bodyMedium,
                    color = MaterialTheme.colorScheme.onErrorContainer,
                )
            }
        }
    }
}
