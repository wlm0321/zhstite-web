
	var canSave = false;
	var flag1 = "1";
	
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//参加工作日期
		var aac007s = record.aac007;
		document.all.aac007.value = Math.round(aac007s/100);
		
		var aac007 = document.all.aac007.value;
		checkJoinInsurance(aac001,aac007,checkJoinInsuranceSucc,checkJoinInsuranceFail);
				
	}
	
	function checkJoinInsuranceSucc(response){
	
		document.all.aaz001.value = response.data.aaz001;
		document.all.aae140.value = response.data.aae140;
		document.all.aaz159.value = response.data.aaz159;
		document.all.aac008.value = response.data.aac008;
		document.all.eac070.value = response.data.eac070;
		document.all.aae200.value = response.data.aae200;//视同缴费月数
		document.all.aic161.value = response.data.aic161;
		
		var eac070 = document.all.eac070.value; 
	   	var filter = "";
		if(eac070 == "0"){
			if(document.all.aae140.value == "11"){
				filter="aaa105='0' and aaa102='01'";
			}else{
				filter="aaa105='0'";
			}	
		}
		if(eac070 == "2"){
			var aic161=document.all.aic161.value;
			if(aic161=="51" || aic161=="52" || aic161=="53" || aic161=="54" || aic161=="55" ||aic161=="57" ){
				filter="aaa105='2'";
			}else{
				filter="aaa105='1'";
			}
		}
		odin.loadDataForSelectStore('eac044','EAC044',null,filter);
		
		var aac001 = document.all.aac001.value;
		var aaz159 = document.all.aaz159.value;
		checkAlreadyConfirm(aac001,aaz159,checkAlreadyConfirmSucc,checkAlreadyConfirmFail);
		
	}
	
	function checkJoinInsuranceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function checkAlreadyConfirmSucc(response){
		var aae200 = document.all.aae200.value;
		document.all.aae200y.value = parseInt(parseInt(aae200)/12);
		document.all.aae200m.value = parseInt(aae200)%12;
		
		document.all.aae201.value = 0;//实际缴费月数
		document.all.aae201y.value = 0;
		document.all.aae201m.value = 0;
		document.all.eic014.value = 0;//指数化月平均缴费工资
		document.all.eic005.value = 0;//个人帐户累计储存额
		document.all.eic006.value = 0;//个人帐户个人缴费本息
		document.all.eic007.value = 0;//个人帐户应支付金额
		document.all.eic008.value = 0;//折算支付金额
		document.all.aic249.value = 0;//丧葬费
		document.all.aic250.value = 0;//抚恤金
		document.all.eic015.value = 0;//扣发养老金
		document.all.eac046.value = 0;//支付总额
	}
	
	function checkAlreadyConfirmFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function eac044Change(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		odin.setSelectValue("eac044","");
    		canSave = false;
    		return;
    	}	
    	canSave = false;
    	flag1 = "1";
	}
	
	function aae200Change(){
		canSave = false;
		flag1 = "1";
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aae145 = document.all.aae145.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		if(aae145 == "2"){
			var aae008 = document.all.aae008.value;		
			if(aae008 == null || aae008 == ""){
    			alert("银行行号不能为空！");
    			return;
    		}	
		}
		if(aae145 == "3"){
			var eac014 = document.all.eac014.value;		
			var eac015 = document.all.eac015.value;	
			var eac016 = document.all.eac016.value;	
			if(eac014 == null || eac014 == "" || eac015 == null || eac015 == "" || eac016 == null || eac016 == ""){
				alert("收款人姓名、地址、邮编不能为空！");
    			return;
			}
		}
		
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		document.all.ead184.value = "";
			odin.submit(benefitOncePayForm,doSuccess,doFail); 
    	}else{
    		var aac001 = document.all.aac001.value;
    		getEad184(aac001,getEad184SaveSucc,getEad184SaveFail);
    	}
	}	
	
	function getEad184SaveSucc(response){
		document.all.ead184.value = response.data;
		odin.submit(benefitOncePayForm,doSuccess,doFail); 
	} 

	function getEad184SaveFail(){
		odin.showErrorMessage(response);
	} 
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		alert("保存成功！");
  		odin.reset(); 		
  		var aaz002 = response.data;
		var aae145 = document.all.aae145.value;
		var aae010 = document.all.aae010.value;
		var aae009 = document.all.aae009.value;
		var eaz049 = document.all.eaz049.value;
		if(aae145 == "0"){	//社保直接发放
  			if(confirm("是否打印养老终止一次性支付单？")){
  				odin.billPrint("YW02010009","","YWRZID "+aaz002,true);
  			}	
		}
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
    
    function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="";
			document.getElementById("ddd").style.display="";
			odin.setSelectValue("eae055","33");
			eae055Change();
			odin.setSelectValue("eae056","330700");
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,getInfoFail); 
		}
		if(aae145 == "2"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
			odin.setSelectValue("eae055","33");
			eae055Change();
			odin.setSelectValue("eae056","330700");
		}
	}
	
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	
	function getInfoFail(response){
		var aaz001 = document.all.aaz001.value;
		getBankAccountInfo1(aaz001,getInfoSucc1,getInfoFail1);
	}
	
	function getInfoSucc1(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
	}
	
	function getInfoFail1(response){
		odin.showErrorMessage(response);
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
	
	function aae042Change(){
		var aae042 = document.all.aae042.value;//终止年月
    	if(aae042.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.aae042.value = "";
    		canSave = false;
    		return;
    	}
    	canSave = false;
    	flag1 = "1";
	}
	
	function doCount(){
	
		var aae042 = document.all.aae042.value;//终止年月
		var eac044 = document.all.eac044.value;
		var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ""){
    		alert("请先选择人员！");
    		return;
    	}	
		if(eac044 == null || eac044 == ""){
			alert("请先选择终止类型！");
    		return;
    	}	
    	if(aae042 == null || aae042 == ""){
    		alert("终止年月不能为空！");
    		return;
    	}
		
		var aae200y = document.all.aae200y.value;
		var aae200m = document.all.aae200m.value;
		if(aae200y != null && aae200y != "" && aae200m != null && aae200m != ""){
    		var aae200 = parseInt(aae200y)*12 + parseInt(aae200m);
    		document.all.aae200.value = aae200;
    	}
    	if((aae200y == null || aae200y == "") && aae200m != null && aae200m != ""){
    		var aae200 = parseInt(aae200m);
    		document.all.aae200.value = aae200;
    	}
    	
		var dto={};
		dto.aac001 = document.all.aac001.value;
		dto.aae140 = document.all.aae140.value;
		dto.eac070 = document.all.eac070.value;
		dto.eac044 = document.all.eac044.value;
		dto.aae042 = document.all.aae042.value;
		dto.aac007 = document.all.aac007.value;
		dto.aaz159 = document.all.aaz159.value;
		dto.aae200 = document.all.aae200.value;
		dto.flag1 = flag1;
		
		if(flag1 == "0"){
			dto.aic249 = document.all.aic249.value;//丧葬费
			dto.aic250 = document.all.aic250.value;//抚恤金
			
		}
	
    	calculateBenefit(dto,calculateSucc,calculateFail);
	
	}  
	  
	function calculateSucc(response){
		var eac044 = document.all.eac044.value;
		if(eac044 == "01"){
			var flag = response.data.flag;///丧葬费发放标志
			if(flag == "1"){
				alert("丧葬费,抚恤金已发放！");
			}
		}
		
		document.all.eac045.value = response.data.eac045;//死亡类型
		document.all.aae200.value = response.data.aae200;//视同缴费月数
		document.all.aae201.value = response.data.aae201;//实际缴费月数
		document.all.eic014.value = response.data.eic014;//指数化月平均缴费工资
		document.all.eic005.value = response.data.eic005;//个人帐户累计储存额
		document.all.eic006.value = response.data.eic006;//个人帐户个人缴费本息
		document.all.eic007.value = response.data.eic007;//个人帐户应支付金额
		document.all.eic008.value = response.data.eic008;//折算支付金额
		document.all.aic249.value = response.data.aic249;//丧葬费
		document.all.aic250.value = response.data.aic250;//抚恤金
		document.all.eic015.value = response.data.eic015;//扣发养老金
		document.all.eac046.value = response.data.eac046;//支付总额
		
		var aae200 = document.all.aae200.value;
		var aae201 = document.all.aae201.value;
		
		document.all.aae200y.value = parseInt(parseInt(aae200)/12);
		document.all.aae200m.value = parseInt(aae200)%12;
		
		document.all.aae201y.value = parseInt(parseInt(aae201)/12);
		document.all.aae201m.value = parseInt(aae201)%12;
		
		//alert(aae200+" : "+aae201);
		
		canSave = true;
	}
	
	function calculateFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	  
	function aic249Change(){
		canSave = false;
		flag1 = "0";
	}
	
	function eae055Change(){
		
		var eae055 = document.all.eae055.value;
		filter="aaa105='"+eae055+"'";
		odin.loadDataForSelectStore('eae056','EAE056',null,filter);
		odin.setSelectValue("eae056","");
	}
	
	function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		document.all.ead184.value = "";
    		return;
    	}else{
    		var aac001 = document.all.aac001.value;
			getEad184(aac001,getEad184Succ,getEad184Fail);		
    	}
	}

	function getEad184Succ(response){
		document.all.ead184.value = response.data;
	}

	function getEad184Fail(){
		odin.showErrorMessage(response);
	}
	
	  

