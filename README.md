EntregadorSense - Projeto pronto para build (debug)
-------------------------------------------------
O ambiente onde eu gero arquivos aqui não permite compilar um .apk.
Eu preparei um projeto Android Studio completo que você pode abrir e construir localmente.

Passos para gerar o APK (no seu computador):
1. Baixe e extraia este zip.
2. Abra o diretório no Android Studio.
3. Aguarde o Gradle sincronizar (se necessário, instale o JDK 11).
4. Conecte um dispositivo Android ou use um emulador.
5. Execute no terminal do projeto: ./gradlew assembleDebug
6. O APK ficará em app/build/outputs/apk/debug/app-debug.apk

Observações:
- Para ativar a leitura de notificações: vá em Configurações > Acessibilidade > Serviços > EntregadorSense (ou use o botão do app).
- Para usar Google Distance Matrix, coloque sua API key nas strings e configure.
- Se quiser, eu ajusto o NotificationParser se você colar 3-5 notificações reais.
