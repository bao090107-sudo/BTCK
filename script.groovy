$(document).ready(function() {
    $(".the-tour-link").hover(
        function() {
            $(this).find(".thong-tin-tour-overlay").css("background-color", "rgba(0, 0, 0, 0.75)");
        }, 
        function() {
            $(this).find(".thong-tin-tour-overlay").css("background-color", "rgba(0, 0, 0, 0.6)");
        }
    );
    $('.nut-kham-pha').on('click', function(e) {
        e.preventDefault();
        var target = $(this).attr('href');
        $('html, body').animate({
            scrollTop: $(target).offset().top - 80 
        }, 800);
    });
});