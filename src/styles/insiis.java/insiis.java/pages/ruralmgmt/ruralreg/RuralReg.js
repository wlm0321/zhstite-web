
	var selectRow = null;

	function eac001Change(){	
		var eac001 = document.all.eac001.value;
		eac001Verify(eac001,eac001VerifySucc,eac001VerifyFail);
	}

	function eac001VerifySucc(response){
		//人员ID
		document.all.aac001.value = response.data.aac001;
		//社保编码
		document.all.eac001.value = response.data.eac001;
		//人员姓名
		document.all.aac003.value = response.data.aac003;
		//性别
		odin.setSelectValue("aac004",response.data.aac004);
		//单位ID
		document.all.aaz001.value = response.data.aaz001;
		//单位编码
		document.all.eab001.value = response.data.eab001;
		//单位名称
		document.all.aae044.value = response.data.aae044;
		//身份证
		document.all.aae135.value = response.data.aae135;
		//出生日期
		document.all.aac006.value = response.data.aac006s;
		//地址
		document.all.aae006.value = response.data.aae006;
		//个人应缴金额
//		document.all.aae022.value = response.data.aae022;
		//财政应拨款金额
//		document.all.aae024.value = response.data.aae024;
		//总金额
//		document.all.aae058.value = response.data.aae058;
		//管理费
//		document.all.eae045.value = response.data.eae045;
		//缴费日期
//		document.all.eae046.value = response.data.eae046s;
		//联系电话
		document.all.aae005.value = response.data.aae005;
		//备注
		document.all.aae013.value = response.data.aae013;
		
		if(response.data.flag == 1 || response.data.flag == '1'){
			document.getElementById("aaa").style.display="";
		}else{
			document.getElementById("aaa").style.display="none";
		}
		
		var benefitListStore=Ext.getCmp("list").store;
    	var eac001 = document.all.eac001.value;
    	var i=0;
		for(i=0;i<benefitListStore.data.length;i++){  
  			var temp = benefitListStore.data.itemAt(i).get('eac001');
  			if(eac001 == temp){
  				alert("该社保编码在新增列表中已存在!");
  				document.all.aac001.value=0;
				document.all.aae135.value=0;
				document.all.eac001.value="";
				return;
  			}
  		}  
	}
	
	function eac001VerifyFail(response){
		
		var benefitListStore=Ext.getCmp("list").store;
    	var eac001 = document.all.eac001.value;
    	
    	var i=0;
		for(i=0;i<benefitListStore.data.length;i++){  
  			var temp = benefitListStore.data.itemAt(i).get('eac001');
  			if(eac001 == temp){
  				alert("该社保编码在新增列表中已存在!");
  				document.all.aac001.value=0;
				document.all.aae135.value=0;
				document.all.eac001.value="";
				document.all.aac003.value="";
				document.all.eac001.focus();
				return;
  			}
  		}  
		
		document.all.aac001.value=0;
		document.all.aac003.value="";
		document.all.aae135.value=0;
	}
   
	function openCopInfoQuery(){
		
		var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/CorpInfoQuery.jsp",null,"help:no;status:no;dialogWidth:50;dialogHeight:30");
		if(rs){
			document.all.eab001.value=rs.eab001;
			eab001Change();
		}
	
	}
	
	function eab001Change(){
		var eab001 = document.all.eab001.value;
		if(eab001==null||eab001==""){
			return;
		}
		corpInfoSearch(eab001,corpInfoSearchSucc,corpInfoSearchFail);
	}
	
	function corpInfoSearchSucc(response){
		document.all.aae044.value=response.data.aae044;
		document.all.aaz001.value=response.data.aaz001;
	}
	
	function corpInfoSearchFail(response){
   		odin.showErrorMessage(response);
		document.all.eab001.value="";
		document.all.aae044.value="";
		document.all.aaz001.value="";
    }   
   
    
	function save(){
		
		var benefitListStore=Ext.getCmp("list").store;
    	
		if(benefitListStore.data.length == 0 ){  
  			alert("没有要保存的数据！");
  			return;
  		}  
  		
		odin.getGridJsonData("list");
		odin.submit(ruralRegForm,doSuccess,doFail);
	}	
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("新增人员成功！");
  		odin.reset();
  	}
  	
  	/**
	 * 保存失败之后的回调函数
	 */
	function doFail(response){
  		odin.showErrorMessage(response);
  	}
    
    function doReset(){
    	odin.reset();
    }
     
    function aac006Change(obj){
    	var aac006 = document.all.aac006.value; 
    	if(aac006 == null || aac006 == ""){
    		return; 
    	}
    	if(controlDate(obj,aac006.length) == false){
    		document.all.aac006.value = "";
    	}	
    }
    
    function eae046Change(obj){
    	var eae046 = document.all.eae046.value; 
    	if(eae046 == null || eae046 == ""){
    		return; 
    	}
    	if(controlDate(obj,eae046.length) == false){
    		document.all.eae046.value = "";
    	}	
    }
    
    function aae022Change(){
    	var aae022 = document.all.aae022.value;
		if(aae022 == null || aae022 == ""){
    		return;
    	}
    	var aae024 = document.all.aae024.value;
		if(aae024 == null || aae024 == ""){
    		return;
    	}
    	
    	document.all.aae058.value = Math.round(parseFloat(parseFloat(aae022)+parseFloat(aae024))*100)/100;
    	
    	var aae058 = document.all.aae058.value;
    	document.all.eae045.value = Math.round(parseFloat(parseFloat(aae058)*0.03)*100)/100;
    	
    }
    
    function doConfirm(){
    	
    	//人员ID
    	var aac001 = document.all.aac001.value;
		//社保编码
		var eac001 = document.all.eac001.value;
		if(eac001 == null || eac001 == ""){
    		alert("“社保编码”不能为空！");
    		return;
    	}
		//人员姓名
		var aac003 = document.all.aac003.value;
		if(aac003 == null || aac003 == ""){
    		alert("“姓名”不能为空！");
    		return;
    	}
		//性别
		var aac004 = document.all.aac004.value;
		if(aac004 == null || aac004 == ""){
    		alert("“性别”不能为空！");
    		return;
    	}
		//单位ID
		var aaz001 = document.all.aaz001.value;
		//单位编码
		var eab001 = document.all.eab001.value;
		if(eab001 == null || eab001 == ""){
    		alert("“单位编码”不能为空！");
    		return;
    	}
		//单位名称
		var aae044 = document.all.aae044.value;
		if(aae044 == null || aae044 == ""){
    		alert("“单位名称”不能为空！");
    		return;
    	}
		//身份证
		var aae135 = document.all.aae135.value;
		if(aae135 == null || aae135 == ""){
    		document.all.aae135.value = 0;
    		aae135 = 0;
    	}
		//出生日期
		var aac006 = document.all.aac006.value;
		if(aac006 == null || aac006 == ""){
    		alert("“出生日期”不能为空！");
    		return;
    	}
		//地址
		var aae006 = document.all.aae006.value;
		//个人应缴金额
		var aae022 = document.all.aae022.value;
		if(aae022 == null || aae022 == ""){
    		alert("“个人应缴金额”不能为空！");
    		return;
    	}
		//财政应拨款金额
		var aae024 = document.all.aae024.value;
		if(aae024 == null || aae024 == ""){
    		alert("“财政应拨款金额”不能为空！");
    		return;
    	}
		//总金额
		var aae058 = document.all.aae058.value;
		if(aae058 == null || aae058 == ""){
    		alert("“总金额”不能为空！");
    		return;
    	}
		//管理费
		var eae045 = document.all.eae045.value;
		if(eae045 == null || eae045 == ""){
    		alert("“管理费”不能为空！");
    		return;
    	}
		//缴费日期
		var eae046 = document.all.eae046.value;
		if(eae046 == null || eae046 == ""){
    		alert("“缴费日期”不能为空！");
    		return;
    	}
		//联系电话
		var aae005 = document.all.aae005.value;
		//备注
		var aae013 = document.all.aae013.value;
		
    	odin.addGridRowData('list',{aac001:aac001,eac001:eac001,aac003:aac003,aac004:aac004,aaz001:aaz001,eab001:eab001,aae044:aae044,aae135:aae135,aac006:aac006,aae006:aae006,aae022:aae022,aae024:aae024,aae058:aae058,eae045:eae045,eae046:eae046,aae005:aae005,aae013:aae013});
    
    	//人员ID
		document.all.aac001.value = 0;
		
		//社保编码（自动加一）
		var temp = document.all.eac001.value;
    	var lengthNum = temp.length;
    	var temp1 = temp.substring(0,1)+"."+temp.substring(1,temp.length)+"1";
    	var divNum = 1;
    	var mulNum = 1;
    	for(var i=1; i<lengthNum; i++){
    		divNum = parseFloat(divNum)/10;
    		mulNum = parseFloat(mulNum)*10;
    	}
    	mulNum = parseFloat(mulNum)*10;
    	var temp2 = Math.round((parseFloat(temp1)+ parseFloat(divNum))*mulNum)/mulNum;
		var temp3 = temp2+"";
		temp3 = temp3.replace(".","");
		document.all.eac001.value = temp3.substring(0, temp3.length-1);
		document.all.eac001.focus();
		
    }
    
    function doDelete(){
		var grid=Ext.getCmp('list');
		var record=grid.getSelectionModel().getSelections()[0];
		if(record == undefined){
			return;
		}
		var eac001 = record.get('eac001');
		
		var benefitListStore=Ext.getCmp("list").store;
		var listData=new Array();
		
		var i=0;
		var j=0;  
		for(i=0;i<benefitListStore.data.length;i++){  
  			var temp = benefitListStore.data.itemAt(i).get('eac001');
  			if(eac001 != temp){
	  			listData[j]=new Ext.data.Record({});
		  		listData[j].data.aac001=benefitListStore.data.itemAt(i).get('aac001');
		  		listData[j].data.eac001=benefitListStore.data.itemAt(i).get('eac001');
		  		listData[j].data.aac003=benefitListStore.data.itemAt(i).get('aac003');
		  		listData[j].data.aac004=benefitListStore.data.itemAt(i).get('aac004');
		  		listData[j].data.aae135=benefitListStore.data.itemAt(i).get('aae135');
		  		listData[j].data.aaz001=benefitListStore.data.itemAt(i).get('aaz001');
		  		listData[j].data.eab001=benefitListStore.data.itemAt(i).get('eab001');
		  		listData[j].data.aae044=benefitListStore.data.itemAt(i).get('aae044');	
		  		listData[j].data.aac006=benefitListStore.data.itemAt(i).get('aac006');
		  		listData[j].data.aae006=benefitListStore.data.itemAt(i).get('aae006');
		  		listData[j].data.aae022=benefitListStore.data.itemAt(i).get('aae022');
		  		listData[j].data.aae024=benefitListStore.data.itemAt(i).get('aae024');
		  		listData[j].data.aae058=benefitListStore.data.itemAt(i).get('aae058');
		  		listData[j].data.eae045=benefitListStore.data.itemAt(i).get('eae045');
		  		listData[j].data.eae046=benefitListStore.data.itemAt(i).get('eae046');
		  		listData[j].data.aae005=benefitListStore.data.itemAt(i).get('aae005');
		  		listData[j].data.aae013=benefitListStore.data.itemAt(i).get('aae013');	  		
		  		j++;			
  			}
  		}  
		benefitListStore.removeAll();
	    benefitListStore.add(listData); 
    }
    	  

