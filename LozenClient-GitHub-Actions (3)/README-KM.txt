LOZEN CLIENT source project

Build ដោយ GitHub Actions:
1. បង្កើត repository ថ្មីនៅ https://github.com/new
2. Upload file ទាំងអស់នៅក្នុង folder LozenClient-Source ទៅ repository (រួមទាំង folder .github/workflows)។
3. ចុច Commit changes។
4. ចូល tab Actions ហើយបើក workflow "Build Lozen Client"។
5. ពេល run ចប់ដោយជោគជ័យ ចុចលើ run នោះ ហើយទាញយក artifact "LozenClient-1.21.11"។
6. Extract ZIP artifact ដើម្បីយក JAR នៅក្នុង build/libs។

ចំណាំ: GitHub Actions នឹង compile source project។ ប្រសិនបើមាន error ក្នុង code/dependencies នោះ workflow នឹងបង្ហាញ Build failed ហើយត្រូវកែសម្រួលមុននឹងមាន JAR។
