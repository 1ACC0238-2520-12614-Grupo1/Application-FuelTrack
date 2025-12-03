import 'package:flutter/material.dart';
import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../../../di/fake_repos_provider.dart'; // Importa FakeRepos si es necesario

class ProfileScreen extends ConsumerStatefulWidget {
  // Las callbacks onLogout/onGoToPayment se manejan vía GoRouter
  final VoidCallback onLogout; // No se usa directamente en Flutter, se usa GoRouter

  const ProfileScreen({
    super.key,
    required this.onLogout, // Se pasaría si usaras un Navigator simple
  });

  @override
  ConsumerState<ProfileScreen> createState() => _ProfileScreenState();
}

class _ProfileScreenState extends ConsumerState<ProfileScreen> {
  // Estado local (similar a remember { mutableStateOf(true) })
  bool notifEnabled = true;
  String defaultZone = "Lima";
  double volumePref = 5000.0;

  @override
  Widget build(BuildContext context) {
    // La navegación a Pago se haría con: context.go('/payment') o context.goToPayment()

    return Scaffold(
      // El App Bar se omite si ClientShell lo pone
      body: SingleChildScrollView(
        padding: const EdgeInsets.all(16.0),
        child: Column(
          children: [
            // ... Aquí va la lógica de UI: Header, Switch, Slider, etc.

            // Slider (Ejemplo de migración de control)
            Slider(
              value: volumePref,
              onChanged: (v) => setState(() => volumePref = v.clamp(1000.0, 20000.0)),
              min: 1000,
              max: 20000,
              divisions: (20000 - 1000) ~/ 500, // Ajuste de pasos
            ),

            // Botón Logout
            OutlinedButton(
              onPressed: () {
                // Aquí se limpiaría la sesión de Riverpod y se redirigiría a /login
              },
              child: const Text("Cerrar sesión"),
            ),
          ],
        ),
      ),
    );
  }
}