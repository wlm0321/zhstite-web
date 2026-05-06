	
	function complexQuery(){
		var opperiods=document.all.opperiods.value;
		var opperiode=document.all.opperiode.value;
		var querydates=document.all.querydates.value;
		var querydatee=document.all.querydatee.value;
		var digest=document.all.digest.value;
		var functiontitle=document.all.functiontitle.value;
		var aae011=document.all.aae011.value;
		
		var where="";
		if(opperiods){
			where=where+" and ul.aae002>="+opperiods;
		}
		if(opperiode){
			where=where+" and ul.aae002<="+opperiode;
		}
		if(querydates){
			where=where+" and ul.aae036>=to_date('"+querydates+"','yyyy-mm-dd')";
		}
		if(querydatee){
			where=where+" and ul.aae036<to_date('"+querydatee+"','yyyy-mm-dd')+1";
		}
		if(digest){
			where=where+" and ul.digest like '%"+digest+"%'";
		}
		if(functiontitle){
			where=where+" and func.title like '%"+functiontitle+"%'";
		}
		if(aae011){
			where=where+" and ul.aae011='"+aae011+"'";
		}
		parent.win_complex_win.hide();
		parent.doGetAuditGridData(where);	
	}
	
	function doClose(){
		parent.win_complex_win.hide();
	}

