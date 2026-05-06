
	function openOpLog(){
		var tabs=top.main.tabs;
    	var aid="oplog";
    	var atitle="结算日志中心";
    	var src=contextPath+"/pages/oldagemgmt/benefitpaybalance3/MDOpLogList.jsp";
    	var tab=tabs.getItem(aid);
    	if (tab){tabs.remove(tab);}
    	top.main.addTab(atitle,aid,src);		
	}	
	
	function aae002Change(){
		var aae002 = document.all.aae002.value;
    	if(aae002.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.aae002.value = "";
    		return;
    	}
	}
	
	function doCount(){
		var aae002 = document.all.aae002.value;
		if(aae002==null || aae002==""){
			odin.alert("请先输入“业务期”！");
			return;
		}

		var benefitListStore=Ext.getCmp("griddata").store;
		if(benefitListStore.data.length == 0){
			odin.alert("请先选择项目!");
    		return;
		}
		
		if(!confirm("是否进行“结算”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
	    
	    var aaa036s = "";
	    for(i=0;i<benefitListStore.data.length;i++){ 
	    	if(i==0){
	    		aaa036s =  "('"+benefitListStore.data.itemAt(i).get('aaa036')+"'";
	    	}else{
	    		aaa036s =  aaa036s + ",'"+benefitListStore.data.itemAt(i).get('aaa036')+"'";
	    	} 	
		}
		aaa036s = aaa036s+ ")";
		
		//alert(aaa036s);
		payBalance(aae002,aaa036s,payBalanceSucc,payBalanceFail);
	}	
	
	function payBalanceSucc(response){
		odin.alert("结算完成！");
		odin.reset();
	}
	
	function payBalanceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doback(){
		var eaz035 = document.all.eaz035.value;
		if(eaz035==null || eaz035==""){
			odin.alert("请先输入“结算号”！");
			return;
		}
		if(!confirm("是否进行“回退”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		rollback(eaz035,rollbackSucc,rollbackFail);
	}	
	
	function rollbackSucc(response){
		odin.alert("回退完成！",other);
	}
	
	function other(){
		odin.reset();
	}
	
	function rollbackFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}	
		
		
	function doTransfer(){	
		var aae002 = document.all.aae002s.value;
		if(aae002==null || aae002==""){
			odin.alert("请先输入“业务期”！");
			return;
		}
		if(!confirm("是否进行“划帐”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		transfer(aae002,transferSucc,transferFail);
	}
	
	function transferSucc(){
		odin.alert("划帐完成！",other);
	}
	
	function transferFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
				/////////////添加////////////
 function doAdd(){	
 			  
 		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/batchadjust/BenefitQuery.jsp?eae003="+999,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
		if(rs){
			odin.addGridRowData('griddata',{aaa037:rs.aaa037,aaa036:rs.aaa036,aae019:0,eac062:0,eac063:0});
		}    
    	canSave=false;
 }
 function defaultSumRender(v, params, data){
	return odin.round(v,2);
	}
	
	
function doCancel(){
			odin.confirm('是否删除选中行？',showResult2,'提示');
    }  
	showResult2 = function(btn){
		if(btn=="ok"){     
			var grid=Ext.getCmp('griddata').store;
    		var records = odin.ext.getCmp('griddata').getSelectionModel().getSelections();
		} 
		
		    var count = records.length;
	    	for(var i=0;i<count;i++){
		    grid.remove(records[i]);
		
	    	}		
	}	
	
		

