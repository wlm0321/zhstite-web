function selectLC(){
	var procdate=document.all.aae002.value;
	toxml(procdate,selectsucc,selectfail);
}
function selectsucc(){
	odin.alert("成功");
}
function selectfail(){
	alert("失败");
}

