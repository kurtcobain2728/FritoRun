# FritoRun (FR) - Design System & UI Requirements

Everything you do in the application must be in Spanish.


## 1. Project Overview
FritoRun is a mobile-first ride-hailing and delivery application focused on the Venezuelan market, offering both motorcycle (Moto-Taxi) and standard car taxi services. The final product will be developed natively in Kotlin for Android.

## 2. Design Principles
- **Aesthetic:** Minimalist, clean, and modern.
- **Shapes:** UI elements (buttons, inputs, cards) must have slightly rounded edges to provide a friendly yet professional feel. Avoid sharp, aggressive corners.
- **Whitespace:** Generous use of negative space to ensure high legibility and a clutter-free experience.

## 3. Color Palette
The design must strictly adhere to the following color palette:
- **Backgrounds & Negative Space:** White `#FFFFFF`
- **Typography & High Contrast Elements:** Black `#000000`
- **Primary Actions (Main buttons, crucial alerts):** Tiger Orange `#F58700`
- **Secondary Actions (Trust badges, KYC markers, secondary icons):** Dusty Grape `#7764A6`
- **Accents & Status (Ratings, notifications, active states):** Jasmine `#FFE085`

## 4. Required Views & Components

### A. Authentication Flow
- **Login Screen:** Clean interface featuring the FritoRun logo. Rounded input fields for "Correo Electrónico" and "Contraseña". Secondary text link in Dusty Grape for password recovery. Main action button in Tiger Orange ("Iniciar Sesión").
- **Register Screen:** Input fields for Name, Email, Phone, and C.I. Must include a clear, rounded toggle/selector for Account Type: "Usuario Convencional" or "Taxista". Main action button in Tiger Orange.

### B. Password Recovery Flow
- **Forgot Password:** Inputs for Email and C.I. 
- **Verification Code:** Non-editable display of Email and C.I., followed by 6 distinct, square input boxes for the code.
- **Reset Password:** Inputs for "Nueva Contraseña" and "Repetir Contraseña", both featuring a visibility toggle icon (eye icon from HeroIcons). Main update button in Tiger Orange.

### C. Alert System
- **Success Alert:** Clean modal (SweetAlert style) with a Dusty Grape/Green checkmark, "¡Contraseña cambiada con éxito!" text, and a Tiger Orange confirmation button.
- **Confirmation Alert:** Warning modal asking "¿Seguro que desea cancelar?" with a secondary cancel button and a primary Tiger Orange continue button.

### D. Dashboards (Mocked Data)
- **User Dashboard:** Greeting ("¡Bienvenido, [Nombre]!"). Quick action buttons for "Pedir Moto-Taxi" and "Pedir Taxi" accented in Dusty Grape. Search destination bar.
- **Driver Dashboard:** Greeting ("¡Bienvenido, [Taxista]!"). Central feature must be a large, prominent toggle button to "Iniciar Jornada" / "Detener Jornada" (VPN style switch). Mocked sections for weekly ranking and recent messages.

### E. Navigation & Profile
- **Bottom Navigation Bar:** Fixed at the bottom (Spotify style). Minimalist icons for "Inicio" (active state in Jasmine or Tiger Orange), "Chat", and "Más".
- **Profile / 'Más' View:** Clean list of settings (Account, History, Help). Must include a prominent, visually distinct "Cerrar Sesión" button in Tiger Orange.