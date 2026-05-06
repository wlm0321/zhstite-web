fucanSave = false;

function doSelect(record){
	//人员ID
	document.all.aac001.value = record.aac001;
	var aac001 = document.all.aac001.value;
	var aac001 = document.all.aac001.value;
	//人员证件编码 
	document.all.aae135.value = record.aae135;
	//人员姓名
	document.all.aac003.value = record.aac003;

}

function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		var aae042 = date.substr(0,6);
		document.all.aae042.value=aae042
		var aac001 = document.all.aac001.value
		alert(aae042);
		alert(aac001);
		checkpersno(aac001,aae042,checkpersnoSucc,null);									    
}
    
function checkpersnoSucc(response){
	document.all.aab001.value = response.data.aab001;
	document.all.aab004.value = response.data.aab004;
	document.all.aae140.value = response.data.aae140;
	document.all.aaz159.value = response.data.aaz159;
	document.all.eac046.value = response.data.eac046;
}   

function save(){
	odin.submit(this.funeralpayForm,saveSucc,null);
}

function saveSucc(response){
	alert("保存成功！");
	odin.reset();
}


