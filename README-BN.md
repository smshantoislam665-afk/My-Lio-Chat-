# LIO CHAT — Android starter

## গুরুত্বপূর্ণ
এটি একটি প্রাথমিক Android starter project। এটি এখনো সম্পূর্ণ chat app নয়। OTP login, Firestore data sync, media upload, groups, reactions, number-copy এবং production security এখনো বাস্তবায়িত হয়নি।

## Firebase config
তোমার Firebase Console থেকে ডাউনলোড করা `google-services.json` ফাইলটি `app/` ফোল্ডারের ভেতরে রাখবে।

## APK build (শুধু ফোন দিয়ে)
1. ZIP-টি GitHub-এ নতুন repository-তে upload করো এবং branch `main` রাখো।
2. `.github/workflows/android.yml` ফাইলটি repository-তে থাকতে হবে।
3. GitHub-এর Actions tab খুলে `Build LIO CHAT APK` নির্বাচন করো।
4. `Run workflow` চাপো।
5. Build সফল হলে workflow run-এর নিচে Artifacts থেকে `LIO-CHAT-debug-apk` ডাউনলোড করো।

এই project-এ Gradle Wrapper ফাইল নেই; GitHub Actions নিজেই Gradle 8.9 ইনস্টল করে build করবে, তাই wrapper অনুপস্থিত থাকলেও এই workflow কাজ করার জন্য সেট করা হয়েছে।
