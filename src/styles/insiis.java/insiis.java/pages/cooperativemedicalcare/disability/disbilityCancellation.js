function setFlag(){
document.all.flag.value='0';
}
function selectOne(){
	var aae135=document.all.aae135.value;
	var ald001=document.all.ald001.value;
	check(aae135,ald001,checkSucc,sheckFail);
}
function checkSucc(response){
	if(response.data==null){
		if(document.all.aae135.value!=null){
		alert("不存在该人信息！！！");
		odin.reset();
		return;
		}
		if(document.all.ald001.value!=null){
		alert("该人未登记残疾信息或不存在该人信息");
		odin.reset();
		return;
		}
	}else{
	    document.all.aae135.value=response.data.aae135;
		document.all.ald001.value=response.data.ald001;
		document.all.aac003.value=response.data.aac003;
		document.all.aac001.value=response.data.aac001;
//		document.all.flag.value=response.data.flag;
		if(response.data.ald001==null||response.data.ald001==""){
			odin.alert("该人未登记残疾信息");
			}
		else if(response.data.flag=='0'||response.data.flag==''){
			odin.alert("该人残疾状态已取消");
			odin.setSelectValue("ald002",response.data.ald002);
			var ald003="";
			if(response.data.ald003!=null&&response.data.ald003!=""){
				var ald003=parseInt(response.data.ald003/10000);
				if(parseInt(response.data.ald003/100)%100<10)
					ald003=ald003+"-0"+parseInt(response.data.ald003/100)%100;
				else ald003=ald003+"-"+parseInt(response.data.ald003/100)%100;
				if(response.data.ald003%100<10)
					ald003=ald003+"-0"+response.data.ald003%100;
				else ald003=ald003+"-"+response.data.ald003%100;
				}
			document.all.ald003a.value=ald003;
			document.all.ald003.value=response.data.ald003;
			document.all.aae013.value=response.data.aae013;		
		}		
		if(response.data.flag!=null&&response.data.flag!=""){
			if(response.data.ald004!='1')
			odin.alert("该人未审核");
				document.all.flag.value=response.data.flag;
				document.all.ald004.value=response.data.ald004;		
			}
}
}
function setAld003(){
	var date=document.all.ald003a.value;
	date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
	document.all.ald003.value = parseInt(date);
}
function sheckFail(response){
	odin.alert("查询失败");
}
function save(){
	if(document.all.flag.value=='0'){
	odin.alert("不符合提交条件");
	return;
}
if(document.all.ald004.value!='1'){
	odin.alert("该人未审核");
	return;
}
odin.submit(DisbilityCancellationFrom,saveSucc,saveFail);
}
function saveSucc(){
alert("保存成功");
}
function saveFail(){
alert("保存失败");
}
function clear(){
odin.reset();
}
function query(){
}
function compute(){
}

