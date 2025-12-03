// Necesitas haber ejecutado build_runner después de esto
import 'package:freezed_annotation/freezed_annotation.dart';
import '../../router/models.dart'; // Importa AppRole
part 'login_models.freezed.dart';

// --- LoginState ---
@freezed
class LoginState with _$LoginState {
  const factory LoginState({
    @Default("") String email,
    @Default("") String password,
    @Default(false) bool loading,
    String? error,
    AppRole? resolvedRole, // Dependencia de AppRole
  }) = _LoginState;
}

// ----------------------------------------------------------------
// 2. Migración del ViewModel (LoginViewModel) a Notifier
// ----------------------------------------------------------------

import 'package:flutter_riverpod/flutter_riverpod.dart';
import '../../di/fake_repos_provider.dart'; // Para acceder a FakeRepos.currentRole

// Proveedor del Notifier de Login
final loginProvider = NotifierProvider<LoginNotifier, LoginState>(
  LoginNotifier.new,
);

class LoginNotifier extends Notifier<LoginState> {
  @override
  LoginState build() => const LoginState();

  void onEmailChange(String v) {
    state = state.copyWith(email: v);
  }

  void onPasswordChange(String v) {
    state = state.copyWith(password: v);
  }

  // Equivalente a la función submit() de Kotlin
  void submit() {
    state = state.copyWith(loading: true, error: null);

    // Regla simple: si el correo contiene "prov" → Proveedor; si no, Cliente
    final role = (state.email.toLowerCase().contains("prov"))
        ? AppRole.SUPPLIER
        : AppRole.CLIENT;

    // Asignar el rol al repositorio (similar a FakeRepos.currentRole = ...)
    // Esto es un efecto secundario que toca una dependencia global (FakeRepos)
    ref.read(fakeReposProvider).currentRole = role;

    state = state.copyWith(loading: false, resolvedRole: role);
  }

  void clearRole() {
    state = state.copyWith(resolvedRole: null);
  }
}