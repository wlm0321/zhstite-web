	  
	var canSave = false; 
	var aac001 = null;
	var aac006 = null; 
	var aac004 = null;  

	
	function reSetCal(){
		canSave = false;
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
		checkYLDY(aac001,checkYLDYSucc,null);
	}  
	function checkYLDYSucc(response){
		if(response.data){
			odin.alert(response.data);
		}
	}
	function basicVerifyFail(response){	
   		odin.showErrorMessage(response);
		odin.reset();
    
    }
    
    function basicVerifySucc(response){
  		//alert(response.data.aaz159);
    	document.all.aaz159.value=response.data.aaz159;   	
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
    	var eac061 = document.all.eac061.value;
		
    	calculateBenefit(aac001,eac061,calculateSucc,calculateFail);
    						
	}
	
	function calculateFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
    
//    function calculateSucc(response){
//    	//alert(1);
//    	var benefitListStore=Ext.getCmp("list2").store;
//    	var rs=new Array(response.data.length);
//  		for(i=0;i<response.data.length;i++){
//    		rs[i] = new Ext.data.Record(response.data[i]);
//    	}
//		benefitListStore.removeAll();
//  		benefitListStore.add(rs);
//  		
//    	canSave = true; 	
//    	
//    	///////2012年11月13日 16:44:23////
//    	var eac046=document.all.eac046.value;
//    	alert(eac046);
//    	//alert(eac046 && "|" && eac046/393);
//    	
//   
//    }
	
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
		
		var benefitListStore1=Ext.getCmp("grid3").store;
	 	var grid3Data = new Array(); 	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore1.data.length;i++){  
	  			grid3Data[j]={};
	  			grid3Data[j].zsnx=benefitListStore1.data.itemAt(i).get('zsnx');
		  		grid3Data[j].zsje=benefitListStore1.data.itemAt(i).get('zsje');
//		  		grid3Data[j].month=benefitListStore1.data.itemAt(i).get('month');
//		  		grid3Data[j].pay=benefitListStore1.data.itemAt(i).get('pay');
//		  		grid3Data[j].enc110=benefitListStore1.data.itemAt(i).get('enc110');
	  			j++;		  		
 		}	
 		
 		var gridJsonStr1 = Ext.util.JSON.encode(grid3Data);
        document.all.gridData.value = gridJsonStr1;
        //alert(gridJsonStr1);
		
		
		odin.submit(OldAgInsToEmpPensionForm,doSuccess,doFailllllll);
	}	
	
	function doSuccess(response){
  		//odin.billPrint("JX01019036","","sno "+response.data,true);
  		alert("保存成功");
//  		print(response.data);
		if(confirm("是否打印")){
			odin.billPrint("JX01019040","","aaz002 "+response.data,true);
		}
  		odin.reset();
  	}
  	
  	function print(aaz002){
    	//alert(aaz002);
    	var gridStore = Ext.getCmp("grid3").store;
    	var jj="";
    	
    	var aae013=document.all.aae013.value;
    	for(var i=0;i<gridStore.data.length;i++){
    		jj=jj+gridStore.data.itemAt(i).get("zsnx")+",";
    	}
    	
		if(confirm("是否打印？")){
//			odin.billPrint("JX01010123","","aaz002 "+aaz002+" jfny "+jj+" aae005 "+ document.all.aae005.value+" aae013 "+aae013,true);
			odin.billPrint("JX01010123","","aaz002 "+aaz002,true);
			
		}
    }
  	
  	function doFailllllll(){
    	alert("保存失败");
    	//odin.reset();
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
		//alert(response.data.aae009)
		odin.setSelectValue('aae008',response.data.aae008);
		document.all.aae010.value=response.data.aae010;
		document.all.aae009.value=response.data.aae009;
		document.all.aae005.value=response.data.aae005;
		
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
			aa=aa+response.data[i].pay;
    	}
    	document.all.eac046.value=Math.round(aa*100)/100;
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
    	canSave = true; 	
    	
    	//=================================================//
    	//document.all.eac046.value = 501;
    	//calculateNext(response);
    	if(document.all.eac046.value==0){
    		alert("支付总额为零!");
    	}else{
	    	var aac001 = document.all.aac001.value;
	    	var eac046 = document.all.eac046.value;
	    	var eaa022 = document.all.eaa022.value;
	    	document.all.eac046bak.value = eac046;
	    	var flag_zdbj =  document.all.flag_zdbj.checked;
	    	if (flag_zdbj){
	    		document.all.flag1.value = 1;
	    	}else{
	    		document.all.flag1.value = 0;
	    	}
	    	calculateData(aac001,eac046,eaa022,flag_zdbj,calculateDataSuccess,null);
    	}
    }
    
    function calculateDataSuccess(response){
    	//alert(123);
    	var benefitListStore=Ext.getCmp("grid3").store;
    	
    	if(response.data.length==0){
    		alert("老农保折算总额无法缴满一个月职保!请使用[农保征缴终止支付]模块!");
    		odin.reset();
    	}else{
	    	var rs=new Array(response.data.length);
	    	var aa=0;
	  		for(i=0;i<response.data.length;i++){ 		
	    		rs[i] = new Ext.data.Record(response.data[i]);  		
	    		rs[i].data.zsnx=response.data[i].myDate;
	  			rs[i].data.zsje=response.data[i].myCost;
				aa=parseFloat(aa)+parseFloat(response.data[i].myCost);
//				if(response.data[i].eaa022!=0){
//					if(aa==0){
//						aa = response.data[i].eaa022
//					}
//					if(aa>response.data[i].eaa022){
//						aa = response.data[i].eaa022;
//					}
//				}
	    	}
	    	//alert(document.all.eac046bak.value + " " + aa);
	    	document.all.eac046.value=parseFloat(document.all.eac046bak.value)-parseFloat(aa);
			benefitListStore.removeAll();
	  		benefitListStore.add(rs);
    	}
    }
    
    function calculateNext(response){
    	///////2012年11月13日 16:44:23/////////////////////////////
    	var myDate = new Date();
    	var myYY=myDate.getFullYear();
    	var myMM=myDate.getMonth();
    	if(myMM==0){
    		myYY=myYY-1;
    		myMM=12;
    	}
    	var nMonth = (myYY-2010)*12+myMM;
    	var nDate=myYY +"年"+ myMM +"月";
    	//nDate=this.getNextDate(nDate);
    	//alert(nDate);
    	var eac046=document.all.eac046.value;
    	document.all.eac046bak.value = eac046;
    	var eaa022=document.all.eaa022.value;
    	var mycn = 0; //折算基数
    	var eac046=2014;
    	var year2010=0;
    	var year2009=0;
    	var year2008=0;
    	var myNum10=0;
    	var myNum09=0;
    	var myNum08=0;
    	var YuE;
    	//计算当年折算基数,四舍五入取整
    	mycn = Math.round((eaa022/12)*0.6);  
    	//1995-2008年折算的金额
    	myNum08 = Math.round(mycn*0.28);
    	//2009年折算的金额
    	myNum09 = Math.round(mycn*0.23);
    	//2010年折算的金额
    	myNum10 = Math.round(mycn*0.22);
    	//alert(mycn + "|" + myNum08  + "|" + myNum09  + "|" + myNum10);
    	
    	if(eac046>=myNum10){
	    	year2010 = parseInt(eac046/myNum10);
	    	if (year2010>=nMonth){
	    		YuE = eac046-myNum10*nMonth;
	    		year2010 = nMonth;
	    		if (YuE>0){
	    			year2009 = parseInt(YuE/myNum09);
	    			if (year2009>=12){
	    				YuE = YuE -myNum09*12;
	    				year2009 = 12;
	    				if(YuE>0){
	    					year2008 = parseInt(YuE/myNum08);
	    					if(year2008>=12*14){
	    						YuE = YuE -myNum08*12*14;
	    						year2008 = 12*14;
	    					}else{
	    						YuE = YuE - myNum08*year2008;
	    					}
	    				}
	    			}else{
	    				YuE = YuE - myNum09*year2009;
	    			}
	    		}
	    	}else{
	    		YuE = eac046-myNum10*year2010;
	    	}
	    	var benefitListStore3=Ext.getCmp("grid3").store;
	    	var rs3=new Array(response.data.length);
	    	for(i=0;i<(year2010+year2009+year2008);i++){
	    		rs3[i] = new Ext.data.Record({});
	    		rs3[i].data.zsnx=nDate;
	    		if(i<year2010){
	    			rs3[i].data.zsje=myNum10;
	    		}else if(i<(year2010+year2009)){
	    			rs3[i].data.zsje=myNum09;
	    		}else{
	    			rs3[i].data.zsje=myNum08;
	    		}
	    		nDate=this.getNextDate(nDate);
	    	}
	    	
	    	benefitListStore3.removeAll();
	   		benefitListStore3.add(rs3);
	   		//alert(YuE + "|" + year2010 + "|" + year2009 + "|" + year2008);
	   		document.all.eac046.value=YuE;
    	}else{
    		YuE = eac046;
    		alert("老农保折算总额无法缴满一个月职保!请使用[农保征缴终止支付]模块!");
    		odin.reset();
    	}
   		//alert(e);
    }
    
    function getNextDate(pattern){
    	var ndate="";
    	var yy=pattern.substr(0,4);
    	var mm=pattern.substr(5,2);
    	var ny='1990';
    	var nm='1';
    	if(mm=="01"){
    		ny=(yy-1);
    		nm="12";
    	}else{
    		ny=yy;
    		nm=Number(mm)-1;
    		if(nm<10){
    			nm='0'+nm;
    		}
    	}
    	ndate=ny + "年" + nm + "月";
    	return(ndate);
    }
	
	function defaultSumRender(v, params, data){
		return odin.round(v,2);
	} 
	

