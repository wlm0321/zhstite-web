	  
	var canSave = false; 
	var canCount = true; 
	var death;
	  
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record,regdata){
		//人员ID
		document.all.aac001.value = record.aac001;
		//工伤程度
		document.all.alc021.value = regdata.alc021;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//出生日期
		var aac006s = record.aac006;
		document.all.aac006.value = Math.round(aac006s/100);
		//性别
		document.all.aac004.value = record.aac004;
		//工伤时所在单位
		document.all.aaz001.value = regdata.aaz001;
		//工伤认定ID
		document.all.aaz127.value = regdata.aaz127;
		//工伤死亡时间
		death = regdata.alc040;
		//伤残等级
		document.all.ala040.value = regdata.ala040;
		
		//护理依赖等级
		document.all.alc060.value = regdata.alc060;
		//工伤发生时间
		document.all.alc020.value = odin.Ajax.formatDate(regdata.alc020);
		//是否交通事故
		document.all.elc054.value = regdata.elc054;
		//伤残等级鉴定日期
		document.all.alc034.value = odin.Ajax.formatDate(regdata.alc034);
		document.all.alc031.value = odin.Ajax.formatDate(regdata.alc031);
		var aac001 = document.all.aac001.value;
		var alc020 = document.all.alc020.value;
		document.all.elc204.value = regdata.elc204;
		//检验某人是不是有参加指定的险种
		checkJoinInsurance(aac001,checkJoinInsuranceSucc,checkJoinInsuranceFail);	
	}
	
	/**
	 * 检验是否有参加指定险种失败时调用的方法。
	 */
	function checkJoinInsuranceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	/**
	 * 检验是否有参加指定险种成功时调用的方法。
	 */
	function checkJoinInsuranceSucc(response){
		//工伤认定ID
		var aaz127 = document.all.aaz127.value; 
		//检验是否已经办理过工伤待遇核定
		checkAlreadyConfirm(aaz127,checkAlreadyConfirmSucc,checkAlreadyConfirmFail);
	}
	
	
	/**
	 * 检验是否有已经办理过工伤待遇核定失败时调用的方法。
	 */
	function checkAlreadyConfirmFail(response){
		
		if(!confirm("该人员已经办理过工伤待遇核定!"+"\n"+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	    }	
	    var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value; 
		checkArrearage(aac001,aaz001,checkArrearageSucc,null);	//检验某人在某单位的某险种是否有欠费信息	
	}
	
	/**
	 * 检验是否有已经办理过工伤待遇核定成功时调用的方法。
	 */
	function checkAlreadyConfirmSucc(response){
		var aac001 = document.all.aac001.value;
		var aaz001 = document.all.aaz001.value; 
		//检验某人在某单位的某险种是否有欠费信息
		checkArrearage(aac001,aaz001,checkArrearageSucc,null);
	}
	
	/**
	 * 检验是否欠费成功时调用的方法。
	 */
	function checkArrearageSucc(response){
		if(response.data.length>0){
			var rs=window.showModalDialog(contextPath+"/pages/common/OweConfirm.jsp",response.data,"help:no;status:no;dialogWidth:35;dialogHeight:25");
			if(!rs){
				odin.reset();
				return;
			}
		}
		var aac001 = document.all.aac001.value;
		var alc020 = document.all.alc020.value;
		var aaz001 = document.all.aaz001.value; 
		
		//检查之前12个月是否连续缴费
		checkCollectIsSequential(aac001,aaz001,alc020,checkCollectIsSequentialSucc,null);
	}	
	
	/**
	 * 检查之前12个月是否连续缴费成功时调用的方法。
	 */
	function checkCollectIsSequentialSucc(response){
	
		if(!response.data){
			if(!confirm("该人员之前12月没有连续缴费！"+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
	    	}		
		}
		var aac001 = document.all.aac001.value;
		var alc020 = document.all.alc020.value;
		var aaz001 = document.all.aaz001.value; 
		var aaz127 = document.all.aaz127.value;
		//计算前12个月的平均工资
		calculateAverageSalary(aac001,aaz001,alc020,aaz127,calculateAverageSalarysucc,null);
	}
	
	/**
	 * 计算前12个月的平均工资成功时调用的方法
	 */		
	function calculateAverageSalarysucc(response){
		document.all.elc001.value = Math.round(parseFloat(response.data.salary)*100)/100;
		
		var ala040 = document.all.ala040.value;//伤残等级
		if(ala040=="01" || ala040=="02" || ala040=="03" || ala040=="04" ){
			document.all.eae007.value=response.data.alc034;
		}else{
			document.all.eae007.value = response.data.eae007int;
		}
		document.all.eae007_hlf.value = response.data.eae007_hlf;
		document.all.elc013.value = response.data.elc013;
		var ala040 = document.all.ala040.value;
		if(ala040 == "00"){
			odin.setSelectValue("ala041","01");
		}else{
			if(ala040 == "01" || ala040 == "02" || ala040 == "03" || ala040 == "04"){
				odin.setSelectValue("ala041","02");
			}else{
				odin.setSelectValue("ala041","03");
			}
		}	
		ala041Change();
		var aaz001 = document.all.aaz001.value;
		//根据组织ID检索到单位编码
  		loadCompanyInfo(aaz001,loadCompanyInfoSuccfun,loadCompanyInfoFail);
		//getCounteractFee(getCounteractFeeSucc,null);
	}
	
//	function getCounteractFeeSucc(response){
//		//var benefitListStore=Ext.getCmp("list1").store;
////    	var rs=new Array(response.data.length);
////  		for(i=0;i<response.data.length;i++){
////    		rs[i] = new Ext.data.Record(response.data[i]);
////    	}
////		benefitListStore.removeAll();
////  		benefitListStore.add(rs);	
//  		
//  		var aaz001 = document.all.aaz001.value;
//  		loadCompanyInfo(aaz001,loadCompanyInfoSuccfun,loadCompanyInfoFail);
//	} 
//	
	function loadCompanyInfoSuccfun(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		var ala040 = document.all.ala040.value;//伤残等级
		var alc020 = document.all.alc020.value;//工伤发生时间
		var ala041 = document.all.ala041.value;//工伤待遇类别
		
			if(ala040 == "00"){
			
			var alc040 = odin.Ajax.formatDate(death);//工伤死亡时间
			var alc034 = alc040;//工伤鉴定时间
			if(ala041 != "01"){
				odin.alert("您选择的人员已死亡!"+"\n"+"请选择--"+"'工伤待遇类别'--下拉框-‘工伤死亡’-选项!");
				return;
			}	
		}else{
			var alc040 = document.all.alc020.value;	//将工伤发生时间赋值给死亡时间
			var alc034 = document.all.alc034.value;//工伤鉴定时间
			if(ala041 == "01"){
				odin.alert("您选择的人员还未死亡!"+"\n"+"请更改--"+"'工伤待遇类别'--下拉框的选项!");
				return;
			}
		}
		selectLocalavg(ala040,alc040,alc020,ala041,alc034,selectLocalavgSucc,selectLocalavgFail);//获取市平工资
//		alert(document.all.elc204.value+"---"+ala040);
		if(ala040!=null && ala040 !='11' && ala040 !='00' && document.all.elc204.value=='1' ){		
			allPrAr(alc020,allprarSucc,null);//获取省上年度平均工资
		}
	}
	function allprarSucc(response){
	document.all.elc001.value=(response.data/12).toFixed(2);
	}
	function selectLocalavgSucc(response){
		document.all.elc001s.value=response.data.eac001s;
		document.all.elc001a.value=response.data.eac001a;
		var ala040 = document.all.ala040.value;
		if(ala040=='01' || ala040=='02' || ala040=='03' || ala040=='04' ){
			alert("请确认待遇享受开始年月");
		}
	}
	function selectLocalavgFail(response){
		odin.showErrorMessage(response);
	}
	function loadCompanyInfoFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	
	/**
	 * 点击"计算"按钮的时候触发
	 */

	function doCount(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}
    	if(!canCount){
			odin.alert("请先修改待遇享受开始时间！");
			return;
		}
		
		var ala041 = document.all.ala041.value;//工伤待遇类别
		var aac001 = document.all.aac001.value;//人员ID
		var elc001 = document.all.elc001.value;//平均缴费基数
		var ala040 = document.all.ala040.value;//伤残等级
		var alc060 = document.all.alc060.value;//护理依赖等级
		var alc020 = document.all.alc020.value;//工伤发生时间
		var eae007 = document.all.eae007.value;//待遇享受时间
		var alc031 = document.all.alc031.value;//工伤认定时间
		var eae007_hlf = document.all.eae007_hlf.value;//待遇享受时间
	
		if(ala041 == null || ala041 == ""){
			odin.alert("'工伤待遇类别'不能为空！");
			return;
		}
		
		if(elc001 == null || elc001 == ""){
			odin.alert("'平均缴费基数'不能为空！");
			return;
		}
		
		if(ala040 == "00"){
			var alc040 = odin.Ajax.formatDate(death);//工伤死亡时间
				var alc034 = alc040;//工伤鉴定时间
			if(ala041 != "01"){
				odin.alert("您选择的人员已死亡!"+"\n"+"请选择--"+"'工伤待遇类别'--下拉框-‘工伤死亡’-选项!");
				return;
			}	
		}else{
			var alc040 = document.all.alc020.value;	//将工伤发生时间赋值给死亡时间
				var alc034 = document.all.alc034.value;//工伤鉴定时间
			if(ala041 == "01"){
				odin.alert("您选择的人员还未死亡!"+"\n"+"请更改--"+"'工伤待遇类别'--下拉框的选项!");
				return;
			}
		}		
		
		var aae019 = 0 ;
		if(ala041 == "01"){
			var benefitListStore=Ext.getCmp("list").store;
			if(benefitListStore.data.length > 0){
				aae019 = benefitListStore.data.itemAt(2).get('aae019');
			} 	
		}
		//计算支付总额,各项待遇金额,补发月数,补发金额
		calculateBenefit(aac001,eae007,elc001,ala041,ala040,alc060,alc040,alc020,aae019,alc034,alc031,eae007_hlf,calculateBenefitSucc,calculateBenefitFail);						
	}
	
	/**
	 * 计算失败时调用的方法
	 */	
	 
	function calculateBenefitFail(response){
		odin.showErrorMessage(response);
	}
	
	/**
	 * 计算成功时调用的方法
	 */
	 	
	function calculateBenefitSucc(response){
		
		var eac046 = response.data.eac046;
		//var benefitListStore1 = Ext.getCmp("list1").store;
//		for(i=0;i<benefitListStore1.data.length;i++){  
//			var aae019 = benefitListStore1.data.itemAt(i).get('aae019');
//			if(aae019 != null && aae019 != "" && aae019 != 0){
//				eac046 = eac046 - aae019;
//			}	
//		}
		
		document.all.eac046.value=odin.round(Math.round(parseFloat(eac046)*100)/100,2);
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    		if(response.data.list[i].aaa036 == "300003"){
    			rs[i].data.eac062 = 0;
    		}
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		canSave= true;
	} 

	/**
	 * 当开始享受年月，平均缴费基数发生改变时调用
	 */	
	function eae007Change(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		document.all.eae007.value = "";
    		odin.alert("必须先选定人员！");
    		return;
    	}
    	
    	var eae007 = document.all.eae007.value;//待遇享受开始年月
    	if(eae007.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.eae007.value = "";
    		return;
    	}
    	
		var alc020 = document.all.alc020.value;
		var alc020s = alc020.replace("-","");
		var alc020ss = alc020s.substring(0,6);
    	if(eae007 < alc020ss){
    		odin.alert("待遇享受开始年月不能早于"+alc020ss);
    		canCount = false;
    	}else{
    		canCount = true;
    	}
		canSave= false;
	}
	
	function elc001Change(){
		canSave= false;
	}


	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		var elc054 = document.all.elc054.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;		
			if(aae008 == null || aae008 == ""){
    			odin.alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "12"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				odin.alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
//		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
//    		//document.all.ead184.value = "";
//    		odin.getGridJsonData("list");
//			//odin.getGridJsonData("list1");
//			odin.submit(benefitConfirmForm,doSuccess,null);
//    	}else{
    		var aac001 = document.all.aac001.value;
    		odin.getGridJsonData("list");
    		odin.submit(benefitConfirmForm,doSuccess,null);
//		}
	}		
	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		odin.alert("保存成功",other);
  		//odin.reset(); 		
