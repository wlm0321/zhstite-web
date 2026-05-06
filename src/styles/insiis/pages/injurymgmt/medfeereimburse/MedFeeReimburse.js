	  
	var canSave = false;
	var selectRow = null; 
	var canCount = true;
	var rowNum = null;
	var rowTemp = null;
  
    /**
	 * 搜索条选择的时候调用的方法
	 */
	function doSelect(record,regdata){
		//人员ID
		document.all.aac001.value = record.aac001;
		//人员证件编码 
		document.all.aae135.value = record.aae135;
		//人员姓名
		document.all.aac003.value = record.aac003;
		//工伤发生时间
		document.all.alc020s.value = odin.Ajax.formatDate(regdata.alc020);
		//伤害部位
		document.all.alc022.vaule = regdata.alc022;
		var alc020 = odin.Ajax.formatDate(regdata.alc020);
    	var alc020s = alc020.replace("-","");
		document.all.alc020.value = alc020s.replace("-","");
		//工伤时所在单位
		document.all.aaz001.value = regdata.aaz001;
		//工伤认定ID
		document.all.aaz127.value = regdata.aaz127;
		
		
		document.all.alc019.value = regdata.alc019s;
		document.all.alc020.value = regdata.alc020s;
		document.all.elc054.value = regdata.elc054;
		var alc019=document.all.alc019.value;
		var alc020=document.all.alc020.value;
		compare(alc019,alc020,compareSucc,compareFail);
		
		
		
	}
	
	
	
	function compareSucc(response){
		var day = response.data;
		 var aac001 = document.all.aac001.value;
		 var aaz001 = document.all.aaz001.value;	
		if(day<=30){
		  
		//检验某人在某单位的某险种是否有欠费信息
		checkArrearage(aac001,aaz001,checkArrearageSucc,null);
		}else{
			odin.alert("时间超出30天，报销由单位支付");
			//检验某人在某单位的某险种是否有欠费信息
			checkArrearage(aac001,aaz001,checkArrearageSucc,null);
		}
		
	}
	function others(){
		odin.reset();
	}
	function compareFail(){
		odin.showErrorMessage(response);
		odin.reset();
	}
	/**
	 * 检验是否欠费成功时调用的方法。
	 */
	function checkArrearageSucc(response){
		if(response.data.length>0){
			var rs=window.showModalDialog(contextPath+"/pages/common/OweConfirm.jsp",response.data,"help:no;status:no;dialogWidth:35;dialogHeight:25");
			if(rs){
				if(!confirm("该人员存在欠费记录！"+"\n"+"继续操作点 “确定”")){
	      			odin.reset();
	      			return;
	    		}			
			}else{
				odin.reset();
				return;
			}
		}
		var aac001 = document.all.aac001.value;
		var alc020 = document.all.alc020s.value;
		var aaz001 = document.all.aaz001.value; 
		//检查之前12个月是否连续缴费
		checkCollectIsSequential(aac001,aaz001,alc020,checkCollectIsSequentialSucc,null);
		
	}	

