LOZEN CLIENT — Fabric / Minecraft Java 1.21.11

អ្វីដែលមានក្នុង build 0.2.0:
- Right Shift: បើក LOZEN menu
- H នៅក្នុង menu: បិទ/បើក HUD
- HUD បង្ហាញ FPS, CPS (left-click ក្នុង 1 វិនាទី) និង WASD
- Client-side only; មិនកែប្រែ server ឬផ្តល់អត្ថប្រយោជន៍បំពានលើ server ទេ។

តម្រូវការ:
- Minecraft Java 1.21.11
- Java 21
- Fabric Loader 0.18.4 ឬថ្មីជាងនេះ
- Fabric API 0.141.1+1.21.11

របៀប build លើ Windows:
1. ដំឡើង JDK 21 និង Gradle 9.x។
2. Extract folder នេះ។
3. បើក Command Prompt នៅក្នុង folder LozenClient-Source។
4. រត់: gradle build
5. ឯកសារ JAR នឹងនៅក្នុង build\libs\LozenClient-0.2.0.jar
6. ដាក់ JAR នោះក្នុង .minecraft\mods ហើយបើក Minecraft តាម Fabric 1.21.11។

ចំណាំ:
នេះជា source project ដែលត្រូវ build ជាមួយ Gradle ដើម្បីទាញ dependencies របស់ Minecraft/Fabric។
បរិស្ថានបង្កើតឯកសារនេះមិនអាចភ្ជាប់ internet ដើម្បីទាញ Gradle និង dependencies បានទេ ដូច្នេះមិនអាចអះអាងថាបាន build/test JAR ចុងក្រោយនៅទីនេះឡើយ។
