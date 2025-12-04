# Phân tích Hiệu năng Internal vs External Sorting: Ứng dụng trong Big Data

## Giới thiệu

Dự án này minh họa và so sánh hiệu năng giữa ba thuật toán sắp xếp:

- **QuickSort** (sắp xếp nội bộ – Internal Sort)
- **HeapSort** (sắp xếp nội bộ – Internal Sort)
- **ExternalMergeSort** (sắp xếp ngoài – External Sort, dùng file tạm)

Kết quả được ghi vào file `sorting_results.csv` để phân tích hiệu năng theo:

- Loại dữ liệu (RANDOM, SORTED, REVERSED)
- Kích thước mảng (10,000 – 50,000)
- Thời gian thực thi (ms)
- Bộ nhớ sử dụng (bytes)

---

## Cấu trúc thư mục

SortingProject/
│
├── src/
│ └── sorting/
│ ├── Sorter.java
│ ├── QuickSort.java
│ ├── HeapSort.java
│ ├── ExternalMergeSort.java
│ ├── MemoryUtils.java
│ ├── CSVLogger.java
│ ├── DataGenerator.java
│ └── DemoMain.java
│
└── (sẽ sinh file) sorting_results.csv

## Chạy chương trình

### Di chuyển đến thư mục SortingProject

cd SortingProject

### Biên dịch

`javac -d out src/sorting/*.java`

### Chạy demo

`java -cp out sorting.DemoMain`
