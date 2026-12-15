# আমার ব্যক্তিগত নোট — Android প্রাথমিক প্রকল্প

এই প্রকল্পটি একটি Android Studio/Kotlin অ্যাপের ভিত্তি:
- Room ডেটাবেজে অফলাইন নোট সংরক্ষণ
- নোট তৈরি, সম্পাদনা, মুছে ফেলা ও সার্চ
- বাংলা শিরোনাম/লেখা
- ফোল্ডার নাম ও পছন্দের নোট

## কীভাবে চালাবেন
1. কম্পিউটারে Android Studio ইনস্টল করুন।
2. ZIP ফাইলটি Extract করুন।
3. Android Studio থেকে `PersonalNoteAndroid` ফোল্ডার Open করুন।
4. Gradle sync শেষ হলে Run চাপুন।
5. USB debugging চালু করে Android ফোনে চালাতে পারবেন।

## গুরুত্বপূর্ণ: এই সংস্করণে এখনো যুক্ত হয়নি
Google Drive OAuth/আপলোড-ডাউনলোড, PDF export, PIN/Biometric lock, স্বয়ংক্রিয় ব্যাকআপ ও পূর্ণ ব্যাকআপ পুনরুদ্ধার। এগুলোর জন্য Google Cloud Console-এ OAuth consent screen এবং Android OAuth client/SHA-1 সেটআপ করতে হবে। এগুলো ভুয়া সংযোগ দেখিয়ে রাখা হয়নি; পরবর্তী ধাপে বাস্তব সংযোগ যুক্ত করতে হবে।

## Google Drive সংযোগের প্রস্তুতি
- Google Cloud Console-এ একটি project তৈরি করুন।
- Google Drive API চালু করুন।
- OAuth consent screen কনফিগার করুন।
- Android OAuth client তৈরি করুন; package name `com.example.personalnote` এবং আপনার signing certificate-এর SHA-1 দিতে হবে।
- তৈরি করা client configuration দিয়ে Drive sign-in/backup implementation সম্পন্ন করতে হবে।

## নিরাপত্তা
বর্তমান প্রাথমিক সংস্করণে PIN lock নেই। ব্যক্তিগত/সংবেদনশীল নোট রাখার আগে নিরাপত্তা ফিচার যুক্ত করা জরুরি। ডেটাবেজটি অ্যাপের private storage-এ থাকে; অ্যাপ uninstall করলে Android সাধারণত সেটি মুছে দেয়।
