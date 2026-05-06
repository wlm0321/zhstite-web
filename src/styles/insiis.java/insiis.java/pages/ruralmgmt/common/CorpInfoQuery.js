
	window.returnValue=null;
	
	function query(){
		var querySQL="select a.aaz001,a.eab001,b.aae044,a.aab019,a.aab020,c.aaz313,a.aab022,a.aab023,a.aab030,b.aae004,b.aae005,b.aae006 from ab01 a,ae10 b,ab03 c where a.aaz001=b.aaz001 and a.aaz001=c.aaz001 and a.eab014='4'";
		//var querySQL="select a.aaz001,a.eab001,b.aae044,a.aab019,a.aab020,c.aaz313,a.aab022,a.aab023,a.aab030,b.aae004,b.aae005,b.aae006 from ab01 a,ae10 b,ab03 c where a.aaz001=b.aaz001 and a.aaz001=c.aaz001";
		if(document.all.aae044.value){
			querySQL=querySQL+" and b.aae044 like '%"+document.all.aae044.value+"%'";
		}
		if(document.all.aab019.value){
			querySQL=querySQL+" and a.aab019='"+document.all.aab019.value+"'";
		}
		if(document.all.eab009.value){
			querySQL=querySQL+" and c.aaz313='"+document.all.eab009.value+"'";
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
	

