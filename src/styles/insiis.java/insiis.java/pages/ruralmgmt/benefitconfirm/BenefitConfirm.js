	  
	var canSave = false; 
	var aac006 ;
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	
	
	    
	function doSelect(response){
		//人员ID
		document.all.aac001.value = response.aac001;
		document.all.aac001.value = response.aac001;
		document.all.aac006.value = response.aac006;
		document.all.aac004.value = response.aac004;
		document.all.aae135.value = response.aae135;
		document.all.aac003.value = response.aac003;
		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","11");
		aae145Change();
		
		canSave = false; 
		
		var aac001 = document.all.aac001.value;
	    aac006 = document.all.aac006.value; 
		var aac004 = document.all.aac004.value;
		basicVerify(aac001,aac006,aac004,basicVerifySucc,basicVerifyFail);
		getErz001(aac001,setErz001,null);
	}
	
	function basicVerifyFail(response){
   		
   		odin.showErrorMessage(response);
		odin.reset();
    
    }
    
    function basicVerifySucc(response){
		document.all.eae007s.value = response.data.eae007s;
    	document.all.aic162.value = response.data.aic162;
    	document.all.eae007.value = response.data.eae007;
    	document.all.aaz159.value = response.data.aaz159;   	
    	document.all.aab001.value=response.data.aab001;
		document.all.aab004.value=response.data.aab004;
		document.all.enc110.value=response.data.enc110;
		aae145Change();
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value = response.data.aae010;
		
		aab001Change();
		
		
    }
	function setErz001(response){

 	document.all.erz002.value=response.data.erz002;

 }
	function aic162Change(obj){
		var aic162 = document.all.aic162.value;
        if(aic162 == null || aic162 == ""){
    		return; 
    	}
    	if(controlDate(obj,aic162.length) == false){
    		document.all.aic162.value = "";
    		return;
    	}
    	
    	var aic162s = document.all.aic162.value;
		var aic162ss = aic162s.replace("-","");
		aic162s = aic162ss.replace("-",""); 
		document.all.eae007.value = Date.addMonthYM((parseInt(aic162s)/100),1);
			
		canSave = false; 	
	}
	
	
	function eae007Change(){
		var eae007 = document.all.eae007.value;//待遇享受开始年月
    		if(eae007.length != 6){
    			alert("请输入正确格式的时间！例如：200805");
    			document.all.eae007.value = "";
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
					
		var aic162 = document.all.aic162.value;
		if(aic162 == null || aic162 == ""){
    		alert("“退休时间”不能为空！");
    		return;
    	}
		
    	var eae007 = document.all.eae007.value;	
		if(eae007 == null || eae007 == ""){
    		alert("“待遇享受开始年月”不能为空！");
    		return;
    	}
    	var eae007s=null; 
    	eae007s=document.all.eae007s.value;	  		
    	calculateBenefit(aac001,aic162,eae007,eae007s,aac006,calculateSucc,calculateFail);
    						
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function calculateSucc(response){
    	
    	document.all.eic009.value = response.data.eic009;
    	document.all.eac062.value = response.data.eac062;
    	document.all.eac063.value = response.data.eac063;
    	document.all.flag.value = response.data.flag;
    	var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.item.length);
  		for(i=0;i<response.data.item.length;i++){
    		rs[i] = new Ext.data.Record(response.data.item[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	canSave = true; 		
   
    }
	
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
			
		odin.getGridJsonData("list"); 
 
		odin.submit(ruralBenefitConfirmForm,doSuccess,null);
	}	
	
	function doSuccess(response){
  		alert("保存成功");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
    }

    
	function aae145Change(response){
		var aae145 = document.all.aae145.value;
		//alert(aae145);
		if(aae145 == "31"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ccc").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none";
			var aae135=document.all.aae135.value;
			if(aae135==''||aae135==null)
			{
				alert("请先选择人员！");
				return;
			} 
			else
			{
				getReciAcc(aae135,getReciAccSucc,null);//获取本人账号
			}
		}
		if(aae145 == "12"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "14"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	//获取个人账号成功
	function getReciAccSucc(response)
	{
		//alert(response.data.aae009)
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		//document.all.aae009.value=response.data.aae009;
		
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
	
	function checkIsNum(str){ 
  		var i,j,strTemp; 
  		strTemp="0123456789"; 
  		for (i=0;i<str.length;i++){ 
    		j=strTemp.indexOf(str.charAt(i));  
    		if (j==-1){ 
    			//说明有字符不合法 
    			return 0; 
    		} 
  		} 
		//说明合法 
		return 1; 
	} 
	
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	} 
	
	

