1. לא מתקמפל, Device הוא Abstract לכן אי אפשר לעשות new Device
2. כן מתקמפל, מופעל turnOn של Device ו-operate של RGBLight
3. לא מתקמפל, בגלל ש-d הוא Device, הוא לא יכול לגשת לפעות SmartLight. צריך לעשות downcast.
4. לא מתקמפל, גם צריך downcast.
5. לא מתקמפל, SmartLock הוא Final להכו אין לירוש ממנו.
6. כן מתקמפל, עבור SmartLight פעולה turnOn תהיה הפעולה הזאת.
7. לא מתקמפל, ל-RGBLight אין גישה ישירה, חייב להשתמש ב-setBrightness.
8. לא מתקמפל, setBrightness מחזיר SmartLight, שאין לו גישה ל-setColor.
