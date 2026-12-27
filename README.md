# OBD2 Cockpit Pro (Android SPP 2.0/3.0)

วิธีสร้างไฟล์ `.apk` บน GitHub แบบง่าย (ไม่ต้องลงโปรแกรมในเครื่อง)

1. แตกไฟล์ `OBD2CockpitPro-GitHub.zip` ออกมาเป็นโฟลเดอร์
2. สมัคร/เข้าสู่ระบบ GitHub แล้วกด **New repository** ตั้งชื่อ `OBD2CockpitPro` (เลือก Public) และกด **Create repository**
3. ในหน้า repository กดลิงก์ **uploading an existing file** (หรือเมนู **Add file → Upload files**)
4. เปิดเข้าไป **ข้างใน** โฟลเดอร์ที่แตกไฟล์ไว้ แล้วเลือก **ทุกไฟล์และทุกโฟลเดอร์ข้างใน** (รวม `.github`, `app`, `build.gradle.kts`, `gradle.properties`, `settings.gradle.kts`, `README.md`) ลากไปวางในหน้าเว็บ GitHub
   - **สำหรับเครื่อง Mac:** หากมองไม่เห็นโฟลเดอร์ `.github` ให้กด `Cmd + Shift + .` เพื่อแสดงโฟลเดอร์ที่ซ่อนไว้ก่อน
   - **สำคัญ:** อย่าวางโฟลเดอร์นอกสุด (`OBD2CockpitPro-GitHub`) ทั้งก้อน เพราะจะทำให้ GitHub หาไฟล์ `.github/workflows/build-apk.yml` ไม่เจอ
5. เลื่อนลงมากดปุ่มสีเขียว **Commit changes** (ใช้ branch `main`)
6. ไปที่แท็บ **Actions** ด้านบน → รอจนงาน **Build OBD2 Cockpit APK** ขึ้นเครื่องหมายถูกสีเขียว
7. คลิกเข้าไปในงานนั้น → ลงมาที่ส่วน **Artifacts** → กดดาวน์โหลด **`obd2-cockpit-debug-apk`** → แตกไฟล์ `.zip` จะได้ไฟล์ **`app-debug.apk`** ไปติดตั้งบนจอแอนดรอยด์ 9 นิ้วและมือถือได้เลยครับ
