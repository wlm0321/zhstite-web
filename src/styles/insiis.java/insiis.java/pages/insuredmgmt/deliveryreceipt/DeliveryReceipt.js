

function save(){
	var eca001 = document.all.eca001.value;
	if(eca001 == null || eca001 == ''){
		alert("请输入移交人");
		return false;
	}
	
	var eab009 = document.all.eab009.value;
	if(eab009 == null || eab009 == ''){
		alert("请输入移交鎮（街道）");
		return false;
	}
	
//	var eca002 = document.all.eca002.value;
//	if(eca002 == null || eca002 == ''){
//		alert("请输入接收人");
//		return false;
//	}
	
	var eca003 = document.all.eca003.value;
	if(eca003 == null || eca003 == ''){
		alert("请输入接收处室");
		return false;
	}
	
	var eca004 = document.all.eca004.value;
	if(eca004 == null || eca004 == ''){
		alert("请输入业务受理单号");
		return false;
	}
	
	var eca005 = document.all.eca005.value;
	if(eca005 == null || eca005 == ''){
		alert("请输入业务受理件数");
		return false;
	}
	
	odin.submit(document.deliveryreceiptForm_zhang, saveSucc, saveFail);

}
function saveSucc(response){
	var aaz002 = response.data;
	alert("保存成功");
	odin.billPrint("JX01011002",""," aaz002 "+aaz002,true);
	odin.reset();
}

function saveFail(response){
	odin.showErrorMessage(response);
}

