| Tiêu chí                  | `@RestControllerAdvice`         | `@AfterThrowing`                     |
| ------------------------- | ------------------------------- | ------------------------------------ |
| Mục đích chính            | Xử lý exception toàn cục cho API | Bắt exception sau khi method ném lỗi |
| Tầng hoạt động            | Web Layer (Controller)          | Service Layer / AOP                  |
| Thời điểm chạy            | Khi exception đi lên Controller | Ngay sau khi method bị throw         |
| Can thiệp HTTP Response   |  Rất mạnh                       |  Không phù hợp                      |
| Tùy biến JSON trả về      |  Hoàn toàn                     |  Không trực tiếp                    |
| Set HTTP Status           |  Dễ dàng (`404`, `400`, `500`) |  Không nên                          |
| Ẩn StackTrace khỏi client |  Rất phù hợp                   |  Không xử lý response               |
| Ghi log nội bộ            |  Có thể nhưng không tối ưu     |  Rất phù hợp                        |
| Audit / Monitoring        |  Hạn chế                       |  Tốt                                |
| Làm sạch Service          |  Không cần try-catch           |  Không cần try-catch                |
| Theo dõi lỗi ngầm         |  Không chuyên                  |  Đúng mục đích AOP                  |
| Coupling với HTTP         | Cao                             | Thấp                                 |

Dùng:

@RestControllerAdvice

Dùng gì để Audit Log / ghi log bí mật?

Dùng:

@AfterThrowing