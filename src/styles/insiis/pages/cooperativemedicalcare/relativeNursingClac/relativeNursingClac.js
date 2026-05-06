
	function openOpLog(){
		var tabs=top.main.tabs;
    	var aid="oplog";
    	var atitle="结算日志中心";
    	var src=contextPath+"/pages/cooperativemedicalcare/relativeNursingClac/MDOpLogList.jsp";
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
		if(!confirm("是否进行“结算”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		payBalance(aae002,payBalanceSucc,payBalanceFail);
	}	
	
	function payBalanceSucc(response){
		odin.alert("结算完成！");
		//odin.reset();
		checkData(document.all.aae002.value,checkDataSucc,null);
	}
	//function checkData1(){
	//	checkData(document.all.aae002.value,checkDataSucc,null);
	//}
	function checkDataSucc(response){
		if(response.data){
			alert(response.data);
		}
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
		
	
		

