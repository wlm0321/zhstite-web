
	var canSave = false; 
	
	function doReady(e){
        var column = e.column;
       	if(column == 1){
       		e.cancel = true;
       	}
	}

	function doQuery(){
		var aae002 = document.all.aae002.value;		
		if(aae002 == null || aae002 == ""){
    		alert("暂停办理年月不能为空！");
    		return;
    	}	
		loadBasicMessage(aae002,loadBasicMessageSucc,loadBasicMessageFail);
	}

	function loadBasicMessageFail(response){
		odin.showErrorMessage(response);
	}

	function loadBasicMessageSucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    		rs[i].data.check = true;//选择
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);	
  		canSave = true;
	}
	

	function save(){	
		if(!canSave){
	 		alert("请先查询人员信息！");
	 		return;
	 	}
	 	var eac059 = document.all.eac059.value;		
		if(eac059 == null || eac059 == ""){
    		alert("待遇变动类型不能为空！");
    		return;
    	}
		var eac060 = document.all.eac060.value;		
		if(eac060 == null || eac060 == ""){
    		alert("待遇变动原因不能为空！");
    		return;
    	}
    	
    	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
	  			saveData[j]={};
	  			saveData[j].aac001=benefitListStore.data.itemAt(i).get('aac001');
		  		saveData[j].aaz001=benefitListStore.data.itemAt(i).get('aaz001');
		  		saveData[j].aaz159=benefitListStore.data.itemAt(i).get('aaz159');
	  			j++;	
	  		}
 		}	
 		if(j==0){
 			alert("列表中没有选中项,不用保存！");
    		return;
 		}
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.saveData.value = gridJsonStr;
 		odin.submit(benefitPauseDisposeForm,doSuccess,null);
	}

	function doSuccess(){
		alert("保存成功！");
		odin.reset();
	}
	
	function eac059Change(){
		var eac059 = document.all.eac059.value;	
		if(eac059 == null || eac059 == ""){
    		return;
    	}
    	odin.setSelectValue("eac060","");
		var filter = "aaa105='"+eac059+"'";
		odin.loadDataForSelectStore('eac060','EAC060',null,filter);
		
	}
	
	function doClick(grid,rowIndex,e){
		
		var benefitListStore=Ext.getCmp("list").store;
		var aac001 = benefitListStore.data.itemAt(rowIndex).get('aac001');
		
		var tabs=top.main.tabs;
    	var aid="4028c7be16f518780116f51fe87f0006";  	   
  		var tab=tabs.getItem(aid);
  		if (tab){
  			tabs.remove(tab);
  		}
    	odin.loadPageInTab("4028c7be16f518780116f51fe87f0006","/pages/insuredmgmt/archivequery/OpenArchiveQueryAction.do?aac001="+aac001+"",false,"");

	}
	



