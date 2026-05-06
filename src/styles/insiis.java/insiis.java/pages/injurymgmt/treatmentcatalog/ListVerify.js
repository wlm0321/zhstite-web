	var isAddOrEdit = 0; //0为新增，1为修改
	
	function query(){
		var querySQL1="select a.ake003, a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.eke039,a.eke040,a.aka063,a.aka065,a.aka052,a.aka068,a.ake004,a.aae100,a.aae011,a.aae036,a.aae013 ,a.aaa027  from kz04 a where  a.ala011='1' and  a.aae016='0' " ;
		var querySQL2="select a.ake003,a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.eke039,a.eke040,a.aka063,a.aka065,a.aka052,a.aka068,a.ake004,a.aae100,a.aae011,a.aae036,a.aae013 ,a.aaa027  from kz05 a  where a.ala011='1' and a.aae016='0' and a.aka063='400' ";
		var querySQL3="select a.ake003,a.aaz231,a.aae030,a.aae031,a.ake001,a.ake002,a.aka061,a.eke039,a.eke040,a.aka063,a.aka065,a.aka052,a.aka068,a.ake004,a.aae100,a.aae011,a.aae036,a.aae013 ,a.aaa027  from kz05 a  where a.ala011='1' and a.aae016='0' and a.aka063 not in (400) "; 
		if(document.all.seke039.value){
			querySQL1=querySQL1+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
			querySQL2=querySQL2+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
			querySQL3=querySQL3+" and a.eke039 like '%"+document.all.seke039.value.toUpperCase()+"%'";
		}
		if(document.all.seke040.value){
			querySQL1=querySQL1+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
			querySQL2=querySQL2+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
			querySQL3=querySQL3+" and a.eke040 like '%"+document.all.seke040.value.toUpperCase()+"%'";
		}
		if(document.all.ake010bg.value){
			querySQL1=querySQL1+" and to_char(a.aae036,'yyyymmdd')>='"+document.all.ake010bg.value+"'";
			querySQL2=querySQL2+" and to_char(a.aae036,'yyyymmdd')>='"+document.all.ake010bg.value+"'";
			querySQL3=querySQL3+" and to_char(a.aae036,'yyyymmdd')>='"+document.all.ake010bg.value+"'";
		}
		if(document.all.ake010ed.value){
			querySQL1=querySQL1+" and to_char(a.aae036,'yyyymmdd')<='"+document.all.ake010bg.value+"'";
			querySQL2=querySQL2+" and to_char(a.aae036,'yyyymmdd')<='"+document.all.ake010bg.value+"'";
			querySQL3=querySQL3+" and to_char(a.aae036,'yyyymmdd')<='"+document.all.ake010bg.value+"'";
		}
	 
		if(document.all.ake003.value){
			querySQL1=querySQL1+" and a.ake003='"+document.all.ake003.value+"'";
			querySQL2=querySQL2+" and a.ake003='"+document.all.ake003.value+"'";
			querySQL3=querySQL3+" and a.ake003='"+document.all.ake003.value+"'";
		}
		    var params = {};
		    if(MDParam.param1=='L10019'){//器具
		    	params.querySQL = querySQL2;
		    }else if(MDParam.param1=='L10017'){//药品
		    	params.querySQL = querySQL1;
		    }else if(MDParam.param1=='L10021'){//诊疗
		    	params.querySQL = querySQL3;
		    }
	        
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
	}
	
	 
	
 function   dodbClick(grid,rowIndex,event){
 		 var data = grid.store.data;
 		var ake003 = data.itemAt(rowIndex).get('ake003');
 		var ake001 = data.itemAt(rowIndex).get('ake001');
 		 if(ake003==1){
 		var obj ={};
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.ake003=ake003;
		obj.MDParam = MDParam;
		 
//		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medicinecatalogmgmt/MedicineCatalogMgmt_info.jsp?biaoji=1&aaz231="+aaz231,MDParam,"help:no;status:yes;dialogWidth:50;dialogHeight:43");	
		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/treatmentcatalog/MedicineCatalogMgmt_info1.jsp",obj,"help:no;status:yes;dialogWidth:51;dialogHeight:46");
 		 }else{
 		 var obj ={};
		obj.biaoji="1";
		obj.ake001=ake001;
		obj.ake003=ake003;
		obj.MDParam = MDParam;
		var rs=window.showModalDialog(contextPath+"/pages/injurymgmt/treatmentcatalog/TreatmentCatalogMgmt_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:38");	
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
	  	for(i=0;i<store.getCount();i++){
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
	  		 
			odin.getGridJsonData("grid1");	 
            odin.submit(document.InjuryListVerifyForm,doSuccess,null);  
		   } 
		// document.all.shtg.disabled=true;
	}
 
	function doSuccess(){
 		alert("审核通过");
  		document.all.shtg.disabled=false;
  		query();

  	}

