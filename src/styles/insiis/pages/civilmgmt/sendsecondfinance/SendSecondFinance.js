function selectLC(){
	var procdate=document.all.aae002.value;
	var aab301=document.all.aab301.value;
	if(procdate==null||procdate==""){
		alert("请先输入业务期！");
		return;
	}
	if(aab301==null||aab301==""){
		alert("请先选择所属区！");
		return;
	}
	//操作日志处理
	var srtUserlog=odin.doOpLog('');
	//alert("保存成功！");
	
	//toxmlStub.js里面存在保存为操作日志信息修改内容
	toxml(procdate,aab301,srtUserlog,selectsucc,selectfail);
}
function selectsucc(){
	odin.alert();
}
function selectfail(){
	alert();
}

function aae002Change(){
		var aae002 = document.all.aae002.value;
    	if(aae002.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae002.value = "";
    		return;
    	}
	}

