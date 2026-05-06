
	var canSave = false;
	
	function save(){
    	if(!canSave){
			odin.alert("请先“查询调整人员”！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list").store;
    	
		var j=0;
		var total = 0;
		var listData = new Array();
		for(i=0;i<benefitListStore.data.length;i++){  
  			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var eae034 = benefitListStore.data.itemAt(i).get('eae034');
  				if(eae034==null||eae034==""){
  					odin.alert("表格中存在“调整金额”为空或“0”的人员,不能保存！");
  					return;
  				}
  				if(Math.round(parseFloat(eae034)*100)/100 == 0){
  					odin.alert("表格中存在“调整金额”为空或“0”的人员,不能保存！");
  					return;
  				}
  				listData[j]={};
  				listData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
  				listData[j].eae034=benefitListStore.data.itemAt(i).get('eae034');
  				j++;
  				total = parseFloat(total) + Math.round(parseFloat(benefitListStore.data.itemAt(i).get('eae034'))*100)/100;
  			}
  		}  	
  		
  		total = Math.round(parseFloat(total)*100)/100;
        var gridJsonStr = Ext.util.JSON.encode(listData);
        document.all.itemsData.value = gridJsonStr;
		
		if(!confirm("本次调整共:"+j+"人,调整金额:"+total+"元"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }	
    	odin.submit(benefitBatchAdjustForm,doSuccess,null);			
    }
    
    function doFilterCheck(record,id){
    	var check = record.get('check');
    	return check;
    }
    
    function doSuccess(response){
  		odin.alert("保存成功",dother);
//    	var benefitListStore=Ext.getCmp("list").store;
//    	document.all.aaz001.value = "";
//    	document.all.eab001.value = "";
//    	document.all.aae044.value = "";
//    	document.all.eae030.value = "";
//    	benefitListStore.removeAll();
    	canSave = false;
    	
    }	
    
  function  dother(){
  	odin.reset();
  }
    
	function openBenefitQuery(){
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”！");
			return;
		}
		
		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/benefitbatchadjust/BenefitQuery.jsp?eae003="+eae003,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");
	
		if(rs){
			document.all.aaa036.value = rs.aaa036;
			document.all.aaa037.value = rs.aaa037;
			canSave = false;
		}
	}
	
	function aaa036Change(){
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”");
			return;
		}
		
		var aaa036 = document.all.aaa036.value;
		if(aaa036==null || aaa036==""){
			return;
		}
		
		var dto={};
		dto.eae003 = eae003;
		dto.aaa036 = aaa036;
		
		loadAllBenefitItem(dto,loadAllBenefitItemSucc,loadAllBenefitItemFail);
	}
	
	function loadAllBenefitItemSucc(response){
    	document.all.aaa036.value = response.data[0].aaa036;
    	document.all.aaa037.value = response.data[0].aaa037;
    	canSave = false;
	}
	
	function loadAllBenefitItemFail(response){
		odin.showErrorMessage(response);
    	document.all.aaa036.value = "";
    	document.all.aaa037.value = "";
    	canSave = false;
	}
	
	function doQuery(){
		
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”");
			return;
		}
		
		var aaz001 = document.all.aaz001.value;
		if(aaz001==null || aaz001==""){
			odin.alert("请先选择“单位”");
			return;
		}
		
		var aaa036 = document.all.aaa036.value;
		if(aaa036==null || aaa036==""){
			odin.alert("请先选择“待遇项目”");
			return;
		}
		
		checkAlreadyConfirm(aaz001,eae003,aaa036,checkSucc,checkFail);
		
	}
	
	function checkSucc(response){
		var eae003 = document.all.eae003.value;
		var aaz001 = document.all.aaz001.value;
		var aaa036 = document.all.aaa036.value;
		if(eae003=="91" || eae003=="92" || eae003=="93" ){
			var eac049 = document.all.eac049.value;
			var aae144 = document.all.aae144.value;
			var aae019s = document.all.aae019s.value;
			searchPersonInfoDepend(aaz001,eae003,aaa036,eac049,aae144,aae019s,searchPersonInfoSucc,searchPersonInfoFail);
		}else{
			searchPersonInfo(aaz001,eae003,aaa036,searchPersonInfoSucc,searchPersonInfoFail);
		}
	}
	
	function checkFail(response){
		var aaa037 = document.all.aaa037.value;
		if(!confirm("该单位在本月已经办理过“"+aaa037+"”项目调资!"+"\n"+"继续操作点 “确定”")){
	      	odin.reset();
	      	return;
	    }	
	    var eae003 = document.all.eae003.value;
		var aaz001 = document.all.aaz001.value;
		var aaa036 = document.all.aaa036.value;
		if(eae003=="91" || eae003=="92" || eae003=="93" ){
			var eac049 = document.all.eac049.value;
			var aae144 = document.all.aae144.value;
			var aae019s = document.all.aae019s.value;
			searchPersonInfoDepend(aaz001,eae003,aaa036,eac049,aae144,aae019s,searchPersonInfoSucc,searchPersonInfoFail);
		}else{
			searchPersonInfo(aaz001,eae003,aaa036,searchPersonInfoSucc,searchPersonInfoFail);
		}
	}
	
	function searchPersonInfoSucc(response){
		
		var eae030 = document.all.eae030.value;
		if(eae030==null || eae030==""){
			document.all.eae030.value = 0;
			eae030 = 0;
		}
		
		var aaz001 = document.all.aaz001.value;
		
		var arrayStore=Ext.getCmp("list").store;
    	var listData=new Array();
  		for(i=0;i<response.data.length;i++){
  			listData[i]=new Ext.data.Record({});
  			listData[i].data.check = true;
		  	listData[i].data.eac001=response.data[i].eac001;
		  	listData[i].data.aac003=response.data[i].aac003;
		  	listData[i].data.aac004=response.data[i].aac004;
		  	listData[i].data.aae135=response.data[i].aae135;
		  	listData[i].data.aac007=response.data[i].aac007;
		  	listData[i].data.aac001=response.data[i].aac001;
		  	listData[i].data.aae200=response.data[i].aae200;
		  	listData[i].data.aae019=response.data[i].aae019;
		  	listData[i].data.aaz001=aaz001;
		  	listData[i].data.eae007=response.data[i].eae007;
		  	listData[i].data.eae034=eae030;
  		}  	
  		
  		
  		
		arrayStore.removeAll();
  		arrayStore.add(listData);	
		
		canSave = true;
	}
	
	function searchPersonInfoFail(response){
		odin.showErrorMessage(response);
	}
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
	
	function aae041Change(){
		var aae041 = document.all.aae041.value;
    	if(aae041.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae041.value = "";
    		return;
    	}
    	var aae042 = document.all.aae042.value;
    	if(aae042==null || aae042==""){
    		return;
    	}
    	if(aae042 < aae041){
    		odin.alert("“终止年月”不能早于“开始年月”！");
    		document.all.aae042.value = "";
    		return;
    	}
	}
	
	function aae042Change(){
		var aae042 = document.all.aae042.value;
    	if(aae042==null || aae042==""){
    		return;
    	}
    	if(aae042.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae042.value = "";
    		return;
    	}
    	var aae041 = document.all.aae041.value;
    	if(aae041==null || aae041==""){
    		return;
    	}
    	if(aae042 < aae041){
    		odin.alert("“终止年月”不能早于“开始年月”！");
    		document.all.aae042.value = "";
    		return;
    	}
	}
	
	function eae003Change(){
		document.all.aaa036.value ="";
		document.all.aaa037.value ="";
		var eae003 = document.all.eae003.value;
		if(eae003=="91" || eae003=="92" || eae003=="93" ){
			document.getElementById("hide1").style.display="";
		}else{
			document.getElementById("hide1").style.display="none";
		}
		canSave = false;
	}
	
	function doChange(response){
    	document.all.aaz001.value=response.data.aaz001;
    	canSave = false;
    }
    
    function eae030Change(){
    	var eae030 = document.all.eae030.value;
    	if(eae030==null || eae030=="" ||  eae030=="0"){
    		return;
    	}	
    	
    	var benefitListStore=Ext.getCmp("list").store;
		for(i=0;i<benefitListStore.data.length;i++){  
  			benefitListStore.data.itemAt(i).set("eae034",(Math.round(parseFloat(eae030)*100)/100));
  		}  	
    }
    
    function doFilter(){
  		odin.doFilterGridCueData(Ext.getCmp('list'),doFilterCheck);
    }
    
    function doUnFilter(){
    	 odin.doClearFilter(Ext.getCmp('list'));
    }		
    

    
    
    
    
	function  excuteExcel(){
		var gridData=readExcel("4");
  		var listData=new Array();
        if(gridData!=null){
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	           	listData[i-1].eac001=gridData[i][0];//社保编码
                listData[i-1].aac003=gridData[i][1];//姓名
	  			listData[i-1].aae135=gridData[i][2];//身份证
	  			listData[i-1].eae034=gridData[i][3];//调整金额			
	  		}  			  		
	  		
	  		var eae003 = document.all.eae003.value;
	  		var aaa036 = document.all.aaa036.value;
	  		
			var queryData = Ext.util.JSON.encode(listData);
			checkAccountInfoIsRight(queryData,eae003,aaa036,checkAccountInfoSucc,checkAccountInfoFail);
        		
        }     
	}
      
	function  input(){
		var eae003 = document.all.eae003.value;
		if(eae003==null || eae003==""){
			odin.alert("请先选择“待遇类别”");
			return;
		}
	
		var aaz001 = document.all.aaz001.value;
		
		if(aaz001==null || aaz001==""){
			odin.alert("请先选择“单位”");
			return;
		}
		
		var aaa036 = document.all.aaa036.value;
		if(aaa036==null || aaa036==""){
			odin.alert("请先选择“待遇项目”");
			return;
		}
		
		
    	document.getElementById("hide2").style.display="";    	
    	canSave = false;
	
	}
	 
     
    function expExcelData1(){
		expExcel("list1");
	} 
   
	function  excuteExcel(){
		
		var gridData=readExcel("4");
	
  		var listData=new Array();
  			
        if(gridData!=null){
        		
	  		for(var i=1;i<gridData.length;i++){
	  			listData[i-1]={}; 
	           	listData[i-1].eac001=gridData[i][0];//社保编码
                listData[i-1].aac003=gridData[i][1];//姓名
	  			listData[i-1].aae135=gridData[i][2];//身份证
	  			listData[i-1].eae034=gridData[i][3];//调整金额			
	  		}  			  		
	  	
	  		var eae003 = document.all.eae003.value;
	  		var aaa036 = document.all.aaa036.value;
	  		var aaz001 = document.all.aaz001.value;
			var queryData = Ext.util.JSON.encode(listData);
			
			checkAccountInfoIsRight(queryData,eae003,aaa036,aaz001,checkAccountInfoSucc,checkAccountInfoFail);
        		
        }     
	}	
		
		
	function checkAccountInfoFail(response){
		odin.showErrorMessage(response);
	}
  
    function checkAccountInfoSucc(response){
	 	
	 	var benefitListStore = Ext.getCmp("list").store;
	 	var benefitListStore1 = Ext.getCmp("list1").store;
	 	
    	var rs = new Array();
    	var rs1 = new Array();
    	
    	var j=0;
    	var k=0;
    	
    	
  		for(i=0;i<response.data.length;i++){
  			
  			if(response.data[i].flag=='1'){
  				rs[j] = new Ext.data.Record(response.data[i]);
  				rs[j].data.check = true;//选择			
//  				if(document.all.eae030.value!="0"){
//  					rs[j].data.eae030=document.all.eae030.value;
//  				}				
  				j++;
  			}else if(response.data[i].flag=='0'){
  				rs1[k] = new Ext.data.Record(response.data[i]);
  				k++;
  			}
    	}
    	
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		benefitListStore1.removeAll();
  		benefitListStore1.add(rs1);	
	 	odin.alert("导入成功："+j+"条;错误："+k+"条");
	 	canSave = true;	
	 }
  function checkAccountInfoFail(response){
		odin.showErrorMessage(response);
	}
	  
function doSelect(response){	
	document.all.aaz001.value = response.data.aaz001;
	//odin.alert(document.all.aaz001.value);
	//odin.alert(document.all.aaaz001.value);
	//var aaz001=document.all.aaz001.value;
				 		        		
	}  
	
function otpExcel(){
		downloadURL.location.href="template.xls";
	} 
		
	
	
	
	
	
  

