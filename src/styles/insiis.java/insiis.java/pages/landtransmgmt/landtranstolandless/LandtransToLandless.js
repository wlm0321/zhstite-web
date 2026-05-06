	
	var canSave = false;  
	 
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
		var aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);		
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
		
		document.all.aaz159.value=response.data.aaz159;
		document.all.aaz001.value="";
		document.all.eac070.value=response.data.eac070;
		document.all.eac061.value=response.data.eac061;
		odin.setSelectValue("aaz289","1302");//缴费档次
		
		//支付方式默认为:银行委托发放
		odin.setSelectValue("aae145","0");
		aae145Change();
		
		//与参保人关系默认为:本人
		odin.setSelectValue("eae021","01");
		eae021Change();
		
		var eac070=document.all.eac070.value;
		if(eac070=="2"){
			document.all.aic162.value=response.data.aic162;
			document.all.eae007.value=response.data.eae007;
			document.all.aic165.value=response.data.aic165;
	
			var benefitListStore=Ext.getCmp("list").store;
    		var rs=new Array(response.data.list.length);
  			for(i=0;i<response.data.list.length;i++){
    			rs[i] = new Ext.data.Record(response.data.list[i]);
    		}
			benefitListStore.removeAll();
  			benefitListStore.add(rs);
  			
  			document.getElementById("aaaa").style.display="";
			document.getElementById("bbbb").style.display="";
			
		}else{
			document.getElementById("aaaa").style.display="none";
			document.getElementById("bbbb").style.display="none";
		}	
	}
	
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
    	var aaz001 = document.all.aaz001.value;
    	if(aaz001 == null || aaz001 == ""){
    		alert("必须先选定单位！");
    		return;
    	}
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		odin.submit(landtransToLandlessForm,doSuccess,null);
	}	
	
	function doSuccess(response){
  		alert("变动操作成功！");
  		var ezz003 = document.all.ezz003.value;
  		if(parseFloat(ezz003)>0){
  			print(response.data);
  		}
  		odin.reset();
  	}
  	
  	function print(aaz002){
		if(confirm("是否打印土地流转转被征地支付单(个人)？")){
			odin.billPrint("YW02010022","","YWRZID "+aaz002,true);
		}
    }
  	
    function doReset(){
    	odin.reset();
    }
	
	function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("变动年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    
    
    function doCount(){
    	
    	var aac001 = document.all.aac001.value;
    	if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	var eac061 = document.all.eac061.value;
    	if(eac061 == null || eac061 == ""){
    		alert("必须先输入变动年月！");
    		return;
    	}
    	var aaz289 = document.all.aaz289.value;
    	if(aaz289 == null || aaz289 == ""){
    		alert("必须先选择缴费档次！");
    		return;
    	}
    	var aaz159 = document.all.aaz159.value;
    	
    	eac061 = Date.addMonthYM(eac061,-1);
    	calculateBenefit(aac001,aaz159,eac061,aaz289,calculateBenefitSucc,calculateBenefitFail);
    		
    }
    
    function calculateBenefitSucc(response){
    	document.all.aae019.value=response.data.aae019;
    	document.all.aae239.value=response.data.aae239;
		document.all.eac046.value=response.data.eac046;
		document.all.ezz003.value=response.data.ezz003;
		
		var benefitListStore=Ext.getCmp("list1").store;
    	var rs=new Array(response.data.list1.length);
  		for(i=0;i<response.data.list1.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list1[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
		
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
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
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    }

