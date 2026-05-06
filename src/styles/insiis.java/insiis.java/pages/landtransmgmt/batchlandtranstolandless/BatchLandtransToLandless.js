
	var canSave = false;  

	function doQuery(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == null || aaz001 == ""){
    		alert("必须先选定单位！");
    		return;
    	}	
		loadBasicMessage(aaz001,loadBasicMessageSucc,loadBasicMessageFail);	
	}
	
	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function loadBasicMessageSucc(response){
		
		document.all.eac061.value=Date.addMonthYM(SysParam.pjym,1);

		var hisPayInfoLst=response.data;
		var gridItemStore=Ext.getCmp("list").store;
		var itemData = new Array(hisPayInfoLst.length);		
	    for(var i=0;i<hisPayInfoLst.length;i++){
			itemData[i] = new Ext.data.Record({});
			itemData[i].data.check = false;
			itemData[i].data.aac001 = hisPayInfoLst[i].aac001;
			itemData[i].data.eac001 = hisPayInfoLst[i].eac001;
			itemData[i].data.aac003 = hisPayInfoLst[i].aac003;
			itemData[i].data.aae135 = hisPayInfoLst[i].aae135;
			itemData[i].data.aaz159 = hisPayInfoLst[i].aaz159;
			itemData[i].data.aaz001 = hisPayInfoLst[i].aaz001;
			itemData[i].data.eac070 = hisPayInfoLst[i].eac070; 
		}
		gridItemStore.removeAll();
  		gridItemStore.add(itemData);	
	}	
	
	function doCount(){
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
    	
    	var benefitListStore=Ext.getCmp("list").store;
    	var countData = new Array(); 
		
		var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			countData[j]={};
	  			countData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
	  			countData[j].eac001=benefitListStore.data.itemAt(i).get('eac001');
	  			countData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  			countData[j].aae135=benefitListStore.data.itemAt(i).get('aae135');
	  			countData[j].aaz159=benefitListStore.data.itemAt(i).get('aaz159');
	  			countData[j].aaz001=benefitListStore.data.itemAt(i).get('aaz001');
	  			countData[j].eac070=benefitListStore.data.itemAt(i).get('eac070');
	  			j++;	
	  		}
 		}	
 		
 		if(j==0){
 			alert("必须先选中要变动的人员！");
 			return;
 		}
 		
 		var gridJsonStr = Ext.util.JSON.encode(countData);
        eac061 = Date.addMonthYM(eac061,-1);
    	calculateBenefit(gridJsonStr,eac061,aaz289,calculateBenefitSucc,calculateBenefitFail);

	}
	
	function calculateBenefitSucc(response){
    	document.all.num.value=response.data.num;
    	document.all.sal.value=response.data.sal;
		
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.list.length);
  		for(i=0;i<response.data.list.length;i++){
    		rs[i] = new Ext.data.Record(response.data.list[i]);
    		rs[i].data.check = true;
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		//支付方式默认为:社保直接发放
		odin.setSelectValue("aae145","0");
		aae145Change();
		
		canSave = true;  
    }
    
    function calculateBenefitFail(response){
    	odin.showErrorMessage(response);
    }
	
	function save(){
		var aaz001 = document.all.aaz001.value;
		if(aaz001 == null || aaz001 == ""){
    		alert("必须先选定单位！");
    		return;
    	}
    	var aaz001s = document.all.aaz001s.value;
		if(aaz001s == null || aaz001s == ""){
    		alert("必须先选定变动后的单位！");
    		return;
    	}
		if(!canSave){
			alert("请先点击[计算]按钮计算待遇！");
			return;
		}
		odin.getGridJsonData("list");
		odin.submit(batchLandtransToLandlessForm,doSuccess,null);	
	}
	
	function doSuccess(response){
  		alert("变动操作成功！");
  		var num = document.all.num.value;
  		if(parseInt(num)>0){
  			print(response.data);
  		}
  		odin.reset();
  	}
  	
  	function print(aaz002){
		if(confirm("是否打印土地流转转被征地支付单(批量)？")){
			odin.billPrint("YW02010023","","YWRZID "+aaz002,true);
			odin.billPrint("YW02010024","","YWRZID "+aaz002,true);
		}
    }
  	
    function doReset(){
    	odin.reset();
    }
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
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
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
	
	 function aae145Change(response){
		var aae145 = document.all.aae145.value;
		if(aae145 == "1"){	//单位代发
			clearAll();
			document.getElementById("aaa").style.display="none"; 
			document.getElementById("bbb").style.display="none";
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "0"){	//社保直接发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ddd").style.display="";
		}
		if(aae145 == "2"){	//银行委托发放
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none"; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "3"){	//委托邮寄发放
			clearAll();
			document.getElementById("aaa").style.display="none";
			document.getElementById("bbb").style.display=""; 
			document.getElementById("ddd").style.display="none"; 
		}
		if(aae145 == "4"){	//信汇
			clearAll();
			document.getElementById("aaa").style.display="";
			document.getElementById("bbb").style.display="none";
			document.getElementById("ddd").style.display=""; 
		}
	}
	
    function clearAll(){
		document.all.eac014.value = "";
		document.all.eac015.value = "";
		document.all.eac016.value = "";	
		document.all.aae010.value = "";
		document.all.aae009.value = "";
		document.all.eaz049.value = "";
		odin.setSelectValue("aae008",""); 
	}
	
	
	function openCopInfoQuerys(){
		
		var rs=window.showModalDialog(contextPath+"/pages/common/openCorpInfoCommonQueryAction.do",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			document.all.eab001s.value=rs.eab001;
			eab001sChange();
		}
	
	}
	
	function eab001sChange(){
		var eab001s = document.all.eab001s.value;
		if(eab001s==null||eab001s==""){
			return;
		}
		corpInfoSearch(eab001s,corpInfoSearchSucc,corpInfoSearchFail);
	}
	
	function corpInfoSearchSucc(response){
		document.all.aae044s.value=response.data.aae044;
		document.all.aaz001s.value=response.data.aaz001;
	}
	
	function corpInfoSearchFail(response){
   		odin.showErrorMessage(response);
		document.all.eab001s.value="";
		document.all.aae044.value="";
    }

