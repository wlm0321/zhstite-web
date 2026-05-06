	  
	var canSave = false;
	
	function openPersonInfoQuery(){
		var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/PersonInfoQuery.jsp",null,"help:no;status:no;dialogWidth:50;dialogHeight:35");
		if(rs){
			document.all.eac001.value=rs.eac001;
			eac001Change();
		}
	}    
	
	function eac001Change(){
		var eac001 = document.all.eac001.value;
		if(eac001==null||eac001==""){
			return;
		}
		personInfoSearch(eac001,personInfoSearchSucc,personInfoSearchFail);
		
	}
	
	function personInfoSearchSucc(response){
		//人员ID
		document.all.aac001.value = response.data.aac001;
		document.all.aaz001.value = "";
	}
	
	function personInfoSearchFail(response){
   		odin.showErrorMessage(response);
   		document.all.aac001.value = "";
   		document.all.eac001.value = ""; 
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
		document.all.aae044.value = response.data.aae044;
		document.all.aaz001.value = response.data.aaz001;
		document.all.aac001.value = ""; 
	}
	
	function corpInfoSearchFail(response){
   		odin.showErrorMessage(response);
		document.all.eab001.value = "";
		document.all.aae044.value = "";
		document.all.aaz001.value = "";
    }
 	
	function doQuery(){
		var aaz001 = document.all.aaz001.value;
		var aac001 = document.all.aac001.value;
		if(aaz001 != null && aaz001 != ""){
    		loadBasicMessage(aaz001,loadBasicSucc,loadBasicFail);
    		return;
    	}
    	if(aac001 != null && aac001 != ""){	
    		loadBasicMessage1(aac001,loadBasicSucc,loadBasicFail);
    		return;
    	}
    	else{
    		alert("必须先输入“单位编码”或“社保编码”！");
    		return;
    	}	
	} 
	
	function loadBasicFail(response){
		odin.showErrorMessage(response);	
	}
	
	function loadBasicSucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		canSave = true;	
	}
	
	function save(){
    	if(!canSave){
			alert("请先查询,选中后再保存！");
			return;
		}
		
		var benefitListStore=Ext.getCmp("list").store;
    	
		var j=0;
		var listData = new Array();
		for(i=0;i<benefitListStore.data.length;i++){  
  			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				listData[j]={};
  				listData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
  				j++;
  			}
  		}  
  		
  		if(j == 0){
  			alert("请先选中后再保存！");
			return;
  		}	
		
        var gridJsonStr = Ext.util.JSON.encode(listData);
        document.all.itemsData.value = gridJsonStr;
		
		if(!confirm("本次共注销:"+j+"人"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }	
	    
    	odin.submit(ruralLogoutForm,doSuccess,doFail);		
    }
	
	/**
	 * 保存成功之后的回调函数
	 */
	function doSuccess(){
  		alert("人员注销成功！");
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
    
    function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}
    
    
	
    

