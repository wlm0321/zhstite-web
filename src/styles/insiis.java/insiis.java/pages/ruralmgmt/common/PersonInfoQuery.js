
	window.returnValue=null;
	
	function query(){
		var querySQL="select a.aac001,a.eac001,a.aac003,a.aac004,a.aac006,b.aae044 from ac01 a,ae10 b,acn1 c,ab01 d where a.aac001=c.aac001 and c.aae140='14' and c.aaz001=b.aaz001 and c.aaz001=d.aaz001";
		if(document.all.eac001.value){
			querySQL=querySQL+" and a.eac001='"+document.all.eac001.value+"'";
		}
		if(document.all.aac003.value){
			querySQL=querySQL+" and a.aac003 like '%"+document.all.aac003.value+"%'";
		}
		if(document.all.aac004.value){
			querySQL=querySQL+" and a.aac004='"+document.all.aac004.value+"'";
		}
		if(document.all.aac006.value){
			var aac006 = document.all.aac006.value;
			var aac006s = aac006.replace("-","");
			aac006 = aac006s.replace("-","");
			querySQL=querySQL+" and a.aac006="+aac006;
		}
		if(document.all.eab001.value){
			querySQL=querySQL+" and d.eab001='"+document.all.eab001.value+"'";
		}
		if(document.all.aae044.value){
			querySQL=querySQL+" and b.aae044 like '%"+document.all.aae044.value+"%'";
		}
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doDbClick(){
		var grid=Ext.getCmp('queryList');
		var record=grid.getSelectionModel().getSelections()[0];
		if(record){
			window.returnValue=record.data;
		}else{
			window.returnValue=null;
		}
		window.close();
	}
	
	function cancel(){
		window.returnValue=null;
		window.close();
	}
	
	function aac006Change(obj){
		var aac006 = document.all.aac006.value;
        if(aac006 == null || aac006 == ""){
    		return; 
    	}
    	if(controlDate(obj,aac006.length) == false){
    		document.all.aac006.value = "";
    		return;
    	}
	}	
	
	function openCopInfoQuery(){
		
		var rs=window.showModalDialog(contextPath+"/pages/ruralmgmt/common/CorpInfoQuery.jsp",null,"help:no;status:no;dialogWidth:50;dialogHeight:30");
		if(rs){
			document.all.eab001.value=rs.eab001;
			eab001Change();
		}
	
	}
	
	function eab001Change(){
		var eab001 = document.all.eab001.value;
		if(eab001==null||eab001==""){
			return;
		}
		corpInfoSearch(eab001,corpInfoSearchSucc,corpInfoSearchFail);
	}
	
	function corpInfoSearchSucc(response){
		document.all.aae044.value=response.data.aae044;
	}
	
	function corpInfoSearchFail(response){
   		odin.showErrorMessage(response);
		document.all.eab001.value="";
		document.all.aae044.value="";
    }
	

