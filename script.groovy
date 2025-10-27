$(document).ready(function() {
    
    // Khởi tạo các thành phần Bootstrap nếu cần (ví dụ: Tooltip, Popover)
    // var tooltipTriggerList = [].slice.call(document.querySelectorAll('[data-bs-toggle="tooltip"]'))
    // var tooltipList = tooltipTriggerList.map(function (tooltipTriggerEl) {
    //     return new bootstrap.Tooltip(tooltipTriggerEl)
    // });

    // Hiệu ứng Hover - Đã xử lý chủ yếu bằng CSS, nhưng có thể dùng JS để kiểm tra/thêm class
    // Ví dụ: Kích hoạt một hành động khi click (đã dùng thẻ <a> nên không cần JS cho việc chuyển trang)
    
    /* * jQuery cho hiệu ứng hover: 
    * Mặc dù đã dùng CSS cho hiệu ứng opacity, 
    * bạn có thể dùng jQuery để thêm/bỏ class nếu muốn phức tạp hơn.
    * Đoạn code dưới chỉ là ví dụ minh họa cách sử dụng jQuery:
    */
    
    // Khi di chuột vào thẻ tour
    $(".the-tour-link").hover(
        function() {
            // Hiệu ứng khi chuột đi vào
            // Ví dụ: Thay đổi màu nền của overlay cơ bản
            $(this).find(".thong-tin-tour-overlay").css("background-color", "rgba(0, 0, 0, 0.75)");
        }, 
        function() {
            // Hiệu ứng khi chuột đi ra
            // Trở về màu nền mặc định
            $(this).find(".thong-tin-tour-overlay").css("background-color", "rgba(0, 0, 0, 0.6)");
        }
    );

    // Xử lý cuộn mượt khi bấm vào nút "Xem các Tour"
    $('.nut-kham-pha').on('click', function(e) {
        e.preventDefault();
        var target = $(this).attr('href');
        $('html, body').animate({
            scrollTop: $(target).offset().top - 80 // Trừ đi một khoảng cách cho header
        }, 800);
    });
    
});