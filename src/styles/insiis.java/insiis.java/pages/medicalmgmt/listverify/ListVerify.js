	var isAddOrEdit = 0; //0为新增，1为修改
	
	function query(){
		var querySQL1="select a.ake003, a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.eke039,a.eke040,a.aka063,a.aka065,a.aka052,a.aka068,a.ake004,a.aae100,a.aae011,a.aae036,a.aae013 ,a.aaa027 ,a.aae014,to_char(a.aae015,'YYYY-mm-dd') aae015,a.aaz308,a.eke013,a.aka070,a.aka074 ,null aka060,null aka073,null aka085,null aka086,null aka087,a.aae016  from kz04 a where  1=1 " ;
		var querySQL2=" union all select a.ake003,a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.eke039,a.eke040,a.aka063,a.aka065,a.aka052,a.aka068,a.ake004,a.aae100,a.aae011,a.aae036,a.aae013 ,a.aaa027,a.aae014,to_char(a.aae015,'YYYY-mm-dd') aae015,a.aaz308,a.eke013,null aka070,    null aka074  ,a.aka060,a.aka073,a.aka085,a.aka086,a.aka087,a.aae016   from kz05 a  where  1=1 ";
	 
		if(document.all.seke039.value){
			querySQL1=querySQL1+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
			querySQL2=querySQL2+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
		}
		if(document.all.seke040.value){
			querySQL1=querySQL1+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
			querySQL2=querySQL2+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
		}
		if(document.all.ake010bg.value){
			 
			 querySQL1=querySQL1+" and to_char(a.aae036,'yyyymmdd')>='"+document.all.ake010bg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "") +"'";
			querySQL2=querySQL2+" and to_char(a.aae036,'yyyymmdd')>='"+document.all.ake010bg.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "") +"'";
		}
		if(document.all.ake010ed.value){
			querySQL1=querySQL1+" and to_char(a.aae036,'yyyymmdd')<='"+document.all.ake010ed.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "")+"'";
			querySQL2=querySQL2+" and to_char(a.aae036,'yyyymmdd')<='"+document.all.ake010ed.value.replace(/\s|\-/g, "").replace(/(^\s*)|(\s*$)/g, "")+"'";
		}
	 
		if(document.all.ake003.value){
			querySQL1=querySQL1+" and a.ake003='"+document.all.ake003.value+"'";
			querySQL2=querySQL2+" and a.ake003='"+document.all.ake003.value+"'";
		}
			if(document.all.aae016.value){
			querySQL1=querySQL1+" and a.aae016='"+document.all.aae016.value+"'";
			querySQL2=querySQL2+" and a.aae016='"+document.all.aae016.value+"'";
		}
		       
		       
		            var params = {};
	        params.querySQL = querySQL1+querySQL2;
	        params.sqlType = "SQL";
//	        odin.alert(params.querySQL);
	        odin.loadPageGridWithQueryParams('grid1', params);
	    //    document.all.seke039.value=querySQL1+querySQL2;
	}
	
	 
	
 function   dodbClick(grid,rowIndex,event){
 		 var data = grid.store.data;
 		var ake003 = data.itemAt(rowIndex).get('ake003');
 		var ake001 = data.itemAt(rowIndex).get('ake001');
 			var aaz308 = data.itemAt(rowIndex).get('aaz308');
 		 if(ake003==1){
 		var obj ={};
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.aaz308=aaz308;
		obj.ake003=ake003;
		obj.MDParam = MDParam;
		 
//		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info.jsp?biaoji=1&aaz231="+aaz231,MDParam,"help:no;status:yes;dialogWidth:50;dialogHeight:43");	
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/listverify/MedicineCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:52;dialogHeight:46");
 		 }else{
 		 var obj ={};
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.aaz308=aaz308;
		obj.ake003=ake003;
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/listverify/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
 		 }
 }
	
	
	function doTime(obj){
		var thisTime = obj.value.replace(/-/g,"");
		if(thisTime==""){
			obj.value="";
		}else{
			obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
		}	
	}
	function doAae031(obj){
		doTime(obj);
		if(obj.value==""){
			return false;
		}
		if(obj.value<document.all.ake010bg.value){
			alert("开始时间不能大于结束时间！");
			obj.value="";
		}
	}
	function doTab(obj){
		if(window.event.keyCode == "0x09"){
			doTime(obj);
		}
	}
	
		function save(){
  			
  			 
		document.all.flag.value="1";
		 
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  //	 var change = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	          if( rs.get('aae016')!=0){
	  	   	alert("记录中包含已审核过记录，不允许重复审核");
	  	   	return;
	  	   } 
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		 
			odin.getGridJsonData("grid1");	 
            odin.submit(document.ListVerifyForm,doSuccess,null);  
		   } 
		// document.all.shtg.disabled=true;
	}
 
	function doSuccess(){
 		alert("操作成功");
  		document.all.shtg.disabled=false;
  		query();

  	}
  function 	saveNo(){
  			
  			 
		document.all.flag.value="-1";
		 
		var store = odin.ext.getCmp('grid1').store;
	  	var isCheck = false;
	  //	var change = false;
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	   if( rs.get('aae016')!=0){
	  	   	alert("记录中包含已审核过记录，不允许重复审核");
	  	   	return;
	  	   }   
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		 
			odin.getGridJsonData("grid1");	 
            odin.submit(document.ListVerifyForm,doSuccess,null);  
		   } 
  }

