
function fingByAaz001(response){
	document.all.aaz001_.value=response.data.aaz001;
	document.all.aab001_.value=response.data.aab001;
	document.all.aab003_.value=response.data.aab003;
	 var aaz001=response.data.aaz001;
	if(aaz001!=null&&aaz001!=""){
		ZhigFoundByAaz(aaz001,fingByAazSuccess,null);
	}
	
}

function clear(){
	odin.reset();	
}


function fingByAazSuccess(){
	alert("该单位允许做重新结算/回退");
}


function save(){
	var operate=document.all.operate.value;
	var aaz001=document.all.aaz001_.value;
	if(aaz001==null||aaz001==""){
		document.all.aaz001_.value=0;
	}
	if(operate==""){
		alert("请选择你的操作！");
	}else{
		odin.submit(document.zhigaccount_renhqForm,saveSuccess,failfun);
		
	}
}
function saveSuccess(response){
		alert('保存成功');
		odin.reset(); 
}


function failfun(response){
	odin.reset();
}

function jsjfhd(){
	jsjfhds(jsjfhdsSuccess,null);
}

function jsjfhdsSuccess(response){
	alert("结算缴费核定成功");
	odin.reset();
}

