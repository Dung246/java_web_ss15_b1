Sai sót 1: Dùng LessThan thay vì LessThanEqual
LessThan nghĩa là: < maxPrice
Trong yêu cầu: ≤ maxPrice
Vì vậy, các sản phẩm có giá đúng bằng maxPrice sẽ bị loại


Sai sót 2: Thiếu điều kiện stockQuantity > 0
Yêu cầu nghiệp vụ:“bắt buộc phải còn hàng trong kho”
Nhưng method hiện tại:findByCategoryAndPriceLessThan(...)
 Không có điều kiện lọc tồn kho