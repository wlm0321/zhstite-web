
function fingByAaz001(response){
	 var aaz001=response.data.aaz001;
	 	document.all.aaz001_1.value=aaz001;
	 	document.all.aab001_1.value=response.data.aab001;
	    document.all.aab004_1.value=response.data.aab004;
	if(aaz001!=null&&aaz001!=""){
		fingByAaz(aaz001,fingByAazSuccess,null);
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
	var aaz001=document.all.aaz001_1.value;
	if(aaz001==null||aaz001==""){
		document.all.aaz001_1.value=0;
	}


	
		odin.submit(document.BalanceAccountFormyl,saveSuccess,null);
		
	
}


function saveSuccess(response){
		alert('保存成功');
		odin.reset(); 
}




function query(){}
function compute(){}



function jiesuan(){
		var operate=document.all.operate.value;
	var aaz001=document.all.aaz001_1.value;
	var aae002=document.all.aae002.value;
	if(aaz001==null||aaz001==""){
		document.all.aaz001_1.value=0;
		aaz001=0;
	}
	balanSaveyl(aaz001,aae002,operate,balanSaveSuccess,null);
}

function balanSaveSuccess(response){
	alert('结算成功成功');
		odin.reset(); 
}



function checkSeng(){
		var aae002=document.all.aae002.value;
		checkSengPerson(aae002,checkSuccess,null);
}

function checkSuccess(response){
	alert("发送财务成功");
	odin.reset();
}


function jsjfhd(){
	jsjfhds(jsjfhdsSuccess,null);
}

function jsjfhdsSuccess(response){
	alert("结算缴费核定成功");
	odin.reset();
}

function scybtz(){
	scybtzs(scybtzsSuccess,null);
}


function scybtzsSuccess(response){
	alert("生成医保台账成功");
	odin.reset();
}


function sczb(){
	sczbs(sczbSuccess,null);
}

function sczbSuccess(response){
	alert("生成指标成功");
	odin.reset();
}


