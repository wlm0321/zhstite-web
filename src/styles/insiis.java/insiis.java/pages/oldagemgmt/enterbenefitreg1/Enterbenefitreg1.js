	var canSave = false; 
	var call= false;

	function doFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}

	function fail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
    
	function refresh(){ 
		odin.reset();
	}

	function calFail(response){
		odin.showErrorMessage(response);
	}


	function compute(){
		cal();
	}
	
	function query(){
		
	}
	
	function clear(){
		odin.reset();
	}

	
	function eic009change(){
		var call= false;
	}
	 
	function eae007Change(){
		canSave=false;
	}
	
	function aic162Change(obj){	
	var aic162t=document.all.aic162t.value;
		if(aic162t.length != 6){
    		odin.alert("请输入正确格式的时间！例如：201001");
    		var aic162=document.all.aic162.value;
    		var temp = aic162.replace("-","");
    		document.all.aic162t.value = temp.substr(0,6);
    		return;
    	}  
  		document.all.aic162.value = new String(aic162t).substr(0,4)+"-"+new String(aic162t).substr(4,6)+"-01";

		document.all.eae007.value = Date.addMonthYM(aic162t,1);
		canSave = false; 	
	}


    
	function doSelect(record){
	
		var aac001 = record.aac001;
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//出生日期
		document.all.aac006.value = record.aac006;
		//性别
		document.all.aac004.value = record.aac004;			
		canSave = false; 
		
		odin.setSelectValue("aic161","61"); //将退休方式默认设为"正常退休"
			
		basicVerify1(aac001,basicVerifySucc,fail);
	
	}

    
    function basicVerifySucc(response){
    	document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
    	aab001Change();
		
		if(!(response.data.aic162==null||response.data.aic162=="")){
			document.all.aic162.value=odin.Ajax.formatDate(response.data.aic162);
		}		
				
		document.all.aic162t.value = response.data.aic162t;
		var aic162=document.all.aic162.value;	
    	document.all.eae007.value = Date.addMonthYM(response.data.aic162t,1);
    	
    	document.all.eic009.value=response.data.eic009;
	
    }
   
      
    function doReset(){
    	odin.reset();
    }

	function cal(){			
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    		return;
    	}

    	var eae007 = document.all.eae007.value;			
		if(eae007 == null || eae007 == ""){
    		odin.alert("“待遇享受开始年月”不能为空！");
    		return;
    	}
    	
    	var eic009 = document.all.eic009.value;			
		if(eic009 == null || eic009 == ""){
    		odin.alert("“发放金额”不能为空！");
    		return;
    	}  	
    	calculateBenefit1(aac001,eic009,eae007,calculateSucc,calculateFail);   						
	}
	
	
	
	
	function calculateFail(response){
		
   		odin.showErrorMessage(response);
		
    }   
    
    function calculateSucc(response){
    	
   		document.all.eac062.value = response.data.eac062;
    	document.all.eac063.value = response.data.eac063;
    	
    	odin.setSelectValue("aae145","11"); //将支付方式默认设为"银行委托发放"
	   	if(document.all.eic009.value=="0" || document.all.eic009.value==0){
    		odin.alert("错误:“发放金额”不能为0!");
    		odin.reset();
    		return;
    	}
    	
    	canSave = true; 
    	call= true;			
	}

	function doChange(response){	
    	document.all.aaz001.value=response.data.aaz001;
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
	//保存
	function save(){
					
		if(!canSave){
			odin.alert("请先点击[计算]按钮计算待遇");
		return;
		}
		
		var aae145 = document.all.aae145.value;
		if(aae145 == "11"){
			var aae008 = document.all.aae008.value;	
			if(aae008 == null || aae008 == ""){
    			odin.alert("委托发放银行不能为空！");
    			return;
    		}	
		}
		
 		odin.submit(document.OldAgeEnterbenefitregForm1,doSuccess,calFail);	
	}


	function doSuccess(response){
  		odin.alert("保存成功",doOther);  		
  	}
  	function doOther(){ 		
  		odin.reset();
  	}
  	
  	function eab009Change(){
		var eab009 = document.all.eab009.value;
		if(eab009 == null || eab009 == ""){
    		return; 
    	}
		filter="aaa105='"+eab009+"'";
		odin.loadDataForSelectStore('eab030','EAB030',null,filter);
		odin.setSelectValue("eab030","");
	}
  	
  	
  	
	function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
		if(aae010==null || aae010=="" || eaz049==null || eaz049=="" || aae009==null || aae009==""){
    		return;
    	}else{
    		var aac001 = document.all.aac001.value;	
    	}	
	}

