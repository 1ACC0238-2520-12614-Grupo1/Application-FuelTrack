import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../login_models.dart'; // Importa LoginState y loginProvider
import '../../../router/models.dart'; // Importa AppRole
import '../../../router/app_router.dart'; // Importa sessionProvider

// Definición de la función de redirección (fun onLoggedAsClient: () -> Unit)
typedef LoginCallback = void Function();

class LoginScreen extends ConsumerStatefulWidget {
  // Las callbacks ahora se manejan a través de Riverpod y GoRouter en la UI
  final LoginCallback onLoggedAsClient;
  final LoginCallback onLoggedAsSupplier;

  const LoginScreen({
    super.key,
    required this.onLoggedAsClient,
    required this.onLoggedAsSupplier,
  });

  @override
  ConsumerState<LoginScreen> createState() => _LoginScreenState();
}

class _LoginScreenState extends ConsumerState<LoginScreen> {
  // State local de la UI (similar a showPassword by remember { mutableStateOf(false) })
  bool _showPassword = false;
  bool _rememberMe = true;

  // El 'LaunchedEffect' de Compose se implementa aquí con ref.listen
  @override
  void initState() {
    super.initState();
    WidgetsBinding.instance.addPostFrameCallback((_) {
      // Escucha el resolvedRole y ejecuta la redirección (LaunchedEffect)
      ref.listen<LoginState>(loginProvider, (previous, next) {
        if (next.resolvedRole != null) {
          // Actualizar el provider de sesión global
          ref.read(sessionProvider.notifier).state = Session(
            token: 'fake_token',
            role: next.resolvedRole!,
          );

          // Ejecutar la redirección
          if (next.resolvedRole == AppRole.CLIENT) {
            widget.onLoggedAsClient();
          } else if (next.resolvedRole == AppRole.SUPPLIER) {
            widget.onLoggedAsSupplier();
          }
          // Limpiar el estado del Notifier (clearRole)
          ref.read(loginProvider.notifier).clearRole();
        }
      });
    });
  }

  @override
  Widget build(BuildContext context) {
    // Escucha el ViewModel (val s = vm.state)
    final state = ref.watch(loginProvider);
    final notifier = ref.read(loginProvider.notifier);

    // (Implementación de UI, omitida por brevedad, pero usa state.email, notifier.onEmailChange, etc.)
    return Scaffold(
      appBar: AppBar(title: const Text("Login Migrated")),
      body: Center(
        child: Padding(
          padding: const EdgeInsets.all(24.0),
          child: Column(
            mainAxisAlignment: MainAxisAlignment.center,
            children: [
              // 1. Campo Correo (Input)
              TextField(
                onChanged: notifier.onEmailChange,
                decoration: const InputDecoration(labelText: "Correo"),
              ),
              const SizedBox(height: 16),
              // 2. Campo Contraseña (Input)
              TextField(
                onChanged: notifier.onPasswordChange,
                obscureText: !_showPassword,
                decoration: InputDecoration(
                  labelText: "Contraseña",
                  suffixIcon: IconButton(
                    icon: Icon(_showPassword ? Icons.visibility_off : Icons.visibility),
                    onPressed: () => setState(() => _showPassword = !_showPassword),
                  ),
                ),
              ),
              const SizedBox(height: 24),
              // 3. Botón Entrar (Submit)
              ElevatedButton(
                onPressed: (state.loading || state.email.isEmpty || state.password.isEmpty)
                    ? null
                    : notifier.submit,
                child: Text(state.loading ? "Validando…" : "Entrar"),
              ),
              // 4. Checkbox Recuerdame
              Row(
                children: [
                  Checkbox(
                    value: _rememberMe,
                    onChanged: (v) => setState(() => _rememberMe = v ?? false),
                  ),
                  const Text("Recuérdame"),
                ],
              ),
            ],
          ),
        ),
      ),
    );
  }
}