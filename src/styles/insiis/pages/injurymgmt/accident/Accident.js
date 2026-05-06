function doSelect(record,regdata){
	//人员ID
	document.all.aac001.value = record.aac001;
	//工伤认定ID
	document.all.aaz127.value = regdata.aaz127;
	//姓名
	document.all.aac003.value = record.aac003;
	//身份证号码
	document.all.aae135.value = record.aae135;
	var aac001=document.all.aac001.value;
	var aaz127=document.all.aaz127.value;
	select(aac001,aaz127,selectSucc,selectFail);
}
function selectFail(response){
	odin.showErrorMessage(response);
	odin.reset();
	
}
function selectSucc(response){
	var elc055=response.data.elc055;//医疗补助费用
	var elc055s=response.data.elc055s;//
	var elc055d=response.data.elc055d;//
	var elc055f=response.data.elc055f;//
	var elc055e=response.data.elc055e;//
	var elc055g=response.data.elc055g;//
	var alc178=response.data.alc178;//
	var alc178s=response.data.alc178s;//
	var elc075=elc055e+elc055g
	var elc055t=elc055+elc055s+elc055d+elc055f;//
	document.all.elc055.value= odin.round(elc055t,2);//医疗补助费用
	document.all.elc075.value=odin.round(elc075,2);//鉴定费
	var alc178t=alc178+alc178s;//
	document.all.alc178.value=odin.round(alc178t,2);//器具补助费用
	document.all.elc056.value=odin.round(response.data.elc056,2);//伤残补助费用
	
	document.all.elc063.value=odin.round(response.data.elc063,2);//供养费
	document.all.elc064.value=odin.round(response.data.elc064,2);//丧葬补助金
	document.all.elc065.value=odin.round(response.data.elc065,2);//工亡补助金
	
	document.all.elc090.value=odin.round(response.data.elc090,2);//住院伙食补助费
	document.all.elc093.value=odin.round(response.data.elc093,2);//转外就医途中费用补助
	document.all.elc096.value=odin.round(response.data.elc096,2);//先行支付项
	
	document.all.aaz159.value=response.data.aaz159;//人员参保关系ID
	document.all.aaz001.value=response.data.aaz001;//
	document.all.aae002.value=response.data.aae002;//
	odin.setSelectValue("aae145","21"); //将支付方式默认设为"社保直接发放"
	aae145Change();
	odin.setSelectValue("eae021","01");
	eae021Change();
}

//计算补差
function doCount(){
	var elc055 = document.all.elc055.value;
	var alc178 = document.all.alc178.value;
	var elc056 = document.all.elc056.value;
	
	var elc057 = document.all.elc057.value;
	var elc058 = document.all.elc058.value;
	var elc059 = document.all.elc059.value;
	
	var aaz127 = document.all.aaz127.value;
	var elc063 = document.all.elc063.value;
	var elc064 = document.all.elc064.value;
	var elc065 = document.all.elc065.value;
	
	var elc066 = document.all.elc066.value;
	var elc067 = document.all.elc067.value;
	var elc068 = document.all.elc068.value;
	
	var elc090 = document.all.elc090.value;
	var elc091 = document.all.elc091.value;
	var elc093 = document.all.elc093.value;
	var elc094 = document.all.elc094.value;
	var elc096 = document.all.elc096.value;
	var elc097 = document.all.elc097.value;
	
	if(elc057=='' || elc057==null){
		elc057='0';
		document.all.elc057.value=elc057;
	}
	if(elc058=='' || elc058==null){
		elc058='0';
		document.all.elc058.value=elc058;
	}
	if(elc059=='' || elc059==null){
		elc059='0';
		document.all.elc059.value=elc059;
	}
	if(elc066=='' || elc066==null){
		elc066='0';
		document.all.elc066.value=elc066;
	}
	if(elc067=='' || elc067==null){
		elc067='0';
		document.all.elc067.value=elc067;
	}
	if(elc068=='' || elc068==null){
		elc068='0';
		document.all.elc068.value=elc068;
	}
	if(elc090=='' || elc090==null){
		elc090='0';
		document.all.elc090.value=elc090;
	}
	if(elc091=='' || elc091==null){
		elc091='0';
		document.all.elc091.value=elc091
	}
	if(elc093=='' || elc093==null){
		elc093='0';
		document.all.elc093.value=elc093;
	}
	if(elc094=='' || elc094==null){
		elc094='0';
		document.all.elc094.value=elc094;
	}
	if(elc096=='' || elc096==null){
		elc096='0';
		document.all.elc096.value=elc096;
	}
	if(elc097=='' || elc097==null){
		elc097='0';
		document.all.elc097.value=elc097;
	}
		
	var elc075 = document.all.elc075.value;
	count(elc055,alc178,elc056,elc057,elc058,elc059,aaz127,elc063,elc064,elc065,elc066,
	elc067,elc068,elc075,elc090,elc091,elc093,elc094,elc096,elc097,countSucc,null);
}

function countSucc(response){
	document.all.alc020s.value=response.data.alc020;
	document.all.elc060.value=odin.round(response.data.elc060,2);
	document.all.elc061.value=odin.round(response.data.elc061,2);
	document.all.elc062.value=odin.round(response.data.elc062,2);
	document.all.elc069.value=odin.round(response.data.elc069,2);
	document.all.elc070.value=odin.round(response.data.elc070,2);
	document.all.elc071.value=odin.round(response.data.elc071,2);
	document.all.elc072.value=odin.round(response.data.elc072,2);
	if(response.data.eac046>=0){
		document.all.eac046.value=odin.round(response.data.eac046,2);
	}else{
		document.all.eac046.value="0";
	}
	
	document.all.elc092.value=odin.round(response.data.elc092,2);
	document.all.elc095.value=odin.round(response.data.elc095,2);
	document.all.elc098.value=odin.round(response.data.elc098,2);
}//
function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
	}
	
	function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";
		document.all.aae133.value = "";
		document.all.aae136.value = "";
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
		odin.setSelectValue("eae021",""); 
	}
 
	 function eae021Change(){
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = document.all.aac003.value;
			document.all.aae136.value = document.all.aae135.value;
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
//保存
function save(){
	odin.submit(AccidentForm,doSuccess,null);
}
function doSuccess(){
	alert("保存成功");
	odin.reset();
}
function getInfoSucc(response){
document.all.aae010.value = response.data.aae010;
document.all.aae009.value = response.data.aae009;
document.all.eaz049.value = response.data.eaz049;
aae010Change();
}
function aae010Change(){
var aae010 = document.all.aae010.value;
var eaz049 = document.all.eaz049.value;
var aae009 = document.all.aae009.value;
if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
     return;
     }
}
/*
 * 得到绑定银行账号
 */
function getBankAccount()
{
	odin.confirm("确定将报销费用发给个人账号？",doOther,"提示");	
	
}
function doOther()
{
	var aae136=document.all.aae136.value;
	if(aae136==''||aae136==null)
	{
		alert("请先确定领取人身份证！");
		return;
	}
	else
	{
		//获取绑定银行账号
		getBankAcc(aae136,getBankAccSucc,null);
	}

}
function getBankAccSucc(response)
{
	if(response.data.aae008==''||response.data.aae010==null)
	{
		alert("无绑定账号!");
	}
	else
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
	}
}

