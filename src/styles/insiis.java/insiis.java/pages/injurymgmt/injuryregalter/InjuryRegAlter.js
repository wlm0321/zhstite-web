	
	var canSave= true;
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
 function save(){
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
				if(document.all.alc034s.value == null || document.all.alc034s.value == ""){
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
			odin.submit(injuryRegAlterForm,doSaveSuccess,null);
	  	}
	 }
	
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
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record,regdata){
		//人员ID
		document.all.aac001.value = record.aac001;
		//工伤认定ID
		document.all.aaz127.value = regdata.aaz127;
		//工伤时所在单位
		document.all.aaz001.value = regdata.aaz001;
		//与工伤职工关系
		odin.setSelectValue("ala023",regdata.ala023);
		//受伤时职业
		odin.setSelectValue("aca111",regdata.aca111);
		//工伤类别
		odin.setSelectValue("alc027",regdata.alc027);
//		//工伤发生时间
//		//document.all.alc020.value = odin.Ajax.formatDate(regdata.alc020);
//		alert(regdata.alc020s);
//		var alc020 = regdata.alc020s;
//		document.all.alc020.value = regdata.alc020s;
		//报告日期
		document.all.alc026.value = regdata.alc026s;
//		//申请日期
//		document.all.alc019.value = regdata.alc019s;
		//交通事故
		odin.setSelectValue("elc054",regdata.elc054);
		//document.all.elc054.value = regdata.elc054;
		//事故类别
		odin.setSelectValue("ala028",regdata.ala028);
		//事故地点
		document.all.elc010.value = regdata.elc010;
		//伤害程度
		odin.setSelectValue("alc021",regdata.alc021);
		//伤害部位
		document.all.alc022.value = regdata.alc022;
		alc022Change();
		//伤害部位1
		odin.setSelectValue("alc042",regdata.alc042);
		//伤害部位2
		odin.setSelectValue("alc043",regdata.alc043);
		//伤害部位3
		odin.setSelectValue("alc044",regdata.alc044);
		//伤害部位4
		odin.setSelectValue("alc046",regdata.alc046);
		//伤害部位5
		odin.setSelectValue("alc047",regdata.alc047);
		//职业病名称1
		odin.setSelectValue("ala017",regdata.ala017);
		//职业病名称2
		odin.setSelectValue("ala029",regdata.ala029);
		//违章指挥
		odin.setSelectValue("elc011",regdata.elc011);
		//事故摘要
		document.all.elc022.value = regdata.elc022;
		//认定结论
		odin.setSelectValue("ala015",regdata.ala015);
		//认定书编号
		document.all.alc011.value = regdata.alc011;
		//认定单位
		document.all.alc030.value = regdata.alc030;
		//认定日期
		document.all.alc031.value = regdata.alc031s;
		//申请鉴定事项
		odin.setSelectValue("alc052",regdata.alc052);
		//鉴定类别
		odin.setSelectValue("ala019",regdata.ala019);
		alc052Change();
		odin.setSelectValue("alc180",regdata.alc180);
		odin.setSelectValue("alc181",regdata.alc181);
		odin.setSelectValue("alc182",regdata.alc182);
		odin.setSelectValue("alc183",regdata.alc183);
		//伤残等级
		odin.setSelectValue("ala040",regdata.ala040);
		
		//伤残等级鉴定编号
		document.all.alc035.value = regdata.alc035;
		//伤残等级鉴定单位
		document.all.elz001.value = regdata.elz001;
		//伤残等级鉴定日期
		if(regdata.alc034 != null){
			document.all.alc034s.value = odin.Ajax.formatDate(regdata.alc034);
		}
		//护理依赖等级
		odin.setSelectValue("alc060",regdata.alc060);
		//护理依赖等级鉴定编号
		document.all.elc012.value = regdata.elc012;
		//护理依赖等级鉴定单位
		document.all.elz002.value = regdata.elz002;
		//
		document.all.alc054.value = regdata.alc054;
		//护理依赖等级鉴定日期
		if(regdata.elc013 != null){
			document.all.elc013.value = odin.Ajax.formatDate(regdata.elc013);
		}
		//非法用工标识
		odin.setSelectValue("aac113",regdata.aac113);
		//配置辅助器具确认结论
		odin.setSelectValue("alc055",regdata.alc055);
		//康复性治疗确认结论
		odin.setSelectValue("alc059",regdata.alc059);
		//工伤直接导致疾病确认结论
		odin.setSelectValue("alc062",regdata.alc062);
		//旧伤复发确认结论
		odin.setSelectValue("alc063",regdata.alc063);
		//因工死亡时间
		document.all.alc040.value = regdata.alc040s;
		//备注
		document.all.aae013.value = regdata.aae013;
		//odin.setSelectValue("elc075",regdata.elc075);
		odin.setSelectValue("elc080",regdata.elc080);
		
		odin.setSelectValue("elc204",regdata.elc204);
		//查询工伤发生时间
		selectTime(document.all.aaz127.value,document.all.aac001.value,selectTimeSucc,selectTimeFail);

		getPersonAccount(record.aac001,getPersonAccountSucc,null);
		
	}
	
	
	function getPersonAccountSucc(response){
		odin.setSelectValue("aae008gr",response.data.aae008);
		document.all.aae009gr.value = response.data.aae009;
		document.all.aae010gr.value = response.data.aae010;
	}
	
	function selectTimeSucc(response){
		
		//工伤发生时间
		//document.all.alc020.value = odin.Ajax.formatDate(regdata.alc020);
		document.all.alc020.value =response.data.alc020;
		odin.setSelectValue("alc020y",response.data.alc020y);
		odin.setSelectValue("alc020m",response.data.alc020m);
		odin.setSelectValue("alc020s",response.data.alc020s);

		//申请日期
		document.all.alc019.value = response.data.alc019;
		odin.setSelectValue("alc019y",response.data.alc019y);
		odin.setSelectValue("alc019m",response.data.alc019m);
		odin.setSelectValue("alc019s",response.data.alc019s);
		
		if(response.data.alc040==""||response.data.alc040==null){
			
		}else{
		document.all.alc040.value = response.data.alc040;
		odin.setSelectValue("alc040y",response.data.alc040y);
		odin.setSelectValue("alc040m",response.data.alc040m);
		odin.setSelectValue("alc040s",response.data.alc040s);
		}
//		if(response.data.biaoji=='1'){
//			odin.setSelectValue("elc075","1");
//		}else{
//			odin.setSelectValue("elc075","0");
//		}
		var aaz127 = document.all.aaz127.value;
		checkAlreadyConfirm(aaz127,checkAlreadyConfirmSucc,checkAlreadyConfirmFail);
	}
	function selectTimeFail(){
		alert("FAIL");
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
    //申请鉴定事项
	 function alc052Change(){
    	var alc052 = document.all.alc052.value;
    	if(alc052 == null || alc052 == ""){
    		document.getElementById("eee").style.display="none";
    	}else{
    		document.getElementById("eee").style.display="";
    	}
    }
	function checkAlreadyConfirmSucc(response){
		var aaz001 = document.all.aaz001.value;
		loadCompanyInfo(aaz001,loadCompanyInfoSucc,loadCompanyInfoFail);
	}  
	
	function checkAlreadyConfirmFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}  
	
	function loadCompanyInfoSucc(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		aab001Change();
	}
	
	function loadCompanyInfoFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	
	function doFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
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
    	var alc020 = document.all.alc020.value;
    	var alc020y = document.all.alc020y.value;
    	var alc020m = document.all.alc020m.value;
    	var alc020s = document.all.alc020s.value;
    	//比较工伤发生时间和工伤参保时间
    	checkInjuryDate(aac001,aaz001,alc020,alc020y,alc020m,alc020s,checkInjuryDateSucc,checkInjuryDateFail);
    }  
    
     function alc019Change(obj){
     		 var alc019 = document.all.alc019.value;
    	   if(controlDate(obj,alc019.length) == false){
    		document.all.alc019.value = "";
    		return;
    	}
    		alc019cChange();
    }
    function alc019bChange(){
    	alc019cChange();
    }
    function alc019cChange(){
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
    }
    function checkInjuryDateSucc(response){
    	canSave= true;
    }
    
	function checkInjuryDateFail(response){
		
		if(!confirm("录入的工伤发生时间早于申报时间！"+"\n"
				+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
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
    	var alc034s = document.all.alc034s.value;
    	if(alc034s == null || alc034s == ""){
    		return; 
    	}
    	if(controlDate(obj,alc034s.length) == false){
    		document.all.alc034s.value = "";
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
    	if(controlDate(obj,alc040.length) == false){
    		document.all.alc040.value = "";
    	}	
    	if(alc040!=null && alc040!=""){
    		odin.setSelectValue("alc040y","00");
    		odin.setSelectValue("alc040m","00");
    		odin.setSelectValue("alc040s","00");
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
    }

