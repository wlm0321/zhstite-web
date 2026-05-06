/**
 * 类说明：供养待遇核定，将核定事件信息录入到ac80中并将补发数据保存到acd1,acd2中，再审核将审核信息保存到ac62,ac60,ac61中
 * @author 郭文峰
 */
 
 /*
 搜索供养人员信息,调用公共JSP搜索
 */
var aac001;
var aae135;
var aac003;
function openEmpInfoCommonQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openEmpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
	if(rs){
		document.all.eac001.value=rs.eac001;		
		odin.setSelectValue("aac004",rs.aac004); 
		odin.setSelectValue("aaa029",rs.aaa029); 
		document.all.aae135.value=rs.aae135;
		aae135=rs.aae135;
		document.all.aac003.value=rs.aac003;	
		aac003=rs.aac003;	
		document.all.aac006.value=rs.aac006;
		
		document.all.aaz253.value=rs.aac001;
		
		dependantMgmtCheckDeath();
	}
}
/*
根据人员编码检索出供养人员信息
*/
var eac001_find;
function eac001Change(record){
	eac001_find=record.eac001;
	document.all.aac004.value=record.aac004;//取性别	
	document.all.aac006_find.value=record.aac006;
	aac003=record.aac003;
	aae135=record.aae135;
	document.all.aac001.value=record.aac001;
	if(eac001_find==null || eac001_find==" ") {
		return;
	}
	var aac001 = record.aac001;
	var rs=window.showModalDialog(contextPath+"/pages/dependantmgmt/benefitconfirm/BenefitConfirmTreatment.jsp?aac001="+aac001,"help:no;status:no;location:no;dialogWidth:30;dialogHeight:10");
	if(rs){
    	refresh();
    }
	odin.setSelectValue('aae145','11');//
	aae145Change();
	
	checkStatus(eac001_find,checkStatusSucc,doFail);
}
/*
供养人员信息检索成功,并初始化界面信息
*/
function checkStatusSucc(response){
//	document.all.aac001.value=response.data.aac001;
//	document.all.aac003.value=response.data.aac003;
	var aac006=response.data.aac006;
	//document.all.aac006.value=new String(aac006).substr(0,4)+"-"+new String(aac006).substr(4,2)+"-"+new String(aac006).substr(6,2);
//	aae144Change();
	
	var date=SysParam.pyym; 
	var year=parseInt(new String(date).substr(0,4))-parseInt(new String(aac006).substr(0,4));
	
	var month=Number(new String(date).substr(4,2))-Number(new String(aac006).substr(4,2));
	var age=year*12+month;
	var change=18*12-age;
	if(change>=0){
		var year1,month1;
//		if(new String(aac006).substr(4,2)==1){
//			year1=new String(parseInt(new String(aac006).substr(0,4))+17);
//			month1=12;	
//		}else{
			year1=new String(Number(new String(aac006).substr(0,4))+18);
			month1=new String(Number(new String(aac006).substr(4,2)));//删除了减一
			if(month1<10){
				month1="0"+month1; 
			}
//		}
		/*if(month<0){
			year1=new String(parseInt(new String(date).substr(0,4))+parseInt(new String(year-1)));
			month1=12-month;
		}else{			
			if(month==1){
				year1=new String(parseInt(new String(date).substr(0,4))+parseInt(new String(year-1)));
				month1=12;
			}else{
				year1=new String(parseInt(new String(date).substr(0,4))+parseInt(new String(year)));
				month1=new String(parseInt(new String(aac006).substr(4,2))-1);
			}
		}*/
		document.all.eae008.value=year1+month1;
	}
	
	document.all.eae007.value=Date.addMonthYM(SysParam.pjym,1);


	var aac004 = document.all.aac004.value;
	var aac006_find = document.all.aac006_find.value;
	
//	
//	//判断年龄	
//		if(18*12<age){//大于18岁
//			if(aac004=='1'){//男
//				if(60*12>age){
//					alert("该男性年龄小与60周岁",refresh());
//				}	
//			}else if(aac004=='2'){//女
//				if(50*12>age){
//					alert("该女性年龄小与50周岁",refresh());
//				}		
//	    	}	
//		}
//		
	checkInsurance(eac001_find,checkInsuranceSucc,doFail);
}
//检索供养人是否参保
function checkInsuranceSucc(response){
	if(response.data){
		if(!confirm("该人员参保了，是否继续？")){
			odin.reset();
		}
	}
	 aac001 = document.all.aac001.value;
	findAddress(aac001,SucessAddress,doFail);
	
}

