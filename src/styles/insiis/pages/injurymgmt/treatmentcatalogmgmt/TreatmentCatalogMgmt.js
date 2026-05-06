	var isAddOrEdit = 0; //0为新增，1为修改
	
	function query(){
		var querySQL="select a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.eke039,a.eke040,a.aka063,a.aka065,a.aka052,a.aka068,a.ake004,a.aae100,a.aae011,a.aae036,a.aae013 ,a.aaa027  from ka03 a where a.aka063='400' and a.ala011='1' ";
		if(document.all.sake001.value){
			querySQL=querySQL+" and a.ake001='"+document.all.sake001.value+"'";
		}
		if(document.all.sake002.value){
			querySQL=querySQL+" and a.ake002 like '%"+document.all.sake002.value+"%'";
		}
		 
		if(document.all.seke039.value){
			querySQL=querySQL+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
		}
		if(document.all.seke040.value){
			querySQL=querySQL+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
		}
		if(document.all.saka065.value){
			querySQL=querySQL+" and a.aka065='"+document.all.saka065.value+"'";
		}
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doRDbClick(grid,rowIndex,e){	
		
		var ds=grid.store.data;    	
		ake001=ds.itemAt(rowIndex).get("ake001");
		var obj ={};
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
	}
	 
	function doAdd(){	
		var obj ={};
		obj.biaoji="0";
		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",MDParam,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
	}
		function openToStop(stop,params,record,rowIndex){
		 
		var row= rowIndex;
		 
      return	"<a href='javascript:showDetail("+row+")'>停用药品</a>";		
	}
	function showDetail(row){
	var grid1Store=Ext.getCmp("queryList").store;
	var ake001= grid1Store.data.itemAt(row).get("ake001");;
		var obj ={};	
		obj.biaoji="-1";//停止
		obj.MDParam = MDParam;
		 obj.ake001= ake001;
		
	var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/treatmentcatalogmgmt/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
	  if(rs){
	 // 	query();
	  }
	}