//  		var aaz002 = response.data;
//		var aae145 = document.all.aae145.value;
//		var aae010 = document.all.aae010.value;
//		var aae009 = document.all.aae009.value;
//		var eaz049 = document.all.eaz049.value;
//		if(aae145 == "21"){	//社保直接发放
//  			if(confirm("是否打印工伤一次性支付单？")){
//  				odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
//  			}
//		}
  	}
    function other(){
    	odin.reset();
    }
    function doReset(){
    	odin.reset();
    }

    
    /**
	 * 当工伤待遇类别发生改变时调用
	 */	
	function ala041Change(response){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		odin.setSelectValue("ala041","");
    		return;
    	}
		var ala041 = document.all.ala041.value;
		if(ala041 == "02"){
			//计算出待遇享受终止时间
			var aac006 = document.all.aac006.value;
			var aac004 = document.all.aac004.value;
			if(aac004 == "1"){
				document.all.eae008.value = Date.addMonthYM(aac006,60*12);
			}
			if(aac004 == "2"){
				document.all.eae008.value = Date.addMonthYM(aac006,50*12);
			}
			odin.setSelectValue("aae145","11"); //将支付方式默认设为"银行委托发放"
			aae145Change();
			elc001Change();
		}else{
			document.all.eae008.value = "";
			odin.setSelectValue("aae145","21"); //将支付方式默认设为"社保直接发放"
			aae145Change();
			elc001Change();
		}
	}
	
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none";
			document.getElementById("eee").style.display="none"; 
		}
		if(aae145 == "21"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			document.getElementById("eee").style.display="none"; 
			//odin.setSelectValue("eae055","33");
			//eae055Change();
			//odin.setSelectValue("eae056","330400");
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
    		odin.setSelectValue("eae021","01");
    		eae021Change();
			getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
			document.getElementById("eee").style.display="none"; 
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
			document.getElementById("eee").style.display="none";
		}
		if(document.all.ala041.value == "02"){
			document.getElementById("eee").style.display=""; 
		}
	}
	
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		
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
	
	function eae008Change(){
		var eae008 = document.all.eae008.value;//待遇享受终止年月
    	if(eae008.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200911");
    		document.all.eae008.value = "";
    		return;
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
	/*
 * 得到绑定银行账号
 */
function getBankAccount()
{
	odin.confirm("确定将报销费用发给个人账号？",doOther,"提示");	
	
}
function doOther()
{
	document.all.aae136.value=document.all.aae135.value;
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



	

