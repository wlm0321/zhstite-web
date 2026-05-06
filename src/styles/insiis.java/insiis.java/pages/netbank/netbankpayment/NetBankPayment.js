	
	canSave = false;
	
	function doReady(e){
		e.cancel = true;
	}
	
	function eae054Change(){
		canSave = false;
	}
	
	function query(){	
		var eae054 = document.all.eae054.value;
		var aae036_b = document.all.aae036_b.value;
		var aae036_a = document.all.aae036_a.value;
		var aac003 = document.all.aac003.value;
		if(eae054 == null || eae054 == ""){
    		alert("请先选择“网银支付标志”！");
    		return;
    	}
		doQuery(eae054,aae036_b,aae036_a,aac003,doQuerySucc,doQueryFail);
	} 
	
	function doQuerySucc(response){
		var benefitListStore=Ext.getCmp("list").store;
    	var rs=new Array(response.data.length);
  		for(i=0;i<response.data.length;i++){
    		rs[i] = new Ext.data.Record(response.data[i]);
    	}
		benefitListStore.removeAll();
  		benefitListStore.add(rs);
  		
  		var eae054 = document.all.eae054.value;
  		if(eae054 == "0"){
  			canSave = true;
  		}else{
  			canSave = false;
  		}
  		
	}
	
	function doQueryFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doPay(){
	
		if(!canSave){
	 		alert("还未查询或不是待支付的信息！");
	 		return;
	 	}
	 	
	 	var benefitListStore=Ext.getCmp("list").store;
	 	var saveData = new Array(); 
	 	
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			var check = benefitListStore.data.itemAt(i).get('check');
  			if(check==true){
  				var eaz122 = benefitListStore.data.itemAt(i).get('eaz122');
  				if(eaz122==null||eaz122==""){
  					alert("表格中存在“对公对私标志”为空的项目,不能提交支付！");
  					return;
  				}
  				var eae055 = benefitListStore.data.itemAt(i).get('eae055');
  				if(eae055==null||eae055==""){
  					alert("表格中存在“所在省”为空的项目,不能提交支付！");
  					return;
  				}
  				var eae056 = benefitListStore.data.itemAt(i).get('eae056');
  				if(eae056==null||eae056==""){
  					alert("表格中存在“所在市”为空的项目,不能提交支付！");
  					return;
  				}
	  			saveData[j]={};
	  			saveData[j].ead001=benefitListStore.data.itemAt(i).get('ead001');
	  			saveData[j].eaz122=benefitListStore.data.itemAt(i).get('eaz122');
	  			saveData[j].eae055=benefitListStore.data.itemAt(i).get('eae055');
	  			saveData[j].eae056=benefitListStore.data.itemAt(i).get('eae056');
	  			saveData[j].aac003=benefitListStore.data.itemAt(i).get('aac003');
	  			j++;	
	  		}
 		}	
 		
 		if(j==0){
 			alert("请先选中要支付的信息,再点“支付”！");
	 		return;
 		}
 		
 		if(!confirm("本次支付:"+j+"人\n"+"继续操作点 “确定”")){
	      	return;
	    }	
	    
	   	var gridJsonStr = Ext.util.JSON.encode(saveData);
      	doPayByNetBank(gridJsonStr,doSuccess,dofail);	
      	
	}
	
	function doSuccess(){
		alert("支付成功！");	
		odin.reset();
	}
	
	function dofail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doDbClick(grid,rowIndex,event){
    	
    	if(!canSave){
	 		alert("还未查询或不是待支付的信息,不能修改！");
	 		return;
	 	}
    	
    	var dto = {};
    	var ds=grid.store.data;
    	
		dto.ead001=ds.itemAt(rowIndex).get("ead001");		
		dto.aaa121=ds.itemAt(rowIndex).get("aaa121");
		dto.ead014=ds.itemAt(rowIndex).get("ead014");
		dto.aae008=ds.itemAt(rowIndex).get("aae008");
		dto.aae010=ds.itemAt(rowIndex).get("aae010");
		dto.aae009=ds.itemAt(rowIndex).get("aae009");
		dto.eaz122=ds.itemAt(rowIndex).get("eaz122");
		dto.eae055=ds.itemAt(rowIndex).get("eae055");
		dto.eae056=ds.itemAt(rowIndex).get("eae056");
		
		var rs = window.showModalDialog(contextPath+"/pages/netbank/netbankpayment/AlterPayment.jsp",dto,"help:no;status:no;dialogWidth:49;dialogHeight:16");     
	
		if(rs == undefined){
    		return;
    	}   
    	
    	ds.itemAt(rowIndex).set("eaz122",rs.eaz122);
    	ds.itemAt(rowIndex).set("eae055",rs.eae055);
    	ds.itemAt(rowIndex).set("eae056",rs.eae056);
    	
	}
	
	

