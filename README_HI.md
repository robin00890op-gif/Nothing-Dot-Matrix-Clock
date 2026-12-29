# BLINK Premium Widgets — Android Home Screen Widgets

इस प्रोजेक्ट में 3 Android Home Screen widgets हैं: Digital Clock, Calendar और Battery.

## APK बनाने का तरीका
1. GitHub repository में इस ZIP की फाइलें upload करें और folder structure ज्यों का त्यों रखें।
2. GitHub में Actions tab खोलें।
3. “Build BLINK Widgets APK” चुनें और “Run workflow” दबाएँ।
4. Build पूरा होने पर नीचे Artifacts में `blink-premium-widgets-apk` ZIP डाउनलोड करें। उसके अंदर `app-debug.apk` होगा।
5. APK फोन में install करें। फिर Home Screen को long-press → Widgets → BLINK Premium Widgets चुनें।

## जरूरी बातें
- APK install होने के बाद widget चलाने के लिए provider app installed रहना जरूरी है; रोज app खोलने की जरूरत नहीं।
- Android widget framework सामान्य periodic refresh को 30 मिनट से कम पर सीमित करता है; इस शुरुआती clock build में हर मिनट बदलने की गारंटी नहीं है।
- यह source project है, तैयार APK नहीं।
- Debug APK है; इसे केवल अपने फोन पर परीक्षण के लिए उपयोग करें।
