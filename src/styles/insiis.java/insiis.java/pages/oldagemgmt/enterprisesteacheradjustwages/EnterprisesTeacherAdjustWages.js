
	function openOpLog(){
		var tabs=top.main.tabs;
    	var aid="oplog";
    	var atitle="结算日志中心";
    	var src=contextPath+"/pages/oldagemgmt/benefitpaybalance1/MDOpLogList.jsp";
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

		var benefitListStore=Ext.getCmp("grid2").store;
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
 		
 		var rs = window.showModalDialog(contextPath+"/pages/oldagemgmt/enterprisesteacheradjustwages/BenefitQuery.jsp?eae003="+999,null,"help:no;status:no;dialogWidth:32;dialogHeight:22");	
		if(rs){
			odin.addGridRowData('grid2',{aaa037:rs.aaa037,aaa036:rs.aaa036,aae019:0,eac062:0,eac063:0});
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
			var grid=Ext.getCmp('grid2').store;
    		var records = odin.ext.getCmp('grid2').getSelectionModel().getSelections();
		} 
		
		    var count = records.length;
	    	for(var i=0;i<count;i++){
		    grid.remove(records[i]);
		
	    	}		
	}
	
//	function getSuccess(response){
//		alert("aaaaaaa");
//		if(response.data != null && response.data.length != 0){
//			alert("有数据");
//		}else{
//			alert("无国企职教幼教人员");
//		}
//	}
//	
//	function getFail(response){
//		odin.showErrorMessage();
//	}	
	
	function query1 (){
		var querySQL=" Select b.aac001,a.eac001,a.aae135,a.aac003,a.aac004,c.eic029,c.eic032,c.aac014,c.eic026,c.eic009"
											+" From Ac01 a, Ic10 b, Ic17 c "
											+" Where b.Eic028 = '1' "
												+" And a.Aac001 = b.Aac001 "
												+" And b.Aac001 = c.Aac001 ";
			
		odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function clear(){
		odin.reset();
	}	
	
	function save(){
//		var grid=Ext.getCmp('grid2').store;
//    		var records = odin.ext.getCmp('grid2').getSelectionModel().getSelections();
//   var count = records.length;
//   alert(count);
		odin.getGridJsonData("grid2");   
		odin.submit(document.EnterprisesTeacherAdjustWagesForm,doSuccess,doFail);
	}
	function doSuccess(){
		alert("成功");
		clear();
	}
	function doFail(response){
		odin.showErrorMessage();
		clear();
	}

