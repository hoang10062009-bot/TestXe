# Hướng dẫn chạy

## Chạy local (Phần 1, 2)
    mvn test

## Phần 4: CI/CD
1. Tạo repo mới trống trên GitHub (VD: DeThi_Xe), KHÔNG tick "Add README".
2. Tại thư mục project:

       git init
       git add .
       git commit -m "Unit test + CI"
       git branch -M main
       git remote add origin https://github.com/<username>/DeThi_Xe.git
       git push -u origin main

3. Vào tab **Actions** trên GitHub, kiểm tra workflow "Java CI" có dấu tick xanh. Chụp màn hình để nộp.
