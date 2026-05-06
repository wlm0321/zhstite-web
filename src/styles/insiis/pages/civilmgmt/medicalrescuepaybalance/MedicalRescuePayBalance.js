	
	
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
//		payBalance(aae002,aab301,payBalanceSucc,payBalanceFail);
		odin.submit(document.all.MedicalRescuePayBalanceForm,payBalanceSucc,payBalanceFail);
	}	
	
	function payBalanceSucc(response){
		alert("结算完成！");
		odin.reset();
	}
	
	function payBalanceFail(response){
		odin.showErrorMessage(response);
		odin.reset();
	}
		

