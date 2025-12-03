import 'package:freezed_annotation/freezed_annotation.dart';

part 'models.freezed.dart';

// --- ENUM: AppRole ---
// Ya lo migramos previamente en 'di/models.dart', pero lo repetimos aquí
// por si quieres mantener la separación de modelos de dominio.
enum AppRole { CLIENT, SUPPLIER }

// --- DATA CLASS: Session ---
@freezed
class Session with _$Session {
  const factory Session({
    required String token,
    required AppRole role,
  }) = _Session;
}