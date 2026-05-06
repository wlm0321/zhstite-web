function doSelect(record){
	document.all.aac001.value=record.aac001;
	getIc05(document.all.aac001.value,document.all.aae140.value,getIc05Succ,null);
	document.all.aac003.value=record.aac003;
	document.all.aae135.value=record.aae135;
	document.all.eac001.value=record.eac001;
}
function sele(){
getIc05(document.all.aac001.value,document.all.aae140.value,getIc05Succ,null);
}
function getIc05Succ(response){
	if(response.data.length==1){
	 	document.all.aaz308.value=response.data[0].aaz308;
	 	document.all.eac157.value=response.data[0].aae013;//dateTranStr(response.data[0].eac157);
	 	document.all.aae042.value=response.data[0].aae042;
	}
}
function dateTranStr(date){
	//var year = date.getFullYear(); 
    var month =(date.getMonth() + 1).toString(); 
    var day = (date.getDate()).toString();  
    if (month.length == 1) { 
       month = "0" + month; 
    } 
  if (day.length == 1) { 
      day = "0" + day; 
  }
  var dateTime = year + "-" + month + "-" + day;
  return dateTime; 
}
function save(){
	odin.submit(BenefitOncePayXGForm,saveSucc,null)
}
function saveSucc(){
	alert("保存成功");
	odin.reset();
}
function doReset(){
 odin.reset();
}

