# মোবাইল দিয়ে APK তৈরি করার নির্দেশনা

এই প্রকল্পে GitHub Actions workflow যোগ করা হয়েছে। ফলে Android ফোনের Chrome ব্রাউজার থেকেই APK build করা যাবে; ফোনে Android Studio লাগবে না।

## ধাপ ১ — GitHub অ্যাকাউন্ট
1. Chrome-এ https://github.com খুলুন এবং বিনামূল্যে অ্যাকাউন্ট তৈরি/লগইন করুন।
2. `New repository` চাপুন।
3. Repository name দিন `personal-note-android`; Public বা Private যেকোনোটি বেছে `Create repository` করুন।

## ধাপ ২ — ZIP আপলোড
1. নতুন repository-তে `Add file` → `Upload files` চাপুন।
2. এই ZIP-টি আগে ফোনে Extract করুন।
3. Extract করা `PersonalNoteAndroid` ফোল্ডারের ভেতরের সব ফাইল ও `.github` ফোল্ডারসহ আপলোড করুন। ZIP ফাইলটিকে ZIP হিসেবেই আপলোড করবেন না।
4. `Commit changes` চাপুন।

টিপ: GitHub-এর মোবাইল সাইটে hidden `.github` ফোল্ডার দেখাতে অসুবিধা হলে Chrome-এর Desktop site চালু করুন। `.github/workflows/android.yml` অবশ্যই repository-তে থাকতে হবে।

## ধাপ ৩ — APK তৈরি
1. Repository-র `Actions` ট্যাবে যান।
2. `Build Android APK` workflow খুলুন।
3. `Run workflow` চাপুন (push-এর পর স্বয়ংক্রিয়ভাবেও build শুরু হতে পারে)।
4. Build শেষ হলে সবুজ Success চিহ্ন আসবে।
5. নিচের `Artifacts` অংশে `PersonalNote-debug-apk` চাপুন। একটি ZIP নামবে।
6. ZIP Extract করে `app-debug.apk` ফাইলটি খুলুন।
7. Android অনুমতি চাইলে Chrome/Files-এর জন্য “Install unknown apps” অনুমতি দিন; তারপর Install চাপুন।

## গুরুত্বপূর্ণ সীমাবদ্ধতা
এটি প্রথম পর্যায়ের নোট-লেখা অ্যাপের APK তৈরি করবে। PDF export, Google Drive sign-in/backup/sync এবং PIN/biometric lock এখনো এই সোর্সে বাস্তবায়িত হয়নি। এগুলো যুক্ত না হওয়া পর্যন্ত সংবেদনশীল তথ্য রাখবেন না। Google Drive-এর OAuth সেটআপে আপনার নিজস্ব Google Cloud project ও Android signing SHA-1 লাগবে।
