	
	var canSave= false;
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	 function save(){
	 	if(!canSave){
		 odin.alert("该人员在该单位的工伤发生时间早于申报时间！");
		 return;	
	    }
	    var aac001 = document.all.aac001.value;
	    var ala040 = document.all.ala040.value;
		var alc060 = document.all.alc060.value;
		if(aac001 == null || aac001 == ""){
    		odin.alert("必须先选定人员！");
    	}else{ 
    		if(ala040 == "00"){
				if(document.all.alc040.value == null || document.all.alc040.value == ""){
					odin.alert("必须输入因工死亡时间！");
					return;
				}
    		}
    	if(ala040 == null || ala040 == ""){
    		odin.alert("必须先选定人员伤残等级！");
    		return;
    	}else
		{ if (ala040 !="11" && ala040 !="00"){
				if(document.all.alc034.value == null || document.all.alc034.value == ""){
					odin.alert("必须输入伤残等级鉴定日期");
					return;
				}
//				if(document.all.alc035.value == null || document.all.alc035.value == "" ){
//					odin.alert("必须输入伤残等级鉴定编号");
//					return;
//				}
			}
    	}
			
			if((alc060 != null && alc060 != "")&& alc060 != "9"){
				if(document.all.elc013.value == null ||document.all.elc013.value == ""){
					odin.alert("必须输入护理等级鉴定日期");
					return;
				}
//				if(document.all.elc012.value == null || document.all.elc012.value == ""){
//					odin.alert("必须输入护理等级鉴定编号");
//					return;
//				}
			}
			
			odin.submit(InjuryRegActionForm,doSaveSuccess,null);
	  	}
	 }
	 
