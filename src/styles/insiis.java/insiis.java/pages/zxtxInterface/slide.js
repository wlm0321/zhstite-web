
$(document).ready(function() {
	
$(".zj_pull").click(function(){
    $(".stup").slideToggle("slow");
  });

 var toggle = true;
$(".zj_pull").click(function() {
	if (toggle) {
		$(".zj_pull").attr("src", "img/zj7.png")
		toggle = false;
	} else {
		$(".zj_pull").attr("src", "img/zj6.png")
		toggle = true;
	}
});

//鐐瑰嚮#zj_cue鏃惰闃绘鍐掓场锛屽惁鍒?popup鏄笉鏄剧ず鐨勶紝
        //鍥犱负鍐掓场浜嗭紝浼氭墽琛屽埌涓嬮潰鐨勬柟娉曘€?
        function stopPropagation(e) {
        	
            var ev = e || window.event;
            if (ev.stopPropagation) {
                ev.stopPropagation();
            }
            else if (window.event) {
                window.event.cancelBubble = true;//鍏煎IE
            }
        }
        $("#zj_cue").click(function (e) {
            $("#popup").css("visibility","visible");
            stopPropagation(e);
        });
        $(document).bind('click', function () {
            $("#popup").css("visibility","hidden");
        });
        $("#popup").click(function (e) {
            stopPropagation(e);
        });
   
  });
  

