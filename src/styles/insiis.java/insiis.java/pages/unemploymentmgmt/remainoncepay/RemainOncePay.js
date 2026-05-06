function retrivePayInfo(response){
	var aac001=response.aac001;
	document.all.aac001.value=aac001;
	retriveInfo(aac001,retriveInfoSucc,doFail);
}
function retriveInfoSucc(response){
	document.all.aaz001.value=response.data.aaz001;
	document.all.ejc001.value=response.data.ejc001;
	document.all.ajc151.value=response.data.ajc151;
	document.all.ajc076.value=response.data.ajc076;
	document.all.ejc011.value=response.data.ejc011;
	document.all.eac046.value=response.data.eac046;
	document.all.eae007.value=response.data.eae007;
	document.all.eae008.value=response.data.eae008;
	divChange();
}
//校验失败
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
//保存
function save()
{
 	odin.submit(document.RemainOncePayForm,doSuccess,null);
}
//提交数据并保存,审批成功
function doSuccess()
{
	alert("支付成功");
	odin.reset();
}

function divChange(){
	if(document.all.aae145.value==3){
		document.getElementById("div_table1").style.display="block";
		document.getElementById("div_table").style.display="none";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("div_table3").style.display="none";
	}
	if(document.all.aae145.value==2){
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="none";
		document.getElementById("div_table3").style.display="none";
	}
	if(document.all.aae145.value==4){
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="block";
		document.getElementById("div_table3").style.display="none";
	}
	if(document.all.aae145.value==0){
		document.getElementById("div_table1").style.display="none";
		document.getElementById("div_table").style.display="block";
		document.getElementById("div_table2").style.display="block";
		document.getElementById("div_table3").style.display="block";
	}
}

function query(){}
function clear(){}
function compute(){}