function SucessAddress(response){
	
	
		document.all.eje008.value=response.data.aae019s;
		document.all.aae005.value=response.data.aae005;
		document.all.aae006.value=response.data.aae006;
		document.all.aae007.value=response.data.aae007;
		document.all.eie001.value=0;
		odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009); 
		odin.setSelectValue("eab030",response.data.eab030); 
		basicVerify(aac001,basicVerifySucc,doFail);
		searchaae010(aac001,searchaae010Succ,null);	
}

function searchaae010Succ(response){
	//odin.setSelectValue("aae008","6000");
	
	//document.all.aae010.value = response.data;
}

	function basicVerifySucc(response){
		var aaa='';
			if(response.data.length>0){
				for(var i=0;i<response.data.length;i++){	//显示待遇
	  				if(!confirm("该人享受:"+response.data[i].eae003+"待遇,发放状态为:"+response.data[i].aae116+",待遇开始时间为:"+response.data[i].eae007+ "\n" +"继续操作点 “确定”")){
	      				odin.reset();
	      				return;
					 }
					 aaa=aaa+","+response.data[i].eae003;	
	  			}
			}		
			document.all.eje007.value=aaa;					 			
	}


/*
判断该人员是否死亡
*/
function dependantMgmtCheckDeath(){
		
	var aaz253=document.all.aaz253.value;	   //死亡人员ID
	//odin.formClear(document.BenefitConfirmForm);
	
	if(aaz253!=""){ 
		checkDeath(aaz253,checkDeathSucc,doFail);
	}
}


function aac001finds(){
		var eac001=document.all.eac001.value;
		aac001_find(eac001,eac001Succ,doFail);
		
			
}
 function eac001Succ(response){
 	document.all.aaz253.value=response.data.aac001;
 	
 	
 	document.all.aae135.value=response.data.aae135;
 	document.all.aac003.value=response.data.aac003;
  	var aac006=response.data.aac006;
 	document.all.aac006.value=new String(aac006).substr(0,4)+"-"+new String(aac006).substr(4,2)+"-"+new String(aac006).substr(6,2);
 	odin.setSelectValue("aac004",response.data.aac004); 
	odin.setSelectValue("aaa029",response.data.aaa029);
	
 	dependantMgmtCheckDeath();
 }



/*
如果返回标志为true则进入下一步校验,如果为false则提示是否继续
*/
function checkDeathSucc(response){
	if(!(response.data==null || response.data=="")){
		document.all.aaa036.value=response.data.aaa036;
		document.all.eae003.value=response.data.eae003;
		//document.all.alc040.value=response.data.alc040;
	}
	if(!response.data.flag){
		if(!confirm("该人员不是死亡人员,是否继续"))
			{
				odin.reset();
				return;
			}
	}
}

function doCount(){
	
	var aac006_find=document.all.aac006_find.value;
	if(aac006_find==null || aac006_find==""){
		odin.alert("请选择被救助的人员！");
		return;
	}
	
	var eac049=document.all.eac049.value;
	var aae144=document.all.aae144.value;
	var aic333=document.all.aic333.value;
	var aaz253=document.all.aaz253.value;
	var elc001=document.all.elc001.value;
	var alc040=document.all.alc040.value;
	var eae007=document.all.eae007.value;
	if(eac049==''){
		odin.alert("请先选择供养类型");
		return;
	}
	if(aae144==''){
		odin.alert("请选择供养关系");
		return;
	}
	if(aic333==''){
		odin.alert("请选择孤寡标志");
		return;
	}
	if(aaz253==''){
		odin.alert("请先填写死亡人员信息");
		return;
	}
	if(elc001==''){
		odin.alert("缴费基数不能为空");
		return;
	}
	if(alc040==''){
		odin.alert("死亡时间不能为空");
		return;
	}
	
	if(document.all.flag.checked){
		document.all.eie001.value="1";
	}else{
		document.all.eie001.value="0";
	}
	
	var eie001 = document.all.eie001.value;
	calculateInjuryBenefit(eac049,eae007,aae144,aic333,aaz253,eie001,aac006_find,elc001,alc040,searchSucc,doFail);	
}


function calculateInjuryBenefitSucc(response){
	document.all.eac050.value=response.data; 
}

function searchValue1(){
	if(document.all.flag.checked){
		document.all.eae008.value = document.all.eae007.value;
	}else{
		document.all.eae008.value = '';
	}
}


function searchValue(){
	
	var eac049=document.all.eac049.value;
	var eae007=document.all.eae007.value;
	if(eac049==''){
		odin.alert("请先选择供养类型");
		return;
	}	
	if(eac049=='17'){
		return;
	}
	if(eae007==''){
		odin.alert("请先输入待遇开始时间");
		return;
	}
	calculateBenefit(eac049,eae007,searchSucc,doFail);		
}

