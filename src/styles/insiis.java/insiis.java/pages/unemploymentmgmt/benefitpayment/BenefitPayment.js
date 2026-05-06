
	function openOpLog(){
		var tabs=top.main.tabs;
    	var aid="oplog";
    	var atitle="结算日志中心";
    	var src=contextPath+"/pages/unemploymentmgmt/benefitpayment/MDOpLogList.jsp";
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
//	结算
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
		alert("结算完成！");
	}
	
	function payBalanceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
	
	function doback(){
		var aae002c = document.all.aae002c.value;
		if(aae002c==null || aae002c==""){
			odin.alert("请先输入“业务年月”！");
			return;
		}
		if(!confirm("是否进行“回退”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		rollback(aae002c,rollbackSucc,rollbackFail);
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
	//生成数据	
	function doCounts(){
		var aae002s=document.all.aae002s.value;
		dochanges(aae002s,doCountsSucc,doCountsFail);
	}
	function doCountsSucc(){
		alert("生成成功");
	}
	function doCountsFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
		