//	function save1(){
//		var aac001 = document.all.aac001.value;
//		var ala040 = document.all.ala040.value;
//		
//		if(aac001 == null || aac001 == ""){
//    		alert("必须先选定人员！");
//    	}else{ 
//    		if(ala040 == "00"){
//				if(document.all.alc040.value == null || document.all.alc040.value == ""){
//					alert("必须输入因工死亡时间！");
//				}else{
////					if(!canSave){
////						var aae013 = document.all.aae013.value;
////						if(aae013 == null || aae013 == ""){
////							document.all.aae013.value = "工伤发生时间早于申报时间";
////						}else{
////							document.all.aae013.value = aae013.concat(";工伤发生时间早于申报时间");
////						} 
////					}	
//								
//					odin.submit(injuryRegActionForm,doSaveSuccess,null); 
//				}
//			}else{
//			
////				if(!canSave){
////					var aae013 = document.all.aae013.value;
////					if(aae013 == null || aae013 == ""){
////						document.all.aae013.value = "工伤发生时间早于申报时间";
////					}else{
////						document.all.aae013.value = aae013.concat(";工伤发生时间早于申报时间");
////					} 
////				}	
//				odin.submit(injuryRegActionForm,doSaveSuccess,null);
//		  	}
//    	}
//    	
//	}	
	
	/**
	 * 做重置的JS调用
	 */
	function doReset(){
    	odin.reset();
    }
    
    /**
	 * 保存成功之后的回调函数
	 */
	function doSaveSuccess(response){
  		odin.alert("保存成功",other);
  	}
  	function other(){
  		odin.reset();
  	}
  	/**
	 * 人员选择时的JS调用,判断该人员是否参加工伤,并查出该人所在单位
	 */
	function doSelect(record){
		document.all.aac001.value = record.aac001;
		var aac001 = document.all.aac001.value;
		//检验是不是有参加险种
		checkJoinInsurance(aac001,doSuccess,doFail);
	}
	
	
	/**
	 * 判断该人是否已有登记过的工伤记录
	 */
	function doSuccess(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		odin.setSelectValue('eab025',response.data.eab025);
		aab001Change();
		var aac001 = document.all.aac001.value;
		if(response.data.biaoji=='0'){
			//document.all.elc075.value='0';
			odin.setSelectValue('elc075','0')
		}else{
			//document.all.elc075.value='1';
			odin.setSelectValue('elc075','1')
		}
				       
		//检验该人是否有登记的工伤信息
		checkAlreadyRegister(aac001,doCheckSuccess,doCheckFail);
		
		
	}
	
	
	function doFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	function doCheckSuccess(response){

		if(!confirm("该人已经登记过工伤信息"+"\n"
				+"工伤时间："+odin.Ajax.formatDate(response.data.alc020)+"\n"	
				+"工伤类型："+response.data.alc027+"\n"
				+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	    }			
		odin.setSelectValue("ala015","1");
//		odin.setSelectValue("elc011","1");
		odin.setSelectValue("alc060","9");
//		odin.setSelectValue("alc027","1");
		odin.setSelectValue("ala040","11");
		odin.setSelectValue("elc075","0");
//		odin.setSelectValue("alc021","3");
//		document.all.alc030.value = "嘉兴市人事劳动社会保障局";
//		document.all.alc011.value = "嘉工伤认定()第号";
//		document.all.alc035.value = "嘉兴市劳鉴义字[]第号";
//		document.all.elz001.value = "嘉兴市劳动能力鉴定委员会";
//		document.all.elc010.value = "公司内";
//		document.all.alc020.focus();
        var aac001=document.all.aac001.value;

        retrieveOwe(aac001,retrieveOweSuccess,retrieveOweFail);
       

	}
	
	function retrieveOweSuccess(response){
	if(response.data.length>0){
		var rs=window.showModalDialog(contextPath+"/pages/common/OweConfirm.jsp",response.data,"help:no;status:no;dialogWidth:35;dialogHeight:25");
		if(!rs){
			odin.reset();
		}
	}
   }
   
   function retrieveOweFail(response){
	odin.showErrorMessage(response);
   }
	
	function doCheckFail(response){
   		odin.setSelectValue("ala015","1");
//		odin.setSelectValue("elc011","1");
		odin.setSelectValue("alc060","9");
//		odin.setSelectValue("alc027","1");
		odin.setSelectValue("ala040","11");
//		odin.setSelectValue("alc021","3");
//		document.all.alc030.value = "嘉兴市人事劳动社会保障局";
//		document.all.alc011.value = "嘉工伤认定()第号";
//		document.all.alc035.value = "嘉兴市劳鉴义字[]第号";
//		document.all.elz001.value = "嘉兴市劳动能力鉴定委员会";
//		document.all.elc010.value = "公司内";
//		document.all.alc020.focus();
    }
    
    /**
	 * 判断工伤发生时间是否早于参保时间
	 */	    
      function alc020Change(obj){
    	var alc020 = document.all.alc020.value;
    		if(controlDate(obj,alc020.length) == false){
    		document.all.alc020.value = "";
    		return;
    	}
    	 odin.setSelectValue("alc020y","00");
    	 odin.setSelectValue("alc020m","00");
    	 odin.setSelectValue("alc020s","00");
    	getPersonAccount(document.all.aac001.value,getPersonAccountSucc,null);
    	getBankAccountInfo(document.all.aaz001.value,getBankAccountInfoSucc,null);
     	aaaaa();
    }
    
    function alc020bChange(){
    	aaaaa();
    	
    	
    }
    
    function aaaaa(){
    	var alc020 = document.all.alc020.value;
         var alc020y = document.all.alc020y.value;
          var alc020m = document.all.alc020m.value;
           var alc020s = document.all.alc020s.value;
        if(alc020 == null || alc020 == ""){
    		return; 
    	}
    	if(alc020y == null || alc020y == ""){
    		return; 
    	}
    	if(alc020m == null || alc020m == ""){
    		return; 
    	}
    	if(alc020s == null || alc020s == ""){
    		return; 
    	}
    	if(document.all.aac001.value == null || document.all.aac001.value == ""){
    		canSave= false;
    		return; 
    	}
    	if(document.all.alc020.value == null || document.all.alc020.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.alc020y.value == null || document.all.alc020y.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.alc020s.value == null || document.all.alc020s.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.alc020m.value == null || document.all.alc020m.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.aaz001.value == null || document.all.aaz001.value == ""){
    		canSave= false;
    		return;
    	}
    	
    	var aac001 = document.all.aac001.value;
    	var aaz001 = document.all.aaz001.value;
    	
    	//比较工伤发生时间和工伤参保时间
    	checkInjuryDate(aac001,aaz001,alc020,alc020y,alc020m,alc020s,checkInjuryDateSucc,checkInjuryDateFail);
    }  
    
    function alc019Change(obj){
     		 var alc019 = document.all.alc019.value;
    	   if(controlDate(obj,alc019.length) == false){
    		document.all.alc019.value = "";
    		return;
    	}
    	    odin.setSelectValue("alc019y","00");
    		odin.setSelectValue("alc019m","00");
    		odin.setSelectValue("alc019s","00");
    		alc019cChange();
    }
    function alc019bChange(){
    	alc019cChange();
    }
    function alc019cChange(){
    	var alc020=document.all.alc020.value;
    	 var alc019 = document.all.alc019.value;
         var alc019y = document.all.alc019y.value;
          var alc019m = document.all.alc019m.value;
           var alc019s = document.all.alc019s.value;
        if(alc019 == null || alc019 == ""){
    		return; 
    	}
    	if(alc019y == null || alc019y == ""){
    		return; 
    	}
    	if(alc019m == null || alc019m == ""){
    		return; 
    	}
    	if(alc019s == null || alc019s == ""){
    		return; 
    	}

    	if(document.all.alc019.value == null || document.all.alc019.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.alc019y.value == null || document.all.alc019y.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.alc019s.value == null || document.all.alc019s.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.alc019m.value == null || document.all.alc019m.value == ""){
    		canSave= false;
    		return;
    	}
		findDay(alc020,alc019,findSucc,findFail);
		
    }
    function findSucc(response){
    	
    	var nums=response.data;
    	if(nums>30){
			document.all.aae013.value = "申请日期已晚于工伤发生时间30天";
			if(!confirm("申请日期已晚于工伤发生时间30天"+"\n"
				+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	    }			
			 //alert("申请日期以晚于工伤发生时间30天");
		}
    }
    function findFail(){
  		alert("FAIL");
  	}
    
//    function getPersonInsuranceInfSucc(response){
//    	
//    	var aac001 = document.all.aac001.value;
//    	var aaz001 = document.all.aaz001.value;
//    	var alc020 = document.all.alc020.value;
//    	checkInjuryDate(aac001,aaz001,alc020,checkInjuryDateSucc,checkInjuryDateFail);
//    	
//    }
//    
//    function getPersonInsuranceInfFail(response){
//    	
//    	if(!confirm("该人员与该单位没有委托关系！"+"\n"
//				+"继续操作点 “确定”")){
//	      	odin.reset();
//	      	return;
//	   	}	
//	   	
//	   	canSave= true;
//    }
    
    function checkInjuryDateSucc(response){
    	if(response.data){
    		canSave= true;
    	}else{
    		if(!confirm("录入的工伤发生时间早于申报时间！"+"\n"
				+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	   	}	
	      loadInjuryTimeFlag(loadInjuryTimeFlagSucc,null);
    	}
   }
   
   
    
	function checkInjuryDateFail(response){
	    odin.reset();
    }

    function loadInjuryTimeFlagSucc(response){	
		if(response.data){	
			canSave= true;
		}else{
			odin.alert("您没有这项权限！请联系管理员授权！",other);
			
		}
	}
    function other(){
    	odin.reset();
    }
         //伤害部位挑选
    function alc022Change(){
    	var alc022 = document.all.alc022.value;
    	if(alc022 == null || alc022 == ""){
    		document.getElementById("bbb").style.display="none";
    	}else{
    		document.getElementById("bbb").style.display="";
    	}
    }
    //申请鉴定（确认）事项选择
    function alc052Change(){
    	var alc052 = document.all.alc052.value;
    	if(alc052 == null || alc052 == ""){
    		document.getElementById("eee").style.display="none";
    	}else{
    		document.getElementById("eee").style.display="";
    	}
    }
    function alc026Change(obj){
    	var alc026 = document.all.alc026.value; 
    	if(alc026 == null || alc026 == ""){
    		return; 
    	}
    	if(controlDate(obj,alc026.length) == false){
    		document.all.alc026.value = "";
    	}	
    }
    
    function alc031Change(obj){
    	var alc031 = document.all.alc031.value;
    	if(alc031 == null || alc031 == ""){
    		return; 
    	}
    	if(controlDate(obj,alc031.length) == false){
    		document.all.alc031.value = "";
    	}	
    }
    
    function alc034Change(obj){
    	var alc034 = document.all.alc034.value;
    	if(alc034 == null || alc034 == ""){
    		return; 
    	}
    	if(controlDate(obj,alc034.length) == false){
    		document.all.alc034.value = "";
    	}
    	if(document.all.ala040.value=="00"){
    		document.all.alc034.value = "";
    	}	
    }
    
    function elc013Change(obj){
    	var elc013 = document.all.elc013.value;
    	if(elc013 == null || elc013 == ""){
    		return; 
    	}
    	if(controlDate(obj,elc013.length) == false){
    		document.all.elc013.value = "";
    	}	
    }
    
    function alc040Change(obj){
    	var alc040 = document.all.alc040.value;
    	if(alc040!=null && alc040!=""){
    		odin.setSelectValue("alc040y","00");
    		odin.setSelectValue("alc040m","00");
    		odin.setSelectValue("alc040s","00");
    	}
    	if(controlDate(obj,alc040.length) == false){
    		document.all.alc040.value = "";
    	}	
    	alc040cChange();
    }
    function alc040bChange(){
    	alc040cChange();
    }
    function alc040cChange(){
    	var alc040 = document.all.alc040.value;
    	var alc040y = document.all.alc040y.value;
    	var alc040m = document.all.alc040m.value;
    	var alc040s = document.all.alc040s.value;
    	if(alc040 == null || alc040 == ""){
    		return; 
    	}
    	if(alc040y == null || alc040y == ""){
    		return; 
    	}
    	if(alc040m == null || alc040m == ""){
    		return; 
    	}
    	if(alc040s == null || alc040s == ""){
    		return; 
    	}
    }
    
    function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    	if(document.all.aac001.value == null || document.all.aac001.value == ""){
    		canSave= false;
    		return; 
    	}
    	if(document.all.alc020.value == null || document.all.alc020.value == ""){
    		canSave= false;
    		return;
    	}
    	if(document.all.aaz001.value == null || document.all.aaz001.value == ""){
    		canSave= false;
    		return;
    	}
    	var aac001 = document.all.aac001.value;
    	var aaz001 = document.all.aaz001.value;
    	var alc020 = document.all.alc020.value;
    	checkInjuryDate(aac001,aaz001,alc020,checkInjuryDateSucc,checkInjuryDateFail);	
    	getPersonAccount(aac001,getPersonAccountSucc,null);
    	getBankAccountInfo(aaz001,getBankAccountInfoSucc,null);
		
	}
	
	
	function getPersonAccountSucc(response){
		odin.setSelectValue("aae008gr",response.data.aae008);
		document.all.aae009gr.value = response.data.aae009;
		document.all.aae010gr.value = response.data.aae010;
	}
	function getBankAccountInfoSucc(response){
		document.all.aae008dw.value = response.data.eaz049;
		document.all.aae009dw.value = response.data.aae009;
		document.all.aae010dw.value = response.data.aae010;
	}
	
	function getDateFromString(strDate) //时间函数
    {
        var arrYmd = strDate.split("-"); ;
        var numYear = parseInt(arrYmd[0]);
        var numMonth = parseInt(arrYmd[1]) - 1;
        var numDay = parseInt(arrYmd[2]);
        var numHours = parseInt(00);
        var numMinutes = parseInt(00);
        return new Date(numYear, numMonth, numDay, numHours, numMinutes);
    }
    //伤残等级与护理依赖等级相关联
    function alc060Change(){
    	if(document.all.ala040.value=="05" || document.all.ala040.value=="06" || document.all.ala040.value=="07" || document.all.ala040.value=="08" || document.all.ala040.value=="09" || document.all.ala040.value=="10"){
    		document.all('alc060_combo').readOnly = true;
		   	odin. setComboReadOnly ('alc060',true);
		   	odin.setDateReadOnly("elc013",true);
  			document.all.elc013.readOnly=true;
  			document.all.elz002.readOnly=true; 
    	}else{
    		document.all('alc060_combo').readOnly = false;
		   	odin. setComboReadOnly ('alc060',false);
		   	odin.setDateReadOnly("elc013",false);
  			document.all.elc013.readOnly=false;
  			document.all.elz002.readOnly=false; 
    	}
    	if(document.all.ala040.value=="00"){
    		document.all.alc034.disabled =true;
    	}
    }

