	 
	var canSave = false;  
	 var aaz002 = null; 
	 var aac001;
    /**
	 * 搜索条选择的时候调用的方法
	 */
	 var aac001;
	function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		
		aac001=record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		
	    aac001 = document.all.aac001.value;
		loadBasicMessage(aac001,loadBasicMessageSucc,loadBasicMessageFail);	
		findOther(aac001, findOtherSucc, null);		
	}
	
	/**
	 * 加载工伤待遇基本信息失败时调用的方法。
	 */
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function findOtherSucc(response){
		if(response!=null || response!=""){
			for(var i=0;i<response.data.length;i++){
	  			alert("该人员还有"+response.data[i]+"待遇正常享受！");
	  			
	  		}
		}
	}
	
	/**
	 * 加载工伤待遇基本信息成功时调用的方法。
	 */
	function loadBasicMessageSucc(response){
				//取历史发放信息
    	var querySQL="select t.eaz047,t.aae002,(sbp_common.F_AddMonths(t.aae002,1)) as eac064,t.eac046,t.aae145,t.aae008,t.aae010,t.eic013 from ac82 t where t.aac001="+aac001+" and t.eae003 in ('12','13','15') order by t.aae002 desc";
								
		var params = {};
    	params.querySQL = querySQL;
    	params.sqlType = "SQL";
    	odin.loadPageGridWithQueryParams('grid3', params);
    		
    		
    		
    		
    		
		odin.setSelectValue("aab301",response.data.aab301);
		odin.setSelectValue("eab009",response.data.eab009);
		odin.setSelectValue("eab030",response.data.eab030);
		odin.setSelectValue("aac013",response.data.aac013);
	 	
	 	
	 	document.all.aic167.value=response.data.aic167;
	 	
	 	document.all.aic167_1.value=Math.round(response.data.aic167*response.data.aic165*1000)/1000;
	 	document.all.aic167_2.value= Math.round((response.data.aic165-(Math.round(response.data.aic167*response.data.aic165*1000)/1000))*1000)/1000;
	 	
	 	
	 	
	 	if(response.data.cc<0){
		 	if(!confirm("该人员在系统中还有欠费，金额为"+response.data.cc+"\n"+"继续操作点 “确定”")){
	      		odin.reset();
	      		return;
			 }
		 }
	 	
	 	
	 	
	 	
	 	
	 	
	 	
	 	
	 	
		document.all.aaz001.value=response.data.aaz001;
		document.all.aic162.value=response.data.aic162;
		document.all.eae007.value=response.data.eae007;
		document.all.aic165.value=response.data.aic165;
		document.all.elc001.value=response.data.elc001;
		document.all.elc002.value=response.data.elc002;
		document.all.aaz159.value=response.data.aaz159;
		document.all.eic009.value=response.data.eic009;
		document.all.eac061.value=response.data.eac061;
		
//		//支付方式默认为:银行委托发放
//		odin.setSelectValue("aae145","0");
//		aae145Change();
//		
//		//与参保人关系默认为:本人
//		odin.setSelectValue("eae021","01");
//		eae021Change();
		
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}	
//		if(!canSave){
//			alert("请先点击[计算]按钮计算待遇！");
//			return;
//		}
		odin.submit(suburRetireTerminateForm,doSuccess,null);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		alert("终止操作成功！");
  		aaz002=response.data;
  		print(aaz002);
  		odin.reset();
  	}
  	
  	function print(aaz002){
		if(confirm("是否打印城乡居民养老一次性支付单？")){
			odin.billPrint("JX02010067","","YWRZID "+aaz002,true);
			odin.billPrint("JX02010079","","YWRZID "+aaz002,true);
		}
    }
    
    function doReset(){
    	odin.reset();
    }
    
    /**
	 * 当暂停年月改变时调用
	 */
    function eac061Change(){
    	var eac061 = document.all.eac061.value;
    	if(eac061.length != 6){
    		alert("请输入正确格式的时间！例如：200805");
    		document.all.eac061.value = "";
    		return;
    	}
    	if(eac061 > Date.addMonthYM(SysParam.pjym,1)){
    		alert("终止年月不能晚于"+Date.addMonthYM(SysParam.pjym,1));
    		document.all.eac061.value = "";
    		return;
    	}
    	canSave = false;
    }
    
    function eac157Change()
    {
    	var eac157=document.all.eac157.value;
    	if(eac157.length != 8){
    		alert("请输入正确格式的时间！例如：20080501");
    		document.all.eac157.value = "";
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
    		alert("必须先输入终止年月！");
    		return;
    	}
    	var aaz159 = document.all.aaz159.value;
    	calculateBenefit(aac001,aaz159,eac061,calculateBenefitSucc,calculateBenefitFail);
    }
    
    function calculateBenefitSucc(response){
    	document.all.eic007.value=response.data.eic007;
    	//document.all.eic007s.value=response.data.eic007s;
		document.all.eic015.value=response.data.eic015;
		document.all.eac046.value=response.data.eac046;
		document.all.xcysycxbtye.value=response.data.xcysycxbtye;
		if(document.all.eac060.value=="800316"){
			document.all.eic015.value=0;
			document.all.eac046.value=0;
			document.all.eic007.value=0;
			document.all.xcysycxbtye.value=0;
		}
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }
    
   		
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
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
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
		var aae136=document.all.aae136.value;
		getReciAcc(aae136,getReciAccSucc,null);
	}
	
	function getReciAccSucc(response)
	{
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
		document.all.eaz049.value=response.data.eaz049;
		
	}
    function eic007Change(){
		
		var eic007 = document.all.eic007.value;
		//var eic007s = document.all.eic007s.value;
		var eic015 = document.all.eic015.value;
		//document.all.eac046.value = Math.round(parseFloat(parseFloat(eic007) + parseFloat(eic007s) - parseFloat(eic015))*100)/100;
		document.all.eac046.value = Math.round(parseFloat(parseFloat(eic007) + parseFloat(eic015))*100)/100;
		
	}
   function eic0071Change(){
		
		if(parseFloat(document.all.eic015.value)>0){
			odin.alert("扣减养老金不能为正");
			
		}
		var eic007 = document.all.eic007.value;
		//var eic007s = document.all.eic007s.value;
		var eic015 = document.all.eic015.value;
		//document.all.eac046.value = Math.round(parseFloat(parseFloat(eic007) + parseFloat(eic007s) - parseFloat(eic015))*100)/100;
		document.all.eac046.value = Math.round(parseFloat(parseFloat(eic007) + parseFloat(eic015))*100)/100;
		
	}
	 function defaultSumRender(v, params, data){
		return odin.round(v,2);
	}
	 function doDbClick(grid,rowIndex,event){
    	var ds=grid.store.data;
		var eaz047=ds.itemAt(rowIndex).get("eaz047");
		var aac001=document.all.aac001.value;
		window.showModalDialog(contextPath+"/pages/suburbiamgmt/allaroundquery/HistoryPayInfo.jsp?eaz047="+eaz047+"&aac001="+aac001,null,"help:no;status:no;dialogWidth:49;dialogHeight:31");     
	}
    
	
	
    


