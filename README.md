# Chaos Orb — Mod Minecraft 1.20.1 (Forge)

Mod thêm **Quả Cầu Hỗn Loạn (Chaos Orb)**: một vật phẩm ném ra, và khi nó
chạm đất, một trong nhiều hiệu ứng ngẫu nhiên sẽ xảy ra — không ai biết
trước điều gì sẽ đến, kể cả bạn!

Đây **không phải** một mod vũ khí/giáp/block bình thường — nó là một hệ
thống hiệu ứng ngẫu nhiên hoàn chỉnh, giống tinh thần "hộp may mắn" nhưng
được viết lại từ đầu và mang phong cách riêng.

## Tính năng

Ném quả cầu, nó bay đi như quả cầu tuyết, và khi va chạm sẽ ngẫu nhiên
kích hoạt **1 trong 11 hiệu ứng**:

| # | Hiệu ứng | Mô tả |
|---|----------|-------|
| 1 | ⚡ Sét đánh | Một tia sét giáng xuống vị trí va chạm |
| 2 | ✨ Pháo hoa | Một quả pháo hoa ngẫu nhiên màu sắc nổ tung |
| 3 | ⭐ Buff may mắn | Bạn nhận một hiệu ứng tốt ngẫu nhiên (tốc độ, nhảy cao, hồi máu, hấp thụ sát thương, may mắn, kháng lửa, tàng hình...) |
| 4 | 🌀 Lời nguyền vặt | Một hiệu ứng "quái" ngẫu nhiên (bay lơ lửng, buồn nôn, yếu đi, chậm chạp, mù tạm thời) — không nguy hiểm, chỉ vui thôi |
| 5 | 💰 Kho báu | Rơi ra 1-3 phần thưởng ngẫu nhiên (ngọc lục bảo, vàng, táo, ngọc ender, bình kinh nghiệm...) |
| 6 | 🐣 Đàn thú | 2-3 con gà/thỏ thân thiện xuất hiện quanh bạn |
| 7 | 🌼 Nở hoa | Cỏ xung quanh biến thành hoa đầy màu sắc |
| 8 | 🌀 Dịch chuyển | Bạn bị "giật" dịch chuyển ngắn đến vị trí gần đó |
| 9 | 🌧️ Mưa bất chợt | Trời đổ mưa ngay lập tức |
| 10 | 👁️ Phát sáng | Sinh vật gần đó phát sáng (nhìn xuyên tường) |
| 11 | 💥 Thác hỗn loạn | Kích hoạt CÙNG LÚC 2 hiệu ứng khác từ danh sách trên! |

## Công thức chế tạo

Xếp (không cần đúng vị trí — công thức không định hình):
**Ngọc Ender + Bột Lửa Blaze + Thuốc Súng + Nether Wart** → ra 4 Quả Cầu Hỗn Loạn.

## Cách build (cần máy có Internet, JDK 17)

1. Cài Java Development Kit 17 (bắt buộc cho Forge 1.20.1).
2. Mở terminal tại thư mục gốc của project này (chứa file `build.gradle`).
3. Nếu chưa có Gradle: cài Gradle 8.x, rồi chạy `gradle wrapper --gradle-version 8.1.1`
   để tự sinh `gradlew`/`gradlew.bat` (project này build trực tiếp bằng `gradle`,
   không cần wrapper — xem mục dưới).
4. Chạy: `gradle build`
5. Lần build đầu sẽ tự tải Forge MDK + các dependency (cần mạng, mất vài phút).
6. File `.jar` kết quả nằm trong `build/libs/chaosorb-1.0.0.jar`.
7. Copy file `.jar` đó vào thư mục `mods` của Minecraft (đã cài Forge 1.20.1 - 47.2.0).

## Cách build bằng GitHub Actions (không cần cài gì trên máy)

Project đã có sẵn file `.github/workflows/build.yml` tự động build ra `.jar`
trên server của GitHub, bạn chỉ cần trình duyệt:

1. Tạo tài khoản GitHub (nếu chưa có) tại github.com.
2. Tạo repository mới (New repository), đặt tên tuỳ ý, ví dụ `chaosorb`.
   Không cần tick "Add README" (repo trống là được).
3. Upload toàn bộ nội dung thư mục `chaosorb` lên repo đó — cách dễ nhất:
   vào trang repo trên GitHub, bấm "Add file" > "Upload files", kéo thả
   toàn bộ file/folder vào, rồi bấm "Commit changes".
   (Nếu quen dùng Git dòng lệnh thì `git add . && git commit -m "init" && git push` cũng được.)
4. Vào tab **Actions** ở đầu trang repo. GitHub sẽ tự chạy workflow
   "Build Chaos Orb mod" ngay sau khi bạn push code (mất khoảng 3-6 phút).
5. Khi thấy dấu tích xanh (hoàn tất), bấm vào lần chạy đó, kéo xuống mục
   **Artifacts**, tải file `chaosorb-jar.zip` về — bên trong là file `.jar` bạn cần.
6. Copy file `.jar` vào thư mục `mods` của Minecraft (đã cài Forge 1.20.1 - 47.2.0).

> Nếu build lỗi, vào tab Actions > chọn lần chạy bị lỗi > xem log đỏ, gửi
> đoạn lỗi đó cho mình để mình sửa code giúp bạn.

## Cách chỉnh sửa / mở rộng

- `ChaosEffects.java`: **trái tim của mod**. Mỗi hiệu ứng là một `ChaosEffect`
  (lambda). Muốn thêm hiệu ứng mới: viết một `ChaosEffect` mới rồi thêm vào
  danh sách `BASE_EFFECTS`.
- `ChaosOrbItem.java`: đổi âm thanh, tốc độ ném, số lượng vật phẩm khi dùng.
- `ChaosOrbEntity.java`: đổi hành vi khi quả cầu bay/va chạm.
- `ModCreativeModeTabs.java`: đổi tab sáng tạo, icon.
- `chaos_orb.json` (recipes): đổi nguyên liệu chế tạo.
- `chaos_orb.png` (textures/item): texture hiện tại được tạo tự động bằng
  code — bạn nên thay bằng texture đẹp hơn (dùng Blockbench hoặc vẽ tay).
- `en_us.json` / `vi_vn.json`: đổi tên vật phẩm, tin nhắn hiệu ứng.

## Cấu trúc thư mục

```
chaosorb/
├── build.gradle
├── settings.gradle
├── gradle.properties
├── .github/workflows/build.yml
└── src/main/
    ├── java/com/example/chaosorb/
    │   ├── ChaosOrbMod.java              (class chính + đăng ký renderer)
    │   ├── item/
    │   │   ├── ModItems.java             (đăng ký item)
    │   │   └── ChaosOrbItem.java         (logic ném quả cầu)
    │   ├── entity/
    │   │   ├── ModEntities.java          (đăng ký entity)
    │   │   └── ChaosOrbEntity.java       (logic bay + va chạm)
    │   ├── chaos/
    │   │   ├── ChaosEffect.java          (interface cho 1 hiệu ứng)
    │   │   └── ChaosEffects.java         (toàn bộ 11 hiệu ứng ngẫu nhiên)
    │   └── registry/
    │       └── ModCreativeModeTabs.java  (tab sáng tạo riêng)
    └── resources/
        ├── META-INF/mods.toml
        ├── pack.mcmeta
        ├── assets/chaosorb/
        │   ├── lang/{en_us,vi_vn}.json
        │   ├── models/item/chaos_orb.json
        │   └── textures/item/chaos_orb.png
        └── data/chaosorb/recipes/chaos_orb.json
```
