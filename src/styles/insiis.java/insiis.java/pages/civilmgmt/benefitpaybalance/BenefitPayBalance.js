
	function openOpLog(){
		var tabs=top.main.tabs;
    	var aid="oplog";
    	var atitle="结算日志中心";
    	var src=contextPath+"/pages/civilmgmt/benefitpaybalance/MDOpLogList.jsp"; 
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
		var aab301=document.all.aab301.value;
		if(aae002==null || aae002==""){
			odin.alert("请先输入“业务期”！");
			return;
		}
		if(aab301==null || aab301==""){
			odin.alert("请先选择“所属区”！");
			return;
		}
		//判断是否有权限处理该地区的结算业务
		var  sql ="select * from (select distinct t.aaa100, t.aaa102 from (select * from aa10 "+
				"where aaa100 In ('AAB301') and aae100 = '1') t start with t.aaa102 In (Select areaid "+
				"From Sysuserarearef Where userid = '"+userid+"') connect by t.aaa102 = "+
				"PRIOR t.aaa105) a where a.aaa102='"+aab301+"'";
 		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
		if(rCount=='0'){
			alert("您没有处理"+aab301+"的结算业务的权限,\n请联系管理员处理相关业务.");
			return;
		}
		if(!confirm("是否进行“结算”?"+"\n"+"继续操作点 “确定”")){
	      	return;
	    }
		payBalance(aae002,aab301,payBalanceSucc,payBalanceFail);
	}	
	
	function payBalanceSucc(response){
		alert("结算完成！");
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
		var  sql ="select distinct a.aae002 aae002,b.eaa031 eaa031 from ac82 a, aa61 b,Ab90 c "+
				"where a.eaz035=c.eaz035 and b.eaz083=c.eaz083 and (b.eaz082=11 or b.eaz082=10) "+
				"and a.eaz035="+eaz035;

 		var params = {};
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
		if(rCount=='0'){
			alert("您所要回退的结算凭证号不存在!");
			return;
		}
		
		odin.commonQuery(params,getAc82Succ,getAc82Fail,null);
	}	
	
	function getAc82Succ(rs){
		var aae002old = rs.data.data[0].aae002;
		var aab301old = rs.data.data[0].eaa031;
//		alert(aab301old);
		var aae002dq=document.all.aae002dq.value;
		var eaz035 = document.all.eaz035.value;
//		alert(aae002old +":"+aae002dq+":"+eaz035);
		
		//判断是否有权限回退该结算凭证号的业务
		var  sql ="select * from (select distinct t.aaa100, t.aaa102 from (select * from aa10 "+
				"where aaa100 In ('AAB301') and aae100 = '1') t start with t.aaa102 In (Select areaid "+
				"From Sysuserarearef Where userid = '"+userid+"') connect by t.aaa102 = "+
				"PRIOR t.aaa105) a where a.aaa102='"+aab301old+"'";
 		var params = {};
// 		odin.alert(sql);
		params.querySQL = sql;
		params.sqlType = "SQL";
		var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
		var data = odin.ext.decode(req.responseText).data.totalCount; 
		var rCount=odin.encode(data);
//		alert(rCount);
		if(rCount=='0'){
			alert("您没有回退"+aab301old+"的结算业务的权限,\n请联系管理员处理相关业务.");
			return;
		}

		if(aae002old==aae002dq){
			if(!confirm("是否进行“回退”?"+"\n"+"继续操作点 “确定”")){
		      	return;
		    }
//		    alert("可以进入回退!");
//		    return;
			rollback(eaz035,rollbackSucc,rollbackFail);
 		}else{
 			alert("当前业务期:"+aae002dq+"\n回退业务期:"+aae002old+"\n您所要回退的结算业务已过业务期!");
 			return;
 		}
	}
	
	function getAc82Fail(rs){
		alert("您所要回退的结算凭证号不存在!");
		return;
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
	
		