/*	
	function loadInjuryTimeFlagSucc(response){
		if(response.data){	
			var aac001 = document.all.aac001.value;
			var alc020 = document.all.alc020s.value;
			var aaz001 = document.all.aaz001.value; 
			
			//检查之前12个月是否连续缴费
			checkCollectIsSequential(aac001,aaz001,alc020,checkCollectIsSequentialSucc,null);
		}else{
			alert("您没有这项权限！请联系管理员授权！");
			odin.reset();
		}
	}
*/	
	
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
		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","21");
		aae145Change();
		//与参保人关系默认为:本人
		odin.setSelectValue("eae021","01");
		eae021Change();
		var aaz001 = document.all.aaz001.value;
		var aae135 = document.all.aae135.value;
		//根据组织ID检索到单位编码
  		loadCompanyInfo(aaz001,aae135,loadCompanyInfoSuccfun,loadCompanyInfoFail);
	}
	
	
	function loadCompanyInfoSuccfun(response){
		document.all.aab001.value=response.data.aab001;
		document.all.aae044s.value=response.data.aae044;
		if(response.data.biaoji=='1'){
			odin.setSelectValue("elc076S","1");
		}else{
			odin.setSelectValue("elc076S","0");
		}
		odin.setSelectValue("elc073","0");	
	}
	
	function loadCompanyInfoFail(response){
   		odin.showErrorMessage(response);
		odin.reset();
    }
	
	 /**
	  * 当费用发生变化时调用的计算方法
	  */
	function doCount(){
		canCount = true;
//		if(document.all.elc301.value!=null && document.all.elc301.value!=""){
//			getBuzuBz("ELC301",document.all.elc301.value,document.all.aae031.value,getElc301Succ,null);
//		}
//		if(document.all.elc302.value!=null && document.all.elc302.value!=""){
//			getBuzuBz("ELC302",document.all.elc302.value,document.all.aae031.value,getElc302Succ,null);
//		}	
		var aac001 = document.all.aac001.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	var elc020s = 0;//门诊药品费用
    	var elc021s = 0;//门诊诊疗费用
    	var alc178s = 0;//门诊器具费用
    	var elc059s = 0;//门诊费用总额
    	var elc005s = 0;//门诊剔除费用
    	
    	var elc056s = 0;//住院药品费用
    	var elc057s = 0;//住院诊疗费用
    	var elc058s = 0;//住院器具费用
    	var elc060s = 0;//住院费用总额
    	var elc006s = 0;//住院剔除费用
    	
    	var elc004s = 0;//医疗费用总额
    	var elc007s = 0;//实际报销费用
    	if(document.all.elc075.value==null||document.all.elc075.value==''){
    		document.all.elc075.value=0;
    	}
    	if(document.all.elc076.value==null||document.all.elc076.value==''){
    		document.all.elc076.value=0;
    	}
    	var benefitListStore = Ext.getCmp("grid1").store;
    	var benefitListStore2 = Ext.getCmp("grid2").store;
    	var benefitListStore3 = Ext.getCmp("grid3").store;
    	var listData=new Array();
    	var i=0;
		var j=0; 
		for(i=0;i<benefitListStore.data.length;i++){  
    		var ake001 = benefitListStore.data.itemAt(i).get('ake001');
    		if(ake001 != null && ake001 != ""){
    			var aae019 = benefitListStore.data.itemAt(i).get('aae019');
    			var akc228 = benefitListStore.data.itemAt(i).get('akc228');
    			if(aae019==null || aae019=="" || aae019==0){
    				canCount = false;
    			}
    		    //elc004s = elc004s + aae019;
    		   // elc005s = elc005s + akc228;
	  			listData[j]=new Ext.data.Record({});
	  			listData[j].data.check=benefitListStore.data.itemAt(i).get('check');
				listData[j].data.aka020=benefitListStore.data.itemAt(i).get('aka020');
				listData[j].data.ake001=benefitListStore.data.itemAt(i).get('ake001');
				listData[j].data.aka063=benefitListStore.data.itemAt(i).get('aka063');
				listData[j].data.aka074=benefitListStore.data.itemAt(i).get('aka074');
				listData[j].data.aka070=benefitListStore.data.itemAt(i).get('aka070');
				listData[j].data.aka052=benefitListStore.data.itemAt(i).get('aka052');
				listData[j].data.aka068=benefitListStore.data.itemAt(i).get('aka068');
				listData[j].data.akc226=benefitListStore.data.itemAt(i).get('akc226');
				listData[j].data.aae019=benefitListStore.data.itemAt(i).get('aae019');
				listData[j].data.aka069=benefitListStore.data.itemAt(i).get('aka069');
				listData[j].data.aae013=benefitListStore.data.itemAt(i).get('aae013');
				listData[j].data.eke023=benefitListStore.data.itemAt(i).get('eke023');
				listData[j].data.eke024=benefitListStore.data.itemAt(i).get('eke024');
				listData[j].data.aaz231=benefitListStore.data.itemAt(i).get('aaz231');
				listData[j].data.aka063=benefitListStore.data.itemAt(i).get('aka063');
				listData[j].data.aka065=benefitListStore.data.itemAt(i).get('aka065');
				listData[j].data.ake003=benefitListStore.data.itemAt(i).get('ake003');
				listData[j].data.eke010=benefitListStore.data.itemAt(i).get('eke010');
				listData[j].data.djxe=benefitListStore.data.itemAt(i).get('djxe');
				listData[j].data.ake007=benefitListStore.data.itemAt(i).get('ake007');
				listData[j].data.akc228=benefitListStore.data.itemAt(i).get('akc228');
				listData[j].data.akc268=benefitListStore.data.itemAt(i).get('akc268');
		  		listData[j].data.eke022=benefitListStore.data.itemAt(i).get('eke022');
		  		listData[j].data.费用分组=benefitListStore.data.itemAt(i).get('费用分组');
		  		if(benefitListStore.data.itemAt(i).get('ake003')==1){
		  			elc020s=parseFloat(elc020s)+parseFloat(aae019)-parseFloat(akc228);
		  		}else{
		  			if(benefitListStore.data.itemAt(i).get('aka063')==400){
		  				alc178s=parseFloat(alc178s)+parseFloat(aae019)-parseFloat(akc228);
		  			}else{
		  				elc021s=parseFloat(elc021s)+parseFloat(aae019)-parseFloat(akc228);
		  			}
		  		}
		  		elc005s = parseFloat(elc005s) + parseFloat(akc228);
		  		j++;		
		  	}	
		}
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 
	    document.all.elc020.value = Math.round(parseFloat(elc020s)*100)/100;
	    document.all.elc021.value = Math.round(parseFloat(elc021s)*100)/100;
	    document.all.alc178.value = Math.round(parseFloat(alc178s)*100)/100;
	    //document.all.elc004.value = Math.round(parseFloat(elc004s)*100)/100;
	    document.all.elc005.value = Math.round(parseFloat(elc005s)*100)/100;
	    //document.all.elc007.value = Math.round(parseFloat(elc004s-elc005s)*100)/100;
	      var listData2=new Array();
	    var k=0;
		var f=0; 
	    for(k=0;k<benefitListStore2.data.length;k++){  
    		var ake001 = benefitListStore2.data.itemAt(k).get('ake001');
    		if(ake001 != null && ake001 != ""){
    			var aae019 = benefitListStore2.data.itemAt(k).get('aae019');
    			var akc228 = benefitListStore2.data.itemAt(k).get('akc228');
    			if(aae019==null || aae019=="" || aae019==0){
    				canCount = false;
    			}
    		    //elc004s = elc004s + aae019;
    		   // elc005s = elc005s + akc228;
	  			listData2[f]=new Ext.data.Record({});
	  			listData2[f].data.check =benefitListStore2.data.itemAt(k).get('check');
				listData2[f].data.aka020=benefitListStore2.data.itemAt(k).get('aka020');
				listData2[f].data.ake001=benefitListStore2.data.itemAt(k).get('ake001');
				listData2[f].data.aka063=benefitListStore2.data.itemAt(k).get('aka063');
				listData2[f].data.aka074=benefitListStore2.data.itemAt(k).get('aka074');
				listData2[f].data.aka070=benefitListStore2.data.itemAt(k).get('aka070');
				listData2[f].data.aka052=benefitListStore2.data.itemAt(k).get('aka052');
				listData2[f].data.aka068=benefitListStore2.data.itemAt(k).get('aka068');
				listData2[f].data.akc226=benefitListStore2.data.itemAt(k).get('akc226');
				listData2[f].data.aae019=benefitListStore2.data.itemAt(k).get('aae019');
				listData2[f].data.aka069=benefitListStore2.data.itemAt(k).get('aka069');
				listData2[f].data.aae013=benefitListStore2.data.itemAt(k).get('aae013');
				listData2[f].data.eke023=benefitListStore2.data.itemAt(k).get('eke023');
				listData2[f].data.eke024=benefitListStore2.data.itemAt(k).get('eke024');
				listData2[f].data.aaz231=benefitListStore2.data.itemAt(k).get('aaz231');
				listData2[f].data.aka063=benefitListStore2.data.itemAt(k).get('aka063');
				listData2[f].data.aka065=benefitListStore2.data.itemAt(k).get('aka065');
				listData2[f].data.ake003=benefitListStore2.data.itemAt(k).get('ake003');
				listData2[f].data.eke010=benefitListStore2.data.itemAt(k).get('eke010');
				listData2[f].data.djxe  =benefitListStore2.data.itemAt(k).get('djxe');
				listData2[f].data.ake007=benefitListStore2.data.itemAt(k).get('ake007');
				listData2[f].data.akc228=benefitListStore2.data.itemAt(k).get('akc228');
				listData2[f].data.akc268=benefitListStore2.data.itemAt(k).get('akc268');
		  		listData2[f].data.eke022=benefitListStore2.data.itemAt(k).get('eke022');
		  		listData2[f].data.费用分组=benefitListStore2.data.itemAt(k).get('费用分组');
		  		if(benefitListStore2.data.itemAt(k).get('ake003')==1){
		  			elc056s=parseFloat(elc056s+aae019-akc228);
		  		}else{
		  			if(benefitListStore2.data.itemAt(k).get('aka063')==400){
		  				elc058s=parseFloat(elc058s)+parseFloat(aae019)-parseFloat(akc228);
		  			}else{
		  				elc057s=parseFloat(elc057s)+parseFloat(aae019)-parseFloat(akc228);
		  			}
		  		}
		  		//elc004s=elc004s+aae019;
		  		elc006s = elc006s + akc228;
		  		f++;		
		  	}	
		}
		benefitListStore2.removeAll();
	    benefitListStore2.add(listData2);
	    
	    var m=0;
		var elc090 = 0;
		var elc094 = 0;
		//alert(elc090);
	    for(m=0;m<benefitListStore3.data.length;m++){  
    		var elc300 = benefitListStore3.data.itemAt(m).get('elc300');
    		if(elc300 == '21' || elc300 == '22' || elc300 == '23'){		
		  		elc090 = elc090 + benefitListStore3.data.itemAt(m).get('aae019');		
		  	}else if(elc300 == '24' || elc300 == '25' || elc300 == '26' || elc300 == '27'){		
		  		elc094 = elc094 + benefitListStore3.data.itemAt(m).get('aae019');		
		  	}
		}
		document.all.elc090.value = elc090;
		document.all.elc094.value = elc094;
	    //alert(elc090);
	    if(document.all.elc095.value==null || document.all.elc095.value==""){
	    	document.all.elc095.value="0";
	    }
	    
	    elc059s=parseFloat(elc020s)+parseFloat(elc021s)+parseFloat(alc178s);
	    elc060s=parseFloat(elc056s)+parseFloat(elc057s)+parseFloat(elc058s);
	    elc004s=parseFloat(elc059s)+parseFloat(elc005s)+parseFloat(elc060s)+parseFloat(elc006s);
	    var elc075 = document.all.elc075.value;
	    var elc076 = document.all.elc076.value;
	     document.all.elc059.value = Math.round((parseFloat(elc059s)+parseFloat(elc075))*100)/100; //门诊费用总额
	    document.all.elc060.value = Math.round((parseFloat(elc060s)+parseFloat(elc076))*100)/100;  //住院费用总额
	    document.all.elc056.value = Math.round(parseFloat(elc056s)*100)/100;
	    document.all.elc057.value = Math.round(parseFloat(elc057s)*100)/100;
	    document.all.elc058.value = Math.round(parseFloat(elc058s)*100)/100;
	    document.all.elc004.value = Math.round((parseFloat(elc004s)+parseFloat(elc075)+parseFloat(elc076))*100)/100; //医疗费用总额
	    document.all.elc006.value = Math.round(parseFloat(elc006s)*100)/100;
	    document.all.elc007.value = Math.round((parseFloat(elc059s)+parseFloat(elc060s)+parseFloat(elc075)+parseFloat(elc076))*100)/100; //实际报销费用
	    if(!canCount){
	    	alert("费用明细中存在金额为0的项目！");
	    	canSave=false;
	    	return;
	    }
	   
//	    document.all.elc090.value = document.all.elc055.value * document.all.elc096.value;
//	    document.all.elc094.value = document.all.elc093.value * document.all.elc097.value;
//	    if(document.all.elc095.value == null || document.all.elc095.value == ""){
//	    	document.all.elc095.value = 0;
//	    }
	    document.all.elc007.value = Math.round((parseFloat(document.all.elc090.value) + parseFloat(document.all.elc094.value) 
	         + parseFloat(document.all.elc095.value) + parseFloat(document.all.elc007.value) )*100)/100
		canSave=true;
	}
	
	/**
	 * 做保存的JS调用，保存数据的方法调用
	 */
	function save(){
		var aac001 = document.all.aac001.value;
		var aka130 = document.all.aka130.value;
		var elc059 = document.all.elc059.value;
		var aka130s = document.all.aka130s.value;
		if(aac001 == null || aac001 == ""){
    		alert("必须先选定人员！");
    		return;
    	}
    	if((aka130 == null || aka130 == "")&&(aka130s == null || aka130s == "")){
    		alert("选定报销类型");
    		return;
    	}
    	
    	if((aka130 == null || aka130 == "") &&  elc059 != "0" ){
    		alert("门诊费用总额不为零，请选择门诊报销类型！");
    		return;
    	}
    	
    	if(!canSave){
			alert("请先点击[计算]按钮计算费用！");
			return;
		}
		if(!confirm("是否保存?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }	
    		odin.getGridJsonData("grid1");
    		odin.getGridJsonData("grid2");
    		odin.getGridJsonData("grid3");
		    odin.submit(medFeeReimburseForm,doSuccess,null); 
		
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(response){
  		odin.alert("保存成功",other);
  		var aaz002 = response.data;
		var aae145 = document.all.aae145.value;
		var aae010 = document.all.aae010.value;
		var aae009 = document.all.aae009.value;
		var eaz049 = document.all.eaz049.value;
/*		
		if(aae145 == "0"){	//社保直接发放
			if(aae010==null || aae010=="" || aae009==null || aae009=="" || eaz049==null || eaz049==""){
				if(confirm("是否打印社保基金一次性支付单？")){
  					odin.billPrint("YW02010004","","YWRZID "+aaz002,true);
  				}
			}else{
  				if(confirm("是否打印工伤一次性支付单？")){
  					odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
  				}
			}	
		} 
*/
		if(aae145 == "0"){	//社保直接发放
  			if(confirm("是否打印工伤一次性支付单？")){
  				odin.billPrint("YW02010003","","YWRZID "+aaz002,true);
			}	
		} 	
  	}
    
    function other(){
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
			var aaz001 = document.all.aaz001.value;
			if(aaz001 == null || aaz001 == ""){
    			return;
    		}
			getBankAccountInfo(aaz001,getInfoSucc,null); 
			if(document.all.aka130.value == "43"){
				getPersonAccount(document.all.aac001.value,getPersonAccountSucc,null);
			}
			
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
	
	function getPersonAccountSucc(response){
		
		odin.setSelectValue("aae008",response.data.aae008);
		document.all.aae009.value = response.data.aae009;
		document.all.aae010.value = response.data.aae010;
		document.all.eaz049.value = document.all.aae008_combo.value;
	}
	
	function getInfoSucc(response){
		document.all.aae010.value = response.data.aae010;
		document.all.aae009.value = response.data.aae009;
		document.all.eaz049.value = response.data.eaz049;
		aae010Change();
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
	
	
	function getMedById(record,index){
		var aaz231 = record.data.aaz231;
		if(aaz231 == null || aaz231 == ""){
    		return;
    	}
    	//根据拼音简码获取药品信息
		getMedicineById(aaz231,doGetSucc,doGetFail);
	}
	
	function doGetSucc(response){
		var row = rowNum;
		var benefitListStore=Ext.getCmp("list").store;
		benefitListStore.data.itemAt(row).set("aka063",response.data.aka063);
		benefitListStore.data.itemAt(row).set("aka065",response.data.aka065);
		benefitListStore.data.itemAt(row).set("aaz231",response.data.aaz231);
		benefitListStore.data.itemAt(row).set("ake003",response.data.ake003);
		
	}
	
	function doGetFail(response){
		odin.showErrorMessage(response);
	}
	
	function doDelete(){
		
		if(selectRow == null){
			alert("请先选择要删除的行！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list").store;
		var listData=new Array();
		
		var i=0;
		var j=0;   
 		for(i=0;i<benefitListStore.data.length;i++){  
	  		if(i != selectRow){
	  			listData[j]=new Ext.data.Record({});
		  		listData[i].data.check=false;
				listData[j].data.aka020=benefitListStore.data.itemAt(i).get('aka020');
				listData[j].data.ake001=benefitListStore.data.itemAt(i).get('ake001');
				listData[j].data.aka063=benefitListStore.data.itemAt(i).get('aka063');
				listData[j].data.aka074=benefitListStore.data.itemAt(i).get('aka074');
				listData[j].data.aka070=benefitListStore.data.itemAt(i).get('aka070');
				listData[j].data.aka052=benefitListStore.data.itemAt(i).get('aka052');
				listData[j].data.aka068=benefitListStore.data.itemAt(i).get('aka068');
				listData[j].data.akc226=benefitListStore.data.itemAt(i).get('akc226');
				listData[j].data.aae019=benefitListStore.data.itemAt(i).get('aae019');
				listData[j].data.aka069=benefitListStore.data.itemAt(i).get('aka069');
				listData[j].data.akc228=benefitListStore.data.itemAt(i).get('akc228');
				listData[j].data.aae013=benefitListStore.data.itemAt(i).get('aae013');
				listData[j].data.eke023=benefitListStore.data.itemAt(i).get('eke023');
				listData[j].data.eke024=benefitListStore.data.itemAt(i).get('eke024');
				listData[j].data.aaz231=benefitListStore.data.itemAt(i).get('aaz231');
				listData[j].data.aka063=benefitListStore.data.itemAt(i).get('aka063');
				listData[j].data.aka065=benefitListStore.data.itemAt(i).get('aka065');
				listData[j].data.ake003=benefitListStore.data.itemAt(i).get('ake003');
				listData[j].data.eke010=benefitListStore.data.itemAt(i).get('eke010');
				listData[j].data.djxe=benefitListStore.data.itemAt(i).get('djxe');
				listData[j].data.ake007=benefitListStore.data.itemAt(i).get('ake007');
				listData[j].data.akc228=benefitListStore.data.itemAt(i).get('akc228');
				listData[j].data.akc268=benefitListStore.data.itemAt(i).get('akc268');
		  		listData[j].data.eke022=benefitListStore.data.itemAt(i).get('eke022');
		  		listData[j].data.费用分组=benefitListStore.data.itemAt(i).get('费用分组');
		  		j++;		
		  	}	
		}
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 
	    selectRow = null;
	    canSave=false; 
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
	
	
	function expExcelData(){
		expExcel("list");
	} 
	
	function aae010Change(){
		var aae010 = document.all.aae010.value;
		var eaz049 = document.all.eaz049.value;
		var aae009 = document.all.aae009.value;
	}

	function openHospitalInfoCommonQuery1(){
  	    var aac001=document.all.aac001.value;
  	    var aka130=document.all.aka130.value;
  	    var aae031=document.all.aae031.value;
		var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?a="+aac001+"&b="+aka130+"",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");		
		if(rs){
			document.all.akb020.value=rs.aae044;
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("sakb020",rs.aae044);
		}	
	}
	function getInfo(record,index){
		document.all.jbbm.value=record.get('key');
		document.all.aka120.value=record.get('value'); 
		alert("伤害部位"+document.all.alc022.vaule+"请确认疾病名称");
	}
	
	function getInfo1(record,index){
		document.all.aaz107.value=record.get('key');
		document.all.akb020.value=record.get('value');  
	}
	//门诊点增加时触发事件
	function click(){
  	    if(document.all.aka130.value==""){
	  	      odin.alert("门诊报销类型不能为空");
	  	      return false;   
	  	   }
	  	if(document.all.aae030.value==""){
	  	       odin.alert("开始时间不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aae031.value==""){
	  	       odin.alert("结束时间不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aka120.value==""){
	  	       odin.alert("疾病名称不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.akb020.value==""){
	  	       odin.alert("医疗机构不能为空");
	  	       return false;   
	  	    }
	  	    
	   var aka130=document.all.aka130.value;
	   var aac001=document.all.aac001.value;
	   var aaz107=document.all.aaz107.value;
	   var eae020=document.all.eae020.value;
	   var date1 = document.all.aae030.value;
	   var yy = date1.toString().substr(0,4);
	   var mm= date1.toString().substr(5,2);
	   var dd= date1.toString().substr(8,2);
	   var aae030=yy+mm+dd;
	   var date2 = document.all.aae031.value;
	   var yy = date1.toString().substr(0,4);
	   var mm= date1.toString().substr(5,2);
	   var dd= date1.toString().substr(8,2);
	   var aae031=yy+mm+dd;
	   var eke009=document.all.eke009.value;
	   var qemDTO = {};
	   qemDTO.aka130=aka130;
	   qemDTO.aac001=aac001;
	   qemDTO.eae020=eae020;
	   qemDTO.aae030=aae030;
	   qemDTO.aaz107=aaz107;
	   qemDTO.aae031=aae031;
	   qemDTO.eke009=eke009;
	   if(eke009.lastIndexOf(0)==',') {
	   
	  }else{
	   	qemDTO.eke009=qemDTO.eke009+',';
	   
	   }
	   
	   if(aac001!=""){ 
	     	//检测就诊时间是否处于住院状态
			checkMedReiReg1(qemDTO,checkMedReiReg1Success,null); 
		}
	}
	
	function checkMedReiReg1Success(response){
		if(response.data.flag=='-1'){
			odin.alert("此人就诊时间内处于住院状态，不允许报销");
			return false;
		}
			if(response.data.flag1=='1'){
			if(!confirm("该人员已存在相应报销记录！"+"\n"+"继续报销点 “确定”")){
	      		return;	  
	    	}
		}
		if(response.data.flag2=='-1'||response.data.flag3=='-1'){
			if(!confirm("此人在该住院时间段内存在重复住院！"+"\n"+"继续报销点 “确定”")){
	      		return;	  
	    	}
		}
		if(response.data.flag4=='1'){
			if(!confirm("本次住院存在个案稽查未通过记录！"+"\n"+"继续报销点 “确定”")){
	      		odin.reset();  
	    	}
		}
		var aae031=document.all.aae031.value;
  		var date1 = aae031;
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(5,2);
		var dd= date1.toString().substr(8,2);
		var sysdate=yy+mm+dd;
		odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aka069:'',akc228:'',akc268:'',aka070:'',eke022:'',eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',费用分组:0});
	}
	
	//门诊药品目录
	function getMedicineById1(record,index){
//		 if(document.all.aka130.value==""){
//	  	      odin.alert("报销类型不能为空");
//	  	      return false;   
//	  	   }
//	  	if(document.all.aae030.value==""){
//	  	       odin.alert("开始时间不能为空");
//	  	       return false;   
//	  	    }
//	  	if(document.all.aae031.value==""){
//	  	       odin.alert("结束时间不能为空");
//	  	       return false;   
//	  	    }
//	  	if(document.all.aka120.value==""){
//	  	       odin.alert("疾病名称不能为空");
//	  	       return false;   
//	  	    }
//	  	if(document.all.akb020.value==""){
//	  	       odin.alert("医疗机构不能为空");
//	  	       return false;   
//	  	    }
  		var aac001=document.all.aac001.value;
  		var akc021=document.all.akc021.value;
  		var eae020=document.all.eae020.value;
  		var aka130=document.all.aka130.value;
  		var aae031=document.all.aae031.value;
  		var aaz107=document.all.aaz107.value;
  		var aae030=document.all.aae030.value;
  		var jbbm=document.all.jbbm.value;
  		var ake002;
    	ake002=record.data.ake002;
    	document.all.ake002.value=ake002;
    	var aaz231;
    	aaz231=record.data.aaz231;
    	document.all.aaz231.value=aaz231;
  		var eiDTO = {};
  		eiDTO.jbbm=document.all.jbbm.value;
  		eiDTO.aac001=document.all.aac001.value;
  		eiDTO.akc021=document.all.akc021.value;
  		eiDTO.eae020=document.all.eae020.value;
  		eiDTO.aka130=document.all.aka130.value;
  		eiDTO.aaz107=document.all.aaz107.value;
  		eiDTO.aae031=document.all.aae031.value;
  		eiDTO.aae030=document.all.aae030.value;
  		eiDTO.ake001=record.data.ake001;
  		//根据拼音简码获取药品信息
  		getMedicineById(eiDTO,getMedicineByIdSuccess,'');
  	}
  	
  	function getMedicineByIdSuccess(response){
     	var kc24ListStore=Ext.getCmp("grid1").store.data;
     	var kc24ListData=response.data;
     	var ake004=response.data.ake004;
     	var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
     	rowItem.beginEdit();
     	rowItem.set('aka020',document.all.ake002.value);
     	rowItem.set('ake001',response.data.ake001);
  		rowItem.set('aka074',response.data.aka074);
  		rowItem.set('aka052',response.data.aka052);
  		rowItem.set('aka068',response.data.aka068);
  		rowItem.set('aka069',response.data.aka069);
	  	rowItem.set('aaz231',response.data.aaz231);
	  	rowItem.set('djxe',response.data.djxe);
	  	rowItem.set('eke010',response.data.eke010);
	  	rowItem.set('aka063',response.data.aka063);
	  	rowItem.set('aka065',response.data.aka065);	
	  	rowItem.set('ake003',response.data.ake003);
	  	rowItem.set('aka070',response.data.aka070);
	  	rowItem.set('aae019',0);
	  	rowItem.set('eke023',0);
  		rowItem.set('eke024',0);
  		rowItem.set('费用分组',0);
       	rowItem.set('aka069',response.data.aka069);
  		rowItem.endEdit();
  	}
  	
  	//门诊点击删除时触发的事件
  	function click1(){
		var store = Ext.getCmp('grid1').store;
		var grid1Data=new Array();
 		grid1Data_old=new Array();
		var i=0;
		var k=0;	
 		while(i<store.data.length){ 
	    if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
	  		grid1Data[i]=new Ext.data.Record({});
		  	grid1Data[i].data.check=false;
		  	grid1Data[i].data.aka020=store.data.itemAt(i).get('aka020');
  			grid1Data[i].data.aka074=store.data.itemAt(i).get('aka074');
  			grid1Data[i].data.aka052=store.data.itemAt(i).get('aka052');
  			grid1Data[i].data.aka068=store.data.itemAt(i).get('aka068');
  			grid1Data[i].data.akc226=store.data.itemAt(i).get('akc226');
  			grid1Data[i].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid1Data[i].data.djxe=store.data.itemAt(i).get('djxe');
  			grid1Data[i].data.aka069=store.data.itemAt(i).get('aka069');
  			grid1Data[i].data.akc228=store.data.itemAt(i).get('akc228');
  			grid1Data[i].data.eke010=store.data.itemAt(i).get('eke010');
  			grid1Data[i].data.aka070=store.data.itemAt(i).get('aka070');
  			grid1Data[i].data.eke022=store.data.itemAt(i).get('eke022');
  			grid1Data[i].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid1Data[i].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid1Data[i].data.aka063=store.data.itemAt(i).get('aka063');
  			grid1Data[i].data.aka065=store.data.itemAt(i).get('aka065');
  			grid1Data[i].data.ake003=store.data.itemAt(i).get('ake003');
  			grid1Data[i].data.ake007=store.data.itemAt(i).get('ake007');
  			grid1Data[i].data.ake001=store.data.itemAt(i).get('ake001');
  			grid1Data[i].data.aae013=store.data.itemAt(i).get('aae013');
			grid1Data[i].data.费用分组=store.data.itemAt(i).get('费用分组');	   
		  			i++;		
  	}
  	 else if(store.data.itemAt(i).get('check')!=null){
  			grid1Data_old[k]=new Ext.data.Record({});
		  	grid1Data_old[k].data.check=true;
		  	grid1Data_old[k].data.aka020=store.data.itemAt(i).get('aka020');
  			grid1Data_old[k].data.aka074=store.data.itemAt(i).get('aka074');
  			grid1Data_old[k].data.aka052=store.data.itemAt(i).get('aka052');
  			grid1Data_old[k].data.aka068=store.data.itemAt(i).get('aka068');
  			grid1Data_old[k].data.akc226=store.data.itemAt(i).get('akc226');
  			grid1Data_old[k].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid1Data_old[k].data.djxe=store.data.itemAt(i).get('djxe');
  			grid1Data_old[k].data.aka069=store.data.itemAt(i).get('aka069');
  			grid1Data_old[k].data.akc228=store.data.itemAt(i).get('akc228');
  			grid1Data_old[k].data.eke010=store.data.itemAt(i).get('eke010');
  			grid1Data_old[k].data.aka070=store.data.itemAt(i).get('aka070');
  			grid1Data_old[k].data.eke022=store.data.itemAt(i).get('eke022');
  			grid1Data_old[k].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid1Data_old[k].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid1Data_old[k].data.aka063=store.data.itemAt(i).get('aka063');
  			grid1Data_old[k].data.aka065=store.data.itemAt(i).get('aka065');
  			grid1Data_old[k].data.ake003=store.data.itemAt(i).get('ake003');
  			grid1Data_old[k].data.ake007=store.data.itemAt(i).get('ake007');
  	//嘉兴新加
  		grid1Data_old[k].data.ake001=store.data.itemAt(i).get('ake001');
  		grid1Data_old[k].data.aae013=store.data.itemAt(i).get('aae013');
			  		grid1Data_old[k].data.费用分组=store.data.itemAt(i).get('费用分组');	   
 			        store.remove(store.data.itemAt(i));		        
  			        k++;
  			    } 		       
 		  }   
 		  store.removeAll();
	  	  store.add(grid1Data); 
		}
		
		//住院点增加时触发事件
	function click3(){
  	    if(document.all.aka130s.value==""){
	  	      odin.alert("住院报销类型不能为空");
	  	      return false;   
	  	   }
	  	if(document.all.aae030.value==""){
	  	       odin.alert("开始时间不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aae031.value==""){
	  	       odin.alert("结束时间不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.aka120.value==""){
	  	       odin.alert("疾病名称不能为空");
	  	       return false;   
	  	    }
	  	if(document.all.akb020.value==""){
	  	       odin.alert("医疗机构不能为空");
	  	       return false;   
	  	    }
	  	    
	   var aka130=document.all.aka130.value;
	   var aac001=document.all.aac001.value;
	   var aaz107=document.all.aaz107.value;
	   var eae020=document.all.eae020.value;
	   var date1 = document.all.aae030.value;
	   var yy = date1.toString().substr(0,4);
	   var mm= date1.toString().substr(5,2);
	   var dd= date1.toString().substr(8,2);
	   var aae030=yy+mm+dd;
	   var date2 = document.all.aae031.value;
	   var yy = date1.toString().substr(0,4);
	   var mm= date1.toString().substr(5,2);
	   var dd= date1.toString().substr(8,2);
	   var aae031=yy+mm+dd;
	   var eke009=document.all.eke009.value;
	   var qemDTO = {};
	   qemDTO.aka130=aka130;
	   qemDTO.aac001=aac001;
	   qemDTO.eae020=eae020;
	   qemDTO.aae030=aae030;
	   qemDTO.aaz107=aaz107;
	   qemDTO.aae031=aae031;
	   qemDTO.eke009=eke009;
	   if(eke009.lastIndexOf(0)==',') {
	   
	  }else{
	   	qemDTO.eke009=qemDTO.eke009+',';
	   }
	    
	   if(aac001!=""){ 
	     	//检测就诊时间是否处于住院状态
			checkMedReiReg1(qemDTO,checkMedReiReg2Success,null);
		}
	}
	
	function checkMedReiReg2Success(response){
		if(response.data.flag=='-1'){
			odin.alert("此人就诊时间内处于住院状态，不允许报销");
			return false;
		}
			if(response.data.flag1=='1'){
			if(!confirm("该人员已存在相应报销记录！"+"\n"+"继续报销点 “确定”")){
	      		return;	  
	    	}
		}
		if(response.data.flag2=='-1'||response.data.flag3=='-1'){
			if(!confirm("此人在该住院时间段内存在重复住院！"+"\n"+"继续报销点 “确定”")){
	      		return;	  
	    	}
		}
		if(response.data.flag4=='1'){
			if(!confirm("本次住院存在个案稽查未通过记录！"+"\n"+"继续报销点 “确定”")){
	      		odin.reset();  
	    	}
		}
		var aae031=document.all.aae031.value;
  		var date1 = aae031;
		var yy = date1.toString().substr(0,4);
		var mm= date1.toString().substr(5,2);
		var dd= date1.toString().substr(8,2);
		var sysdate=yy+mm+dd;
		odin.addGridRowData('grid2',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aka069:'',akc228:'',akc268:'',aka070:'',eke022:'',eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',费用分组:0});
	}
	
	//住院药品明细
	//药品目录
	function getMedicineById2(record,index){
//		 if(document.all.aka130.value==""){
//	  	      odin.alert("报销类型不能为空");
//	  	      return false;   
//	  	   }
//	  	if(document.all.aae030.value==""){
//	  	       odin.alert("开始时间不能为空");
//	  	       return false;   
//	  	    }
//	  	if(document.all.aae031.value==""){
//	  	       odin.alert("结束时间不能为空");
//	  	       return false;   
//	  	    }
//	  	if(document.all.aka120.value==""){
//	  	       odin.alert("疾病名称不能为空");
//	  	       return false;   
//	  	    }
//	  	if(document.all.akb020.value==""){
//	  	       odin.alert("医疗机构不能为空");
//	  	       return false;   
//	  	    }
  		var aac001=document.all.aac001.value;
  		var akc021=document.all.akc021.value;
  		var eae020=document.all.eae020.value;
  		var aka130=document.all.aka130.value;
  		var aae031=document.all.aae031.value;
  		var aaz107=document.all.aaz107.value;
  		var aae030=document.all.aae030.value;
  		var jbbm=document.all.jbbm.value;
  		var ake002;
    	ake002=record.data.ake002;
    	document.all.ake002.value=ake002;
    	var aaz231;
    	aaz231=record.data.aaz231;
    	document.all.aaz231.value=aaz231;
  		var eiDTO = {};
  		eiDTO.jbbm=document.all.jbbm.value;
  		eiDTO.aac001=document.all.aac001.value;
  		eiDTO.akc021=document.all.akc021.value;
  		eiDTO.eae020=document.all.eae020.value;
  		eiDTO.aka130=document.all.aka130.value;
  		eiDTO.aaz107=document.all.aaz107.value;
  		eiDTO.aae031=document.all.aae031.value;
  		eiDTO.aae030=document.all.aae030.value;
  		eiDTO.ake001=record.data.ake001;
  		//根据拼音简码获取药品信息
  		getMedicineById(eiDTO,getMedicineByIdSuccess1,'');
  	}
  	
  	function getMedicineByIdSuccess1(response){
     	var kc24ListStore=Ext.getCmp("grid2").store.data;
     	var kc24ListData=response.data;
     	var ake004=response.data.ake004;
     	var rowItem=kc24ListStore.itemAt(document.all.rowId.value);
     	rowItem.beginEdit();
     	rowItem.set('aka020',document.all.ake002.value);
     	rowItem.set('ake001',response.data.ake001);
  		rowItem.set('aka074',response.data.aka074);
  		rowItem.set('aka052',response.data.aka052);
  		rowItem.set('aka068',response.data.aka068);
  		rowItem.set('aka069',response.data.aka069);
	  	rowItem.set('aaz231',response.data.aaz231);
	  	rowItem.set('djxe',response.data.djxe);
	  	rowItem.set('eke010',response.data.eke010);
	  	rowItem.set('aka063',response.data.aka063);
	  	rowItem.set('aka065',response.data.aka065);	
	  	rowItem.set('ake003',response.data.ake003);
	  	rowItem.set('aka070',response.data.aka070);
	  	rowItem.set('aae019',0);
	  	rowItem.set('eke023',0);
  		rowItem.set('eke024',0);
  		rowItem.set('费用分组',0);
       	rowItem.set('aka069',response.data.aka069);
  		rowItem.endEdit();
  	}
  	
  	//住院点击删除时触发的事件
  	function click2(){
		var store = Ext.getCmp('grid2').store;
		var grid2Data=new Array();
 		grid2Data_old=new Array();
		var i=0;
		var k=0;	
 		while(i<store.data.length){ 
	    if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
	  		grid2Data[i]=new Ext.data.Record({});
		  	grid2Data[i].data.check=false;
		  	grid2Data[i].data.aka020=store.data.itemAt(i).get('aka020');
  			grid2Data[i].data.aka074=store.data.itemAt(i).get('aka074');
  			grid2Data[i].data.aka052=store.data.itemAt(i).get('aka052');
  			grid2Data[i].data.aka068=store.data.itemAt(i).get('aka068');
  			grid2Data[i].data.akc226=store.data.itemAt(i).get('akc226');
  			grid2Data[i].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid2Data[i].data.djxe=store.data.itemAt(i).get('djxe');
  			grid2Data[i].data.aka069=store.data.itemAt(i).get('aka069');
  			grid2Data[i].data.akc228=store.data.itemAt(i).get('akc228');
  			grid2Data[i].data.eke010=store.data.itemAt(i).get('eke010');
  			grid2Data[i].data.aka070=store.data.itemAt(i).get('aka070');
  			grid2Data[i].data.eke022=store.data.itemAt(i).get('eke022');
  			grid2Data[i].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid2Data[i].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid2Data[i].data.aka063=store.data.itemAt(i).get('aka063');
  			grid2Data[i].data.aka065=store.data.itemAt(i).get('aka065');
  			grid2Data[i].data.ake003=store.data.itemAt(i).get('ake003');
  			grid2Data[i].data.ake007=store.data.itemAt(i).get('ake007');
  			grid2Data[i].data.ake001=store.data.itemAt(i).get('ake001');
  			grid2Data[i].data.aae013=store.data.itemAt(i).get('aae013');
			grid2Data[i].data.费用分组=store.data.itemAt(i).get('费用分组');	   
		  			i++;		
  	}
  	 else if(store.data.itemAt(i).get('check')!=null){
  			grid2Data_old[k]=new Ext.data.Record({});
		  	grid2Data_old[k].data.check=true;
		  	grid2Data_old[k].data.aka020=store.data.itemAt(i).get('aka020');
  			grid2Data_old[k].data.aka074=store.data.itemAt(i).get('aka074');
  			grid2Data_old[k].data.aka052=store.data.itemAt(i).get('aka052');
  			grid2Data_old[k].data.aka068=store.data.itemAt(i).get('aka068');
  			grid2Data_old[k].data.akc226=store.data.itemAt(i).get('akc226');
  			grid2Data_old[k].data.aae019=store.data.itemAt(i).get('aae019');
  	        grid2Data_old[k].data.djxe=store.data.itemAt(i).get('djxe');
  			grid2Data_old[k].data.aka069=store.data.itemAt(i).get('aka069');
  			grid2Data_old[k].data.akc228=store.data.itemAt(i).get('akc228');
  			grid2Data_old[k].data.eke010=store.data.itemAt(i).get('eke010');
  			grid2Data_old[k].data.aka070=store.data.itemAt(i).get('aka070');
  			grid2Data_old[k].data.eke022=store.data.itemAt(i).get('eke022');
  			grid2Data_old[k].data.akc268=store.data.itemAt(i).get('akc268');
  	    	grid2Data_old[k].data.aaz231=store.data.itemAt(i).get('aaz231');
  			grid2Data_old[k].data.aka063=store.data.itemAt(i).get('aka063');
  			grid2Data_old[k].data.aka065=store.data.itemAt(i).get('aka065');
  			grid2Data_old[k].data.ake003=store.data.itemAt(i).get('ake003');
  			grid2Data_old[k].data.ake007=store.data.itemAt(i).get('ake007');
  	//嘉兴新加
  		grid2Data_old[k].data.ake001=store.data.itemAt(i).get('ake001');
  		grid2Data_old[k].data.aae013=store.data.itemAt(i).get('aae013');
			  		grid2Data_old[k].data.费用分组=store.data.itemAt(i).get('费用分组');	   
 			        store.remove(store.data.itemAt(i));		        
  			        k++;
  			    } 		       
 		  }   
 		  store.removeAll();
	  	  store.add(grid2Data); 
		}
		
		
	function getRow(e){
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        document.all.rowId.value=row;
	}
	//开始时间
	function time(obj){
		var start1=document.all.aae030.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae030.value="";
       	}
	   var startDate=document.all.aae030.value;
	   var date=new Date();
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((startDate!="")&&(startDate>sysdate)){
			odin.alert("不能大于今天!");
			document.all.aae030.value="";
		}   
	}
	//结束时间的判断
	  	function queryQualification1(obj){
  		var start1=document.all.aae031.value;
		if(controlDate(obj,start1.length)==false){
        	document.all.aae031.value="";
       	}
  		var startDate=document.all.aae030.value;
		var endDate=document.all.aae031.value;
		var date=new Date();
		var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
		var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
		var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
		if((endDate!="")&&(endDate>sysdate)){
			odin.alert("不能大于今天");
			document.all.aae031.value="";
			return;
			}
		if((startDate!="")&&(endDate!="")&&(startDate>endDate)){
			odin.alert("结束时间不能小于开始时间!");
			document.all.aae031.value="";
			return;
			}
		if(document.all.aac001.value==""){
				odin.alert("请先选择人员!");
				return;
			}
	findDay(startDate,endDate,findDaySucc,findFail);
  	}
  	function findDaySucc(response){
  		if(document.all.aka130s.value!=null && document.all.aka130s.value!=""){
  			document.all.elc055.value=response.data;
  		}else if(response.data == 0){
  			document.all.elc055.value=1;
  		}
  		else{
  			
  			document.all.elc055.value=0;
  		}
  		
  	}
  	function findFail(){
  		alert("FAIL");
  	}
	function doTab1(obj){
		if(window.event.keyCode == "0x09"){
			time(obj);
		}
   }
   
   function doTab(obj){
		if(window.event.keyCode == "0x09"){
			queryQualification1(obj);
		}
   }
   
   //门诊费用明显计算
   function queryExpItem1(e){
  		var kc24ListStore=Ext.getCmp("grid1").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aka068_grid = rowData.get('aka068'); 
        var aka069_grid = rowData.get('aka069');
        var jkzfbl_grid = rowData.get('jkzfbl');
        var djxe_grid = rowData.get('djxe');
 		var length = grid.store.data.length;
        	if((row+1) == length){
        if(field=='aae013'){//备注
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',aae013:'',费用分组:0});
        }
        if(field=='akc226'){//数量
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid1',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',aae013:'',费用分组:0});
        }
        	}
       if(field=='akc226'||field=='aka068'){//单价
       		var akc226_grid = rowData.get('akc226');
       		if(djxe_grid==0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);
        	}
			if(aka068_grid<=djxe_grid){
        		//kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);    	}
        	if(aka068_grid>djxe_grid&&djxe_grid!=0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid+(aka068_grid-djxe_grid)*akc226_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',odin.round((aka068_grid-djxe_grid)*akc226_grid,4));
        	}  		
  		}else{
            return;
        }
	}
	
	//住院费用明显计算
   function queryExpItem2(e){
  		var kc24ListStore=Ext.getCmp("grid2").store.data;
	    var grid = e.grid;
        var record = e.record;
        var field = e.field;
        var originalValue = e.originalValue;
        var value = e.value;
        var row = e.row;
        var column = e.column;
        var cancel = e.cancel;
        var rowData = grid.store.getAt(row);
        var aka068_grid = rowData.get('aka068'); 
        var aka069_grid = rowData.get('aka069');
        var jkzfbl_grid = rowData.get('jkzfbl');
        var djxe_grid = rowData.get('djxe');
 		var length = grid.store.data.length;
        	if((row+1) == length){
        if(field=='aae013'){
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid2',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',aae013:'',费用分组:0});
        }
        if(field=='akc226'){//数量
        	var aae031=document.all.aae031.value;
  			var date1 = aae031;
			var yy = date1.toString().substr(0,4);
			var mm= date1.toString().substr(5,2);
			var dd= date1.toString().substr(8,2);
			var sysdate=yy+mm+dd;
        	odin.addGridRowData('grid2',{aka020:'',ake001:'',aka063:'',aka074:'',aka070:'',aka052:'',aka068:'',akc226:'',aae019:'',aka069:'',zfbl:'',zffy:'',akc268:'',aka070:'' ,eke023:'',eke024:'',ake007:sysdate,akc268:'',eke022:'',aae013:'',费用分组:0});
        }
        	}
       if(field=='akc226'||field=='aka068'){
       		var akc226_grid = rowData.get('akc226');
       		if(djxe_grid==0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);
        	}
			if(aka068_grid<=djxe_grid){
        		//kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		var a = akc226_grid*aka068_grid;
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((a*aka069_grid),4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',0);    	}
        	if(aka068_grid>djxe_grid&&djxe_grid!=0){
        		kc24ListStore.itemAt(document.all.rowId.value).set('aae019',odin.round(akc226_grid*aka068_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc228',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('eke022',odin.round((((akc226_grid*aka068_grid)-(aka068_grid-djxe_grid)*akc226_grid))*aka069_grid+(aka068_grid-djxe_grid)*akc226_grid,4));
        		kc24ListStore.itemAt(document.all.rowId.value).set('akc268',odin.round((aka068_grid-djxe_grid)*akc226_grid,4));
        	}  		
  		}else{
            return;
        }
	}
	
	

	//门诊报销明显
	function aka130Change(){
		var aka130=document.all.aka130.value;
		if(aka130!=null && aka130!=''){
			document.getElementById("grid1").style.display=""; 
		}else{
			document.getElementById("grid1").style.display="none"; 
		}
		if(aka130 == "43"){
			getPersonAccount(document.all.aac001.value,getPersonAccountSucc,null);
		}
	}
	//住院报销明显
	function aka1301Change(){
		var aka130s=document.all.aka130s.value;
		if(aka130s!=null && aka130s!=''){
			document.getElementById("grid2").style.display=""; 
		}else{
			document.getElementById("grid2").style.display="none"; 
		}
	}
	function query(){
		var eke009 = document.all.eke009s.value;
		queryChange(eke009,querySucc,queryFail);
	}
	
	function querySucc(response){
		document.all.aae030.value=response.data.eke130s;
		document.all.aae031.value=response.data.eke131s;
		document.all.elc055.value=response.data.eke052;
		document.all.akc190.value=response.data.akc190;
		document.all.aka078.value=response.data.aka078;
		document.all.aaz107.value=response.data.aaz107;
		odin.setSelectValue("sakb020",response.data.aae044);
		odin.setSelectValue("ekz013",response.data.ekz013);
		var eke009=document.all.eke009.value;
		if(eke009!=null && eke009!=''){
			document.all.eke009.value=eke009+","+response.data.eke009;
		}else{
			document.all.eke009.value=response.data.eke009;
		}
		var aaz107=response.data.aaz107;
		var eke009s=response.data.eke009;
		
		getKz09Info(eke009s,aaz107,getKz09InfoSucc,getKz09InfoFail);
		
	}
	
	function queryFail(response){
		odin.showErrorMessage(response);
		return;
	}
	
	function getKz09InfoSucc(response){
		if(document.all.aka078.value=='1'){//门诊
			var kz09ListStore=Ext.getCmp("grid1").store;//门诊
  			var kz09ListData=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
  				kz09ListData[i]=new Ext.data.Record({});
  				kz09ListData[i].data.ake003=response.data[i].ake003;//目录类别
  				kz09ListData[i].data.aka065=response.data[i].aka065;//收费项目等级
  				kz09ListData[i].data.aka020=response.data[i].ake006;//目录名称
  				kz09ListData[i].data.ake001=response.data[i].ake005;//目录编码
  				kz09ListData[i].data.aka063=response.data[i].aka063;//收费类别
  				kz09ListData[i].data.aka074=response.data[i].aka074;//规格
  				kz09ListData[i].data.aka070=response.data[i].aka070;//剂型
  				kz09ListData[i].data.aka052=response.data[i].aka052;//单位
  				kz09ListData[i].data.aka068=response.data[i].aka068;//单价
  				kz09ListData[i].data.akc226=response.data[i].akc226;//数量
  				kz09ListData[i].data.aae019=response.data[i].aae019;//金额
  				kz09ListData[i].data.aka069=response.data[i].aka057;//自负比例
  				kz09ListData[i].data.akc228=response.data[i].akc228;//自负金额
  				kz09ListData[i].data.aka013=response.data[i].aka013;//备注
  		}       			
  		kz09ListStore.add(kz09ListData);  		
		}else if(document.all.aka078.value=='2'){//住院
				var kz09ListStore=Ext.getCmp("grid2").store;//住院
  				var kz09ListData=new Array(response.data.length);
  			for(var i=0;i<response.data.length;i++){
  				kz09ListData[i]=new Ext.data.Record({});
  				kz09ListData[i].data.ake003=response.data[i].ake003;//目录类别
  				kz09ListData[i].data.aka065=response.data[i].aka065;//收费项目等级
  				kz09ListData[i].data.aka020=response.data[i].ake006;//目录名称
  				kz09ListData[i].data.ake001=response.data[i].ake005;//目录编码
  				kz09ListData[i].data.aka063=response.data[i].aka063;//收费类别
  				kz09ListData[i].data.aka074=response.data[i].aka074;//规格
  				kz09ListData[i].data.aka070=response.data[i].aka070;//剂型
  				kz09ListData[i].data.aka052=response.data[i].aka052;//单位
  				kz09ListData[i].data.aka068=response.data[i].aka068;//单价
  				kz09ListData[i].data.akc226=response.data[i].akc226;//数量
  				kz09ListData[i].data.aae019=response.data[i].aae019;//金额
  				kz09ListData[i].data.aka069=response.data[i].aka057;//自负比例
  				kz09ListData[i].data.akc228=response.data[i].akc228;//自负金额
  				kz09ListData[i].data.aka013=response.data[i].aka013;//备注
  		}       			
  		kz09ListStore.add(kz09ListData);  
		}
	}
	function getKz09InfoFail(response){
		odin.showErrorMessage(response);
		return;
	}
	
			//住宿开始时间
	function timeelc091(obj){
		var start=document.all.elc091.value;
		if(controlDate(obj,start.length)==false){
        	document.all.elc091.value="";
       	}
	   var startDate=document.all.elc091.value;
	   var date=new Date();
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((startDate!="")&&(startDate>sysdate)){
			odin.alert("不能大于今天!");
			document.all.elc091.value="";
		}   
	}
	
		//住宿结束时间
	function timeelc092(obj){
		var end=document.all.elc092.value;
		if(controlDate(obj,end.length)==false){
        	document.all.elc092.value="";
       	}
	   var endDate=document.all.elc092.value;
	   var date=new Date();
	   var mm=date.getMonth()+1;mm=(mm <10?"0"+mm:mm);
	   var dd=date.getDate();dd=(dd <10?"0"+dd:dd);
	   var sysdate=date.getFullYear()+"-"+mm+"-"+dd;
	   if((endDate!="")&&(endDate>sysdate)){
			odin.alert("不能大于今天!");
			document.all.elc092.value="";
		}
		var startDate=document.all.elc091.value;
		findDay(startDate,endDate,findZsDaySucc,null);
		getBuzuBz("ELC301",document.all.elc301.value,document.all.aae031.value,getElc301Succ,null);
		getBuzuBz("ELC302",document.all.elc302.value,document.all.aae031.value,getElc302Succ,null);			
	}
	
  	function findZsDaySucc(response){
  		document.all.elc093.value=response.data+1;		
  	}
  	
  	function getElc301Succ(response){
  		document.all.elc096.value = response.data;
  	}
  	
  	  	function getElc302Succ(response){
  		document.all.elc097.value = response.data;
  	}
  	
	//住院点增加时触发事件
	function click4(){
  	    odin.addGridRowData('grid3',{check:'false',elc300:'',dm:'',elc055:'',aae019:'',aae013:''});
	}
	
	//住院点击删除时触发的事件
  	function click5(){
		var store = Ext.getCmp('grid3').store;
		var grid3Data=new Array();
 		grid3Data_old=new Array();
		var i=0;
		var k=0;	
 		while(i<store.data.length){ 
	    if(store.data.itemAt(i).get('check')==false||store.data.itemAt(i).get('check')==null){
	  		grid3Data[i]=new Ext.data.Record({});
		  	grid3Data[i].data.check=false;
		  	grid3Data[i].data.elc300=store.data.itemAt(i).get('elc300');
  			grid3Data[i].data.dm=store.data.itemAt(i).get('dm');
  			grid3Data[i].data.elc055=store.data.itemAt(i).get('elc055');
  			grid3Data[i].data.aae019=store.data.itemAt(i).get('aae019');
  			grid3Data[i].data.aae013=store.data.itemAt(i).get('aae013');
		  	i++;		
  		}
  		 else if(store.data.itemAt(i).get('check')!=null){
  			grid3Data_old[k]=new Ext.data.Record({});
		  	grid3Data_old[k].data.check=true;
  			grid3Data_old[i].data.elc300=store.data.itemAt(i).get('elc300');
  			grid3Data_old[i].data.dm=store.data.itemAt(i).get('dm');
  			grid3Data_old[i].data.elc055=store.data.itemAt(i).get('elc055');
  			grid3Data_old[i].data.aae019=store.data.itemAt(i).get('aae019');
  			grid3Data_old[i].data.aae013=store.data.itemAt(i).get('aae013');
			store.remove(store.data.itemAt(i));		        
  			k++;       
 		  } 
 		}  
 		  store.removeAll();
	  	  store.add(grid3Data); 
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

