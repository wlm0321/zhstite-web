	
	canSave = false;
	
	function doReady(e){
		e.cancel = true;
	}
	
	function query(){
		var aae036_b = document.all.aae036_b.value;
		var aae036_a = document.all.aae036_a.value;
		doQuery(aae036_b,aae036_a,doQuerySucc,doQueryFail);
	} 
	
	function doQuerySucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		canSave = true;
	}
	
	function doQueryFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doPay(){
	
		if(!canSave){
	 		alert("请先点击“查询”！");
	 		return;
	 	}
	 	
	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var eaz111 = benefitListStore.data.itemAt(i).get('eaz111');
  				if(eaz111==null||eaz111==""){
  					alert("表格中存在“银行交易packageid”为空的项目,不能提交查询！");
  					return;
  				}
  				var eaz112 = benefitListStore.data.itemAt(i).get('eaz112');
  				if(eaz112==null||eaz112==""){
  					alert("表格中存在“银行交易流水号”为空的项目,不能提交查询！");
  					return;
  				}
	  			saveData[j]={};
	  			saveData[j].ead001=benefitListStore.data.itemAt(i).get('ead001');
	  			saveData[j].eaz111=benefitListStore.data.itemAt(i).get('eaz111');
	  			saveData[j].eaz112=benefitListStore.data.itemAt(i).get('eaz112');
	  			j++;	
	  		}
 		}	
 		
 		if(j==0){
 			alert("请先选中要提交查询的信息,再点“联机查询”！");
	 		return;
 		}
 		
 		if(!confirm("本次联机查询:"+j+"人\n"+"继续操作点 “确定”")){
	      	return;
	    }	
	    
	   	var gridJsonStr = Ext.util.JSON.encode(saveData);
      	doQueryByNetBank(gridJsonStr,doSuccess,dofail);	
      	
	}
	
	function doSuccess(){
		alert("联机查询成功！");	
		odin.reset();
	}
	
	function dofail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	

