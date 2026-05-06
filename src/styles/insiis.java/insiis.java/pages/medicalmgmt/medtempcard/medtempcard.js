function getPerInfo(record){
	document.all.aac001.value=record.aac001;
	document.all.aac003.value=record.aac003;
}
function save(){
	
}
function query(){
	
}
function insert_s(){
	if(document.all.aac001.value==""||document.all.aac001.value==null){
		alert("请先输入人员");
		return false;
	}
	if(document.all.eac051.value==""||document.all.eac051.value==null){
		alert("请输入卡号");
		return false;
	}
	
	
	odin.submit(document.medcardform,insertcardsuc,null);
}


function insertcardsuc(response){
		
			alert("新增成功");
		
	}
	function deletecardsuc(response){
			alert("删除成功");
	}
	

