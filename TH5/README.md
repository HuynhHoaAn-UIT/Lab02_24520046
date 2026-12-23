# TH5 - GridView và Spinner (24520046)

Project Android độc lập, Java native, không cần thư viện ngoài hay Internet khi chạy ứng dụng.

- Mở app: hiển thị sẵn Pizza, Burger, Mì ramen và Sushi trong GridView 2 cột.
- Nhập tên, chọn hình có sẵn bằng Spinner (có xem trước), chọn khuyến mãi và nhấn Thêm món ăn.
- Món khuyến mãi có dấu ★; adapter cập nhật ngay.
- Các hình minh họa vector được lưu trong `res/drawable`.

## Chạy
Mở riêng thư mục TH5 bằng Android Studio. Dùng Gradle JDK 21 (hoặc 17), Android SDK 35.
Chờ Gradle Sync, bật emulator và Run. Hoặc PowerShell:
```powershell
.\gradlew.bat assembleDebug
adb install -r .\app\build\outputs\apk\debug\app-debug.apk
adb shell am start -n com.example.th5/.MainActivity
```