function searchSucc(response){
	//document.all.eac050.value=response.data; 
	var aa = 0.0;
	var benefitListStore=Ext.getCmp("list").store;
    var rs=new Array(response.data.length);
  	for(i=0;i<response.data.length;i++){
    	rs[i] = new Ext.data.Record(response.data[i]);  				
    	aa=aa+parseFloat(response.data[i].aae019); 			
    }  		
	benefitListStore.removeAll();
  	benefitListStore.add(rs);
  	document.all.eac050.value=parseFloat(aa); 
}
/*
校验失败
*/
function doFail(response)
{
	odin.showErrorMessage(response);
	odin.reset();
}
/*
如果支付方式选的是邮寄的话则收款人姓名、邮政编码、地址必须输入

保存

*/
function save(){
	if(document.all.aaz001.value==null || document.all.aaz001.value==""){
		document.all.aaz001.value=0;
	}
	if(document.all.aaz159.value==null || document.all.aaz159.value=="" ){
		document.all.aaz159.value=0;
	}
	if(document.all.aac001.value==null || document.all.aac001.value==""){
		odin.alert("请选择被救助的人员！");
		return;
	}
	if(document.all.eac050.value<0){
		odin.alert("供养费不能为负！");
		return;
	}
	
	
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
//		if(aae145 == "12"){
//			var eac014 = document.all.eac014.value;		
//			var eac015 = document.all.eac015.value;	
//			var eac016 = document.all.eac016.value;	
//			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
//				odin.alert("收款人姓名、地址、邮编不能为空！");
//    			return;
//			}
//		}
	

	odin.getGridJsonData("list"); 
 	odin.submit(document.BenefitConfirmForm,doSuccess,doFail);
}
/*
提交数据并保存,审批成功
将有变化的信息清空,其他信息保持不变
*/
function doSuccess()
{
	odin.alert("核定成功",doOther);
//	document.all.eac001.value="";
//	document.all.aac003.value="";
//	document.all.aae135.value="";
//	document.all.eae008.value="";
//	document.all.eac014.value="";
//	document.all.eac016.value="";
//	document.all.eac015.value="";
//	document.all.aae013.value="";
//	document.all.aae005.value="";
//	document.all.eac101.value="";
//	document.all.aac006.value="";
//	document.all.eab001.value="";
//	document.all.aae044.value="";
//	document.all.eac014.value="";
//	document.all.eac016.value="";
//	document.all.eac015.value="";
//	document.all.eaz049.value="";
//	document.all.aae009.value="";
//	document.all.aae010.value="";
//	odin.setSelectValue("aac004","");
//	odin.setSelectValue("aae144","");
//	odin.setSelectValue("aaa029","");
//	odin.setSelectValue("aae008","");
}
function doOther(){
	
	odin.reset();
} 

/*
刷新 
*/

function refresh()
{
	odin.reset();
}
function query(){}
function clear(){}
function compute(){}
	
  function aae145Change(){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
//		if(aae145 == "21"){	//社保直接发放
//			clearAll();
//			document.getElementById("aaa").style.display="";
//			document.getElementById("bbb").style.display="none"; 
//			document.getElementById("ccc").style.display="";
//			document.getElementById("ddd").style.display=""; 
//			odin.setSelectValue('eae021','01');//默认领取人为本人
//			eae021Change();
//		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
			aae136change();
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
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
  //////////////对时间格式的控制///////////////////
    function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

    }
	function eae021Change()
	{
		var eae021 = document.all.eae021.value;
		if(eae021 == "01"){
			document.all.aae133.value = aac003;
			document.all.aae136.value = aae135;
			aae136change();
		}else{
			document.all.aae133.value = "";
			document.all.aae136.value = "";
		}
	}
	/**
	 * 根据领取人证件号获取银行账号信息
	 */
	function aae136change()
	{
		var aae136;
		if(document.all.aae136.value!=''&&document.all.aae136.value!=null)
		{
			aae136=document.all.aae136.value;	
		}
		else
		{
			aae136=aae135;	
		}
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		//alert(response.data.aae008)
		odin.setSelectValue('aae008',response.data.aae008);
		
		document.all.aae010.value=response.data.aae010;
		///alert(response.data.aae010)
//		document.all.aae010_.value=document.all.aae010.value;
		document.all.aae009.value=response.data.aae009;
		document.all.aae005.value=response.data.aae005;
		document.all.eaz049_.value=response.data.eaz049;
		
	}
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}

