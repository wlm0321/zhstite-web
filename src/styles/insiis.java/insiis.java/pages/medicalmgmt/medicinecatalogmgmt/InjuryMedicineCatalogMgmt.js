	var isAddOrEdit = 0; //0为新增，1为修改
	
	function query(){
		var querySQL="select a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.aka020,a.aka021,a.aka065,a.aka070,a.aka074,a.aka052,a.aka068,a.ake004,a.eke001,a.aae100,a.eke003,a.eke004,a.eke005,a.aae011,a.aae036,a.aae013 from ka02 a where 1=1 ";
		if(document.all.sake001.value){
			querySQL=querySQL+" and a.ake001='"+document.all.sake001.value+"'";
		}
		if(document.all.sake002.value){
			querySQL=querySQL+" and a.ake002 like '%"+document.all.sake002.value+"%'";
		}
		if(document.all.saka061.value){
			querySQL=querySQL+" and a.aka061 '%"+document.all.saka061.value+"%'";
		}
		if(document.all.saka020.value){
			querySQL=querySQL+" and a.aka020 like '%"+document.all.saka020.value.toUpperCase()+"%'";
		}
		if(document.all.saka021.value){
			querySQL=querySQL+" and a.aka021 like '%"+document.all.saka021.value.toUpperCase()+"%'";
		}
		if(document.all.saka065.value){
			querySQL=querySQL+" and a.aka065='"+document.all.saka065.value+"'";
		}
		if(document.all.aka022.value){
			querySQL=querySQL+" and a.aka022='"+document.all.aka022.value+"'";
		}
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doRDbClick(grid,rowIndex,e){	
		
		var ds=grid.store.data;    	
		aaz231=ds.itemAt(rowIndex).get("aaz231");
		//try{
		//	document.frames('iframe_window').doInitWin();
		//}catch(e){
			//alert(e.message);
		//}
		//odin.ext.getCmp('window').show(odin.ext.getCmp('window'));
		var obj ={};
		obj.biaoji="1";
		obj.aaz231=aaz231;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/InjuryMedicineCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:43");	
	}
	
	function doAdd(){	
		var obj ={};
		obj.biaoji="0";
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/InjuryMedicineCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:43");	
	}
	
	function expMyExcel(){
	   expExcel("queryList");
	}

