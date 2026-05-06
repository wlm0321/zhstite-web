	
	var SQL="select b.eaa031 aab301,a.eaz083,a.aae002,to_char(a.aae030,'yyyy-mm-dd hh24:mi:ss') aae030,to_char(a.aae031,'yyyy-mm-dd hh24:mi:ss') aae031,c.eaa026,a.ead025,nvl(a.ead026,' ') ead026,a.eaz035 ";
	SQL=SQL+"from Ab90 a,Aa61 b,Aa60 c where a.eaz083=b.eaz083 and (b.eaz082=11 or b.eaz082=10) and b.eaz082=c.eaz082 ";
	
	function simpleQuery(){
		//alert(SysParam.pyym);
//		odin.alert(userid);
		var area=" and b.eaa031 in (select aaa102 from (select distinct t.aaa100, t.aaa102 from (select * from aa10 "+
				"where aaa100 In ('AAB301') and aae100 = '1') t start with t.aaa102 In (Select areaid "+
				"From Sysuserarearef Where userid = '"+userid+"')connect by t.aaa102 = PRIOR t.aaa105))";
//		odin.alert(area);
		var where=" and b.aae002="+SysParam.pyym + area;
		//alert(where);
		queryLog(where);
	}
	
	function simpleQueryByDate(){
		var where="";
		var opperiods=document.all.opperiods.value;
		var opperiode=document.all.opperiode.value;
		
		if(opperiods){
			where=where+" and b.aae002>="+opperiods;
		}
		if(opperiode){
			where=where+" and b.aae002<="+opperiode;
		}
		
		queryLog(where);
	}
	
	function queryLog(where){
		var querySQL=SQL+where+" order by a.aae030 desc";
//		odin.alert(querySQL);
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
	

