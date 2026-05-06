var procdate="";
var aab301="";
function selectLC(){
	procdate=document.all.aae002.value;
	aab301=document.all.aab301.value;
	if(procdate==null||procdate==""){
		alert("请先输入业务期！");
		return;
	}
	if(aab301==null||aab301==""){
		alert("请先选择所属区！");
		return;
	}
	if(confirm("确认发送财政！")){
		
		getSendNum(procdate,aab301,getSendNumSucc,null);
		
	}
	
}
function getSendNumSucc(response){
	if(response.data>0){
		if(confirm("当月已执行"+response.data+"次发送财政,是否再次发送?")){
			//操作日志处理
			var srtUserlog=odin.doOpLog('');
			//toxmlStub.js里面存在保存为操作日志信息修改内容
			toxml(procdate,aab301,srtUserlog,selectsucc,null);
		}
	}else{
		//操作日志处理
		var srtUserlog=odin.doOpLog('');
		//toxmlStub.js里面存在保存为操作日志信息修改内容
		toxml(procdate,aab301,srtUserlog,selectsucc,null);
	}
}
function selectsucc(){
//	document.all.sendResult.value="发送成功!";  
	odin.alert("发送财政成功!");
}
function selectfail(response){
//	if(response!=null){
//		odin.showErrorMessage("发送财政失败!"+response);
//	}else{
//		alert("发送财政失败!");
//	}
}

function aae002Change(){
		var aae002 = document.all.aae002.value;
    	if(aae002.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae002.value = "";
    		return;
    	}
	}

