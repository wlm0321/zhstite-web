	
//	var obj = window.dialogArguments;
//	var aae001;
	var aac001; 
	var aae001;
	var tab;
	
	Ext.onReady(function(){
	    var sysTime = SysParam.sysdate;
	    aac001 = document.all.aac001.value;
	    aae001 = sysTime.format('Y');
	    document.all.aae001.value = sysTime.format('Y');
	    document.all.eke004.value = sysTime.format('Y');
	    if(aac001!=null&&aac001!=""){
			getPersonAccountInfo(aac001,aae001,getMedicalAccountInfosSuccess,getMedicalAccountInfosFail,null,null);
		}
	});
	function getMedicalAccountInfos(){
		aac001 = document.all.aac001.value; 	
		aae001 = document.all.aae001.value;
		if(aac001!=null&&aac001!=""){
			getPersonAccountInfo(aac001,aae001,getMedicalAccountInfosSuccess,getMedicalAccountInfosFail,null,null);
		}
	}
	function getMedicalAccountInfo(){
		var eke004 = document.all.eke004.value;
		var aac001 = document.all.aac001.value;
		var aae001 = eke004;
		var aa = document.all.aae036end.value;
    	var aae036end;
    	var aae036beg;
    	if(aa!=""){
        	var bb = aa.split('-');
        	aae036end = bb[0] + bb[1] + bb[2];
    	}
    	var aaa = document.all.aae036beg.value;
    	if(aaa!=""){
        	var bbb = aaa.split('-');
        	aae036beg = bbb[0] + bbb[1] + bbb[2];
    	}
//    	var dto = {};
//    	dto.aac001 = aac001;
//    	dto.aae001 = aae001;
//    	dto.aae036beg = aae036beg;
//    	dto.aae036end = aae036end;
    	if(aac001!=null&&aac001!=""){
			//getAccountDetailInfo(dto,getAccountDetailInfoSuccess,getAccountDetailInfoFail,null,null);
			 var sql;var sql1;var sql2;var sql3;var sql4;
			 hql = "select t.aac001,t.aae001,t.aae140,t.aaa097,t.aae019+t.eke078 gzszje,t.aae019,t.eke078,t.eke011+t.eke076 szbeg,t.eke012+t.eke077 szend,t.eke011,t.eke012,t.eke076,t.eke077," +
				"t.aae011,to_char(t.aae036,'yyyy-MM-dd hh24:mi:ss') aae036,t.aae013  from ac59 t where t.aac001 = '"+aac001+"'";
				if(aae001!=null&&aae001!=""){
					sql1 = " and t.aae001 = '"+aae001+"'";
				}else{
					sql1 = "";
				}
				if(aae036beg!=null&&aae036beg!=""){
					sql2 = " and to_char(t.aae036,'yyyymmdd') >= '"+aae036beg+"'";
				}else{
					sql2 = "";
				}
				if(aae036end!=null&&aae036end!=""){
					sql3 = " and to_char(t.aae036,'yyyymmdd') <= '"+aae036end+"'";
				}else{
					sql3 = "";
				}
				sql4 = " order by aae036 desc";
				sql = hql + sql1 + sql2 + sql3 + sql4;
				var params = {};
			    params.querySQL = sql;
//			    document.all.aae001.value = sql;
			    params.sqlType = "SQL";
			    odin.loadPageGridWithQueryParams('ac59', params);
				
    	}
	}
	
	 function change(tabPanel,newTab,currentTab){
    	if(newTab.getId()=="tab2"){
        	getMedicalAccountInfo();
        }
	 }
	function getMedicalAccountInfosSuccess(response){
		var sum;
		var summ;
  		var grid1Store=Ext.getCmp("ac58").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  				grid1Data[i].data.aae001=(response.data[i])[0];	
  			    grid1Data[i].data.eae020=(response.data[i])[1];
  			    grid1Data[i].data.ekb029=(response.data[i])[2];
  				grid1Data[i].data.ekb028=(response.data[i])[3];
  				grid1Data[i].data.mzyf=  (response.data[i])[4];
  				grid1Data[i].data.sjzh=  (response.data[i])[5];
  				grid1Data[i].data.ydzrje=(response.data[i])[6];
  		 	    grid1Data[i].data.ekb030=(response.data[i])[7];
  		     	grid1Data[i].data.ekb031=(response.data[i])[8];	
  		     	grid1Data[i].data.dnzhye=(response.data[i])[9];	
  		    	grid1Data[i].data.lnzhye=(response.data[i])[10];	
  			 	grid1Data[i].data.hjhr=(response.data[i])[11];	
  	            grid1Data[i].data.hjzf=(response.data[i])[12];	
  			    grid1Data[i].data.aaaaaa=(response.data[i])[13];	   
  	            grid1Data[i].data.aae140=(response.data[i])[16];
  			    grid1Data[i].data.eke132=(response.data[i])[17];
  			    	var params = {};
  		if(document.all.aae001.value==SysParam.sysdate.format('Y') 	){
  			params.querySQL = " select akc021 from kc51 where aac001="+document.all.aac001.value +" and aae030<="+SysParam.sysdate.format('Ymd') +" and nvl(aae031,99999999)>="+SysParam.sysdate.format('Ymd');
		
  		}else{
  			//alert(document.all.aae001.value);
  	  params.querySQL = " select akc021 from kc51 where   ekz004= (select max(ekz004) from kc51  where  aac001="+document.all.aac001.value +" and subStr(aae030,0,4)="+(response.data[i])[0]+ ")" ;
	
  		}	
  		
	
	    params.sqlType = "SQL";
	    var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	    var data = odin.ext.decode(req.responseText).data.data;   
    	var akc021="";
    	if(data!=null&&data.length>0){
    		selectData = new Array(data.length);
    	akc021=	data[0].akc021;
    	//	alert();
    	//	odin.setSelectValue("eae055",data[0].aaa105);   		 
    	}	
  			 //alert(akc021);
  			if(akc021=='11'||akc021=='12'||akc021=='15'||akc021=='16'||akc021=='17'||akc021=='18'||
  			   akc021=='21'||akc021=='22'||akc021=='25'||akc021=='26'||akc021=='27'||akc021=='28'||akc021=='35'||akc021=='36'||
               akc021=='81'||akc021=='82'||akc021=='85'||akc021=='86'||akc021=='87'||akc021=='88'||
               akc021=='91'||akc021=='92'||akc021=='95'||akc021=='96'||akc021=='97'||akc021=='98'){
  			 grid1Data[i].data.xnzh=  odin.round(grid1Data[i].data.ekb028-grid1Data[i].data.sjzh ,2);
  		
  			}else{
  				  grid1Data[i].data.xnzh=0;
  			}
  			    
  		
  			grid1Data[i].data.zczhje=(response.data[i])[14];
  			grid1Data[i].data.qtzhje=(response.data[i])[15];
  			
  		
  		
  			
  			
  		//	grid1Data[i].data.bnsyje=(response.data[i])[9];	
  			
  			 
  			sum=(response.data[i])[1];
  			summ+=sum;
  			//document.getElementById("citymoney").innerText = sum;
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
  	 
	function getMedicalAccountInfosFail(){
		//alert("查询无记录！");
	}
//	function beforTabChange(tabPanel,newTab,currentTab){
//		if(newTab.getId()=="tab2"){
//        	if(aac001!=null&&aac001!=""){
//        		getAccountDetailInfo(aac001,aae001,getAccountDetailInfoSuccess,getAccountDetailInfoFail,null,null);
//        	}
//        }
//	}
	function getAccountDetailInfoSuccess(response){
  		var grid1Store=Ext.getCmp("ac59").store;
  		var grid1Data=new Array(response.data.length);
  		for(var i=0;i<response.data.length;i++){
  			grid1Data[i]=new Ext.data.Record({});
  			grid1Data[i].data.aac001=(response.data[i])[0];
  			grid1Data[i].data.aae001=(response.data[i])[1];
  			grid1Data[i].data.aae140=(response.data[i])[2];
  			grid1Data[i].data.aaa097=(response.data[i])[3];
  			alert((response.data[i])[4]+(response.data[i])[5]);
	  		grid1Data[i].data.gzszje=(response.data[i])[4]+(response.data[i])[5];
  			grid1Data[i].data.eke078=(response.data[i])[4];
  			grid1Data[i].data.aae019=(response.data[i])[5];	
	  		grid1Data[i].data.szbeg =(response.data[i])[6]+(response.data[i])[8];
	  		grid1Data[i].data.szend =(response.data[i])[7]+(response.data[i])[9];
  			grid1Data[i].data.eke011=(response.data[i])[6];
  			grid1Data[i].data.eke012=(response.data[i])[7];
  			grid1Data[i].data.eke076=(response.data[i])[8];
  			grid1Data[i].data.eke077=(response.data[i])[9];
  			grid1Data[i].data.aae011=(response.data[i])[10];
  			grid1Data[i].data.aae036=(response.data[i])[11];
  				
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
  	 }
	function getAccountDetailInfoFail(){
		//alert("查询无记录！");
	}
	
	///////////////////////时间控制////////////////////////////////
      function changeAae036beg(obj){
      	var aae036beg=document.all.aae036beg.value;
      	//document.all.aae001.value="";
      	if(aae036beg!=""&&controlDate(obj,aae036beg.length)==false){
      		document.all.aae036beg.value="";
      		return false;
      	}  	
      }	
      ///////////////////////时间控制////////////////////////////////
      function changeAae036end(obj){
      	var aae036end=document.all.aae036end.value;
      	if(aae036end!=""&&controlDate(obj,aae036end.length)==false){
      		document.all.aae036end.value="";
      		return false;
      	}
      }  	

	 var fileNameSim = "单位人员信息";
	 var sheetNameSim = "单位人员信息";
	 var querySQLSim = "";
	 
	function expExcelData(){
		var eke004 = document.all.eke004.value;
		var aac001 = document.all.aac001.value;
		var aae001 = eke004;
		var aa = document.all.aae036end.value;
    	var aae036end;
    	var aae036beg;
    	if(aa!=""){
        	var bb = aa.split('-');
        	aae036end = bb[0] + bb[1] + bb[2];
    	}
    	var aaa = document.all.aae036beg.value;
    	if(aaa!=""){
        	var bbb = aaa.split('-');
        	aae036beg = bbb[0] + bbb[1] + bbb[2];
    	}
    	var sql="select t.aac001,t.aae001,t.aae140,t.aaa097,t.aae019,t.eke078,t.eke011,t.eke012,t.eke076,t.eke077," +
		"t.aae011,to_char(t.aae036,'yyyymmdd'),t.aae013 from ac59 t where t.aac001 = '"+aac001+"' and t.aae001 = '"+aae001+"' and" +
		" to_char(t.aae036,'yyyymmdd') >='"+aae036beg+"' and to_char(t.aae036,'yyyymmdd') <= '"+aae036end+"'";
		var params = {};
	    params.querySQL = sql;
	    params.sqlType = "SQL";
	    odin.loadPageGridWithQueryParams('ac59', params);
	    var sql;var sql1;var sql2;var sql3;var sql4;
	    sql = "select t.aac001 人员ID,t.aae001 社保年度,t.aae140 险种类型,t.aaa097 账户收支类型,t.aae019 当年收支金额,t.eke078 历年收支金额," +
	    		"t.eke011 前当年账户余额,t.eke012 现当年账户余额,t.eke076 前历年账户余额,t.eke077 现历年账户余额,t.aae011 经办人,to_char(t.aae036,'yyyymmdd') 经办时间,t.aae013 备注 from ac59 t " 
		if(aac001!=null&&aac001!=""){
			sql1 = "where t.aac001 = '"+aac001+"'"
		}
		if(aae001!=null&&aae001!=""){
			sql2 = " and t.aae001 = '"+aae001+"'"
		}else{
			sql2 = "";
		}
		if(aae036beg!=null&&aae036beg!=""){
			sql3 = " and to_char(t.aae036,'yyyymmdd') >='"+aae036beg+"'"
		}else{
			sql3 = "";
		}
		if(aae036end!=null&&aae036end!=""){
			sql4 = " and to_char(t.aae036,'yyyymmdd') <= '"+aae036end+"'"
		}else{
			sql4 = "";
		}
		querySQLSim = sql + sql1 + sql2 + sql3 + sql4;
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
    	
	}
	function billPrintData(){
		window.print();
	}
	function doGridaae140ColSelect(){
	}
	function doGridaaa097ColSelect(){
	}
	function query(){
	}
	function clear(){
	}
	function compute(){
	}
	function save(){
	}

