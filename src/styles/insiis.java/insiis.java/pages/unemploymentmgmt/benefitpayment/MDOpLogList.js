	var SQL="select a.aae002,a.eaa026,a.aae030,a.aae031,a.ead025,a.ead026 ";
	SQL=SQL+"from jcb2 a where 1=1 ";
	
	
	function simpleQuery(){
		//alert(SysParam.pyym);
		var where=" and a.aae002="+SysParam.opym;
		queryLog(where);
	}
	
	function simpleQueryByDate(){
		var where="";
		var opperiods=document.all.opperiods.value;
		var opperiode=document.all.opperiode.value;
		
		if(opperiods){
			where=where+" and a.aae002>="+opperiods;
		}
		
		if(opperiode){
			where=where+" and a.aae002<="+opperiode;
		}
		
		queryLog(where);
	}
	
	function queryLog(where){
		var querySQL=SQL+where+" order by a.aae030 desc";
		odin.loadPageGridWithQueryParams("opLogList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function opperiodsChange(){
		var opperiods = document.all.opperiods.value;
    	if(opperiods !="" && opperiods.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.opperiods.value = "";
    		return;
    	}
	}
	
	function opperiodeChange(){
		var opperiode = document.all.opperiode.value;
    	if(opperiode !="" && opperiode.length != 6){
    		odin.alert("请输入正确格式的时间！例如：200805");
    		document.all.opperiode.value = "";
    		return;
    	}
	}
	
	function renderEad026(value, params, record, rowIndex, colIndex, ds){
    	return "<font color='#009933'><a style='text-decoration:none' href='javascript:void(0);' title='"+value+"'>"+value+"</a></font>";
	}
	

