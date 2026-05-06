
function retrivePersonInfo(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001; 
	document.all.aab001.value=20060000;
   	aab001Change();
}


function ejc002Change(){
	var ejc002 = document.all.ejc002.value;
	if(ejc002!=null && ejc002!=""){
		if(ejc002<2){
			alert("转入月数不能小于两个月！");
			return;
		}else{
			var month = (parseInt(ejc002)-2)*8+12;
			var aae041 = Date.addMonthYM(SysParam.sysdate.format('Ym'),-month);
			var aae042 = Date.addMonthYM(SysParam.sysdate.format('Ym'),-1);
			
			document.all.aae041.value=new String(parseInt(new String(aae041).substr(0,4)))+"-"+(new String(aae041)).substr(4,2);		
			document.all.aae042.value=new String(parseInt(new String(aae042).substr(0,4)))+"-"+(new String(aae042)).substr(4,2);
		}
	}else{
		document.all.aae041.value = "";
		document.all.aae042.value = "";
	}
}

function doChangeDate(obj){
	var date=obj.value;
	if(date!=null && date!=""){
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2);
	}
}

//保存
function save(){
	odin.submit(document.BenefitTransInForm,doSuccess,null);
}

//提交数据并保存
function doSuccess(response){
	alert("失业待遇转入成功");
	odin.reset();
}

//校验失败
function doFail(response){
	odin.showErrorMessage(response);
}
	
function query(){}
function clear(){}
function compute(){}

