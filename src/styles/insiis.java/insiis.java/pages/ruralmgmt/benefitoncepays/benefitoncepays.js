	  
	var canSave = false; 
	var aac001 = null;
	var aac006 = null; 
	var aac004 = null;  
	function takeSucc(response){
		document.all.cal.value=response.data;
	}
	function takeFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	 
   function doSelect(record){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//出生日期
		document.all.aac006.value = record.aac006;
		//性别
		document.all.aac004.value = record.aac004;
		document.all.aae135.value = record.aae135;
		document.all.eac001.value = record.eac001;
		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","21");
		aae145Change();
		
		canSave = false; 	
		 aac001 = document.all.aac001.value;
		 aac006 = document.all.aac006.value; 
		 aac004 = document.all.aac004.value; 
		acn1info(aac001,acn1Suc,basicVerifyFail);
		settip(aac001,settipSucc,null);
		daiYuCheck(aac001,daiYuCheckSucc,null);
	}
	function settipSucc(response){
		if(response.data)
			alert(response.data);
	
	}
	function daiYuCheckSucc(response){
		if(response.data){
			alert(response.data);
			odin.reset();
		}
	}
	
	function basicVerifyFail(response){	
   		odin.showErrorMessage(response);
		odin.reset();
    
    }
    
    function basicVerifySucc(response){
  
    	document.all.aaz159.value = response.data.aaz159;   	
    	document.all.aab001.value=response.data.aab001;   	
		document.all.aab004.value=response.data.aab004;
		document.all.enc110.value=response.data.enc110;
		document.all.eac061.value=SysParam.pyym;
		aab001Change();		
    }  
	  
    function doReset(){
    	odin.reset();
    }

    	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
	}	

	function basicVerifyFail(response){
   		
   		odin.showErrorMessage(response);
		odin.reset();
    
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
    	
		canSave = false; 	
	}
	
	function doCount(){
		
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
//    	var cal = document.all.cal.value;
//    	if(cal == null || cal == ""){
//    		alert("记账利率不能为空！");
//    		return;
//    	}
		var eac061 = document.all.eac061.value;
    	calculateBenefit(aac001,eac061,calculateSucc,calculateFail);
    						
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
    function calculateSucc(response){
    	
    	var benefitListStore=Ext.getCmp("list2").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	canSave = true; 		
   
    }
	
	function save(){
	     if(document.all.aae145.value='21'){
	      if(!document.all.aae009.value){
	      	alert("开户名不能为空");
	      	return; 
	      }
	      if(!document.all.aae010.value){
	      	alert("银行卡号不能为空");
	      	return; 
	      }
	       if(!document.all.aae008.value){
	      	alert("发放银行不能为空");
	      	return; 
	      }
	    }
	     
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
		var benefitListStore=Ext.getCmp("list2").store;
	 	var saveData = new Array(); 	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
	  			saveData[j]={};
	  			saveData[j].eae046=benefitListStore.data.itemAt(i).get('eae046');
		  		saveData[j].aae058=benefitListStore.data.itemAt(i).get('aae058');
		  		saveData[j].month=benefitListStore.data.itemAt(i).get('month');
		  		saveData[j].pay=benefitListStore.data.itemAt(i).get('pay');
		  		saveData[j].enc110=benefitListStore.data.itemAt(i).get('enc110');
	  			j++;		  		
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
		
		
		
		
		
		
		
		
		
		
		
		
		odin.submit(BenefitOncePaysForm,doSuccess,null);
	}	
	
	function doSuccess(response){
  		odin.billPrint("JX01019036","","sno "+response.data,true);
  		alert("保存成功");
  		odin.reset();
  	}
    
    function doReset(){
    	odin.reset();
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

			//document.all.aae009.required="true";
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
    		
    		var aae136=document.all.aae135.value;
			getBankAcc(aae136,getBankAccSucc,getBankAccFail);
			//getBankAccountInfo(aaz001,getInfoSucc,null); 
		}
		if(aae145 == "11"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ccc").style.display="none";
			document.getElementById("ddd").style.display="none"; 
			var aae136=document.all.aae135.value;
			getBankAcc(aae136,getBankAccSucc,getBankAccFail);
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
	//根据领取人身份证查询领取人银行账号信息
	function aae136change()
	{
		var aae136=document.all.aae136.value;
		getBankAcc(aae136,getBankAccSucc,getBankAccFail);
	}
	function getBankAccSucc(response)
	{
		
		
		document.all.aae009.value=response.data.aae009;
		document.all.aae010.value=response.data.aae010;
		if(response.data.aae008!=""||response.data.aae008!=null)
		{
			odin.setSelectValue("aae008",response.data.aae008);
		}
		document.all.aae005.value=response.data.aae005;
	}
	function getBankAccFail()
	{
		alert("无相关银行账号信息！");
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
	
	function acn1Suc(response){
		var ab02Store=Ext.getCmp("grid1").store;
  		var ab02Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			ab02Data[i]=new Ext.data.Record({});			
  			ab02Data[i].data.aae022=response.data[i].aae022;
  			ab02Data[i].data.aae024=response.data[i].aae024;
			ab02Data[i].data.aae058=response.data[i].aae058;
			ab02Data[i].data.aae140=response.data[i].aae140;
            ab02Data[i].data.aaz001=response.data[i].aaz001;
            ab02Data[i].data.aab004=response.data[i].aab004;
            ab02Data[i].data.eae045=response.data[i].eae045;
            ab02Data[i].data.enc110=response.data[i].enc110;
  			ab02Data[i].data.eae046=response.data[i].eae046.substring(0,10);	
  		} 
  		ab02Store.removeAll();
  		ab02Store.add(ab02Data); 		
  		basicVerify(aac001,aac006,aac004,basicVerifySucc,basicVerifyFail);
}
	
	   function calculateSucc(response){
    	
    	var benefitListStore=Ext.getCmp("list2").store;
    	var rs=new Array(response.data.length);
    	
    	var aa=0;
  		for(i=0;i<response.data.length;i++){ 		
    		rs[i] = new Ext.data.Record(response.data[i]);  		
    		rs[i].data.aae058=response.data[i].aae058;
  			rs[i].data.eae046=response.data[i].eae046.substring(0,10);
			rs[i].data.month=response.data[i].month;
			rs[i].data.pay=response.data[i].pay;
			aa=Math.round((aa*100)+(response.data[i].pay*100))/100;
    	}
    	
    	document.all.eac046.value=aa;
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	canSave = true; 		
   
    }
	
	
		function defaultSumRender(v, params, data){
		return odin.round(v,2);
	} 
	
	
	
	
	
	
	
	
	
	 
	

