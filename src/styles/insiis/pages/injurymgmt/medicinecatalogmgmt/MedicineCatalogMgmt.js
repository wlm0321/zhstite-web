	var isAddOrEdit = 0; //0为新增，1为修改
	function query(){
		var querySQL="select a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.eke039,a.eke040,a.aka063,a.aka070,a.aka074 ,a.aka052,a.aka068,a.ake004,a.eke001,a.aae100,a.eke003,a.eke004,a.eke005,a.aae011,a.aae036,a.aae013 from ka02 a where a.ala011='1' and a.aae016='1'  ";
		if(document.all.sake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			querySQL=querySQL+" and a.ake001='"+document.all.sake001.value+"'";
		}
		if(document.all.sake002.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			querySQL=querySQL+" and a.ake002 like '%"+document.all.sake002.value+"%'";
		}
		if(document.all.saka061.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			querySQL=querySQL+" and a.aka061 like '%"+document.all.saka061.value+"%'";
		}
		if(document.all.seke039.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			querySQL=querySQL+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
		}
		if(document.all.seke040.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			querySQL=querySQL+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
		}
		if(document.all.saka065.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
			querySQL=querySQL+" and a.aka065='"+document.all.saka065.value+"'";
		}
//		if(document.all.sybz.value=='0'){
//			querySQL=querySQL+" and a.aka022='1'";
//		}
//		if(document.all.sybz.value=='1'){
//			querySQL=querySQL+" and a.aja006='1'";
//		}
//		if(document.all.sybz.value=='2'){
//			querySQL=querySQL+" and a.ala011='1'";
//		}
//		if(document.all.sybz.value=='3'){
//			querySQL=querySQL+" and a.aka033='1' order by ake001";
//		}
		odin.loadPageGridWithQueryParams("queryList",{querySQL:querySQL,sqlType:"SQL"});
	}
	
	function doRDbClick(grid,rowIndex,e){	
		var ds=grid.store.data;    	
		ake001=ds.itemAt(rowIndex).get("ake001");
		var obj ={};
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.MDParam = MDParam;
 		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:51;dialogHeight:46");
	 if(rs){
	  //	query();
	  }
	}
	
	function doAdd(){	
		var obj ={};
		obj.biaoji="0";
		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",MDParam,"help:no;status:yes;dialogWidth:51;dialogHeight:46");	
	 if(rs){
	  //	query();
	  }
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
		obj.ake001=ake001;  
		
		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:51;dialogHeight:46");	
	  if(rs){
	 // 	query();
	  }
	}
	
	function expMyExcel(){
	   expExcel("queryList");
	}

