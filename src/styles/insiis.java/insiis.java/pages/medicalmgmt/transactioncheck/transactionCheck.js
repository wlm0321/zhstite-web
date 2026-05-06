var flag='1';
function oncle(obj){
 
if(obj.value==""){
document.all.aaz107.value=""; 
odin.setSelectValue("aae044","");



  }
}
function query(){
	if(document.all.ake010beg.value==""){
		alert("对账开始时间不能为空");
		return false;
	}
	if(document.all.ake010end.value==""){
		alert("对账结束日期不能为空");
		return false;
	}
var	ake010beg = document.all.ake010beg.value.replace(/-/g,"");
var	ake010end = document.all.ake010end.value.replace(/-/g,""); 
	if(flag==1){
		var sql="select eke058,aab302,akb020,aka078,ekz014,ekz015,akc264,eke060,akc253,akb081,ake039,ake034,ake036,ake035,ake026,ake029,eke024,ake043,ake032,elc007,akb067,eke006,eka006,eke008 from kf40_YD where 1=1"
	if(document.all.ake010beg.value){
		sql =sql +" and  ekz014 >= '"+ake010beg+"'";
	}
	if(document.all.ake010end.value){
		sql =sql +" and ekz014 <= '"+ake010end+"'";
	}

	        var params = {};
	        params.querySQL = sql;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
	}
	if(flag==2){
		var sql ="select b.aae044,a.aaz308,a.eke048,aaz216,a.aaz107,aaz217,aac001,aab302,aka030,ake010,akc021,akc194,akc264,eke060,akc253,akb081,aka151,eke020,elc007,akb067,ake038,ake034,ake036,ake039,ake029,ake035,ake026,eke024,ake043,ake032,eke006 from kc25_dz a,kb01 b  where a.aaz107=b.aaz107 and cyjlssbz='1'" 
	if(document.all.ake010beg.value){
		sql =sql +" and  ake010 >= '"+ake010beg+"'";
	}
	if(document.all.ake010end.value){
		sql =sql +" and ake010 <= '"+ake010end+"'";
	}
	 if(document.all.aaz107.value){
		sql =sql +" and a.aaz107 ='" +document.all.aaz107.value+"'";
	}
	if(document.all.aab302.value){
		sql=sql+" and aab302 ='"+document.all.aab302.value+"'";
	}	
			if(document.all.eke048.value==1){
		sql=sql+" and a.eke048 ='"+document.all.eke048.value+"'";
	} 		if(document.all.eke048.value==0&&document.all.eke048.value!=""&&document.all.eke048.value!=null){
		sql=sql+" and (a.eke048 ='0' or a.eke048 is null)";
	}   
	document.all.aaa123.value=sql;
	       var params = {};
	        params.querySQL = sql  ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);	
	}
	if(flag==3){
				var sql ="select b.aae044,a.aaz308,a.eke048,aaz216,a.aaz107,aaz217,aac001,aab302,aka030,ake010,akc021,akc194,akc264,eke060,akc253,akb081,aka151,eke020,elc007,akb067,ake038,ake034,ake036,ake039,ake029,ake035,ake026,eke024,ake043,ake032,eke006 from kc25_dz a,kb01 b  where a.aaz107=b.aaz107 and cyjlssbz='2'" 
	if(document.all.ake010beg.value){
		sql =sql +" and  ake010 >= '"+ake010beg+"'";
	}
	if(document.all.ake010end.value){
		sql =sql +" and ake010 <= '"+ake010end+"'";
	}
	if(document.all.aaz107.value){
		sql =sql +" and a.aaz107 ='" +document.all.aaz107.value+"'";
	}
	if(document.all.aab302.value){
		sql=sql+" and aab302 ='"+document.all.aab302.value+"'";
	}
			if(document.all.eke048.value==1){
		sql=sql+" and a.eke048 ='"+document.all.eke048.value+"'";
	} 		if(document.all.eke048.value==0&&document.all.eke048.value!=""&&document.all.eke048.value!=null){
		sql=sql+" and (a.eke048 ='0' or a.eke048 is null)";
	} 
			document.all.aaa123.value =sql;
	        var params = {};
	        params.querySQL = sql  ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid3', params);
		
	}

}


////////////tab切换///////////
function beforeTabChange(tabPanel,newTab,currentTab){  
	var	ake010beg = document.all.ake010beg.value.replace(/-/g,"");
    var	ake010end = document.all.ake010end.value.replace(/-/g,"");
//    var	cyjlssbz = document.all.cyjlssbz.value;
    
    if(newTab.getId()=="tab1"){
    	flag ='1';
    	document.all.flag.value=1;
if(ake010beg != null&&ake010beg !=""&&ake010end != null&&ake010end!=""){
    	var sql="select  eke058,aab302,akb020,aka078,ekz014,ekz015,akc264,eke060,akc253,akb081,ake039,ake034,ake036,ake035,ake026,ake029,eke024,ake043,ake032,elc007,akb067,eke006,eka006,eke008 from kf40_YD where 1=1"
	if(document.all.ake010beg.value){
		sql =sql +" and  ekz014 >= '"+ake010beg+"'";
	}
	if(document.all.ake010end.value){
		sql =sql +" and ekz014 <= '"+ake010end+"'";
	}

				document.all.aaa123.value =sql;
	        var params = {};
	        params.querySQL = sql  ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid1', params);
		}	
    }
    if(newTab.getId()=="tab2"){
    	flag ='2';
    	document.all.flag.value=2;
    if(ake010beg != null&&ake010beg !=""&&ake010end != null&&ake010end!=""){
    	var sql ="select b.aae044,a.aaz308,a.eke048,aaz216,a.aaz107,aaz217,aac001,aab302,aka030,ake010,akc021,akc194,akc264,eke060,akc253,akb081,aka151,eke020,elc007,akb067,ake038,ake034,ake036,ake039,ake029,ake035,ake026,eke024,ake043,ake032,eke006 from kc25_dz a,kb01 b  where a.aaz107=b.aaz107 and cyjlssbz='1'" 
	if(document.all.ake010beg.value){
		sql =sql +" and  ake010 >= '"+ake010beg+"'";
	}
	if(document.all.ake010end.value){
		sql =sql +" and ake010 <= '"+ake010end+"'";
	}
	if(document.all.aaz107.value){
		sql =sql +" and a.aaz107 ='" +document.all.aaz107.value+"'";
	}
	if(document.all.aab302.value){
		sql=sql+" and aab302 ='"+document.all.aab302.value+"'";
	}
		if(document.all.eke048.value==1){
		sql=sql+" and a.eke048 ='"+document.all.eke048.value+"'";
	} 		if(document.all.eke048.value==0&&document.all.eke048.value!=""&&document.all.eke048.value!=null){
		sql=sql+" and (a.eke048 ='0' or a.eke048 is null)";
	} 
			document.all.aaa123.value =sql;
	        var params = {};
	        params.querySQL = sql  ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);	
    }	
    }
    if(newTab.getId()=="tab3"){
    	flag ='3';
    	document.all.flag.value=3;
    	if(ake010beg != null&&ake010beg !=""&&ake010end != null&&ake010end!=""){
    	var sql ="select b.aae044,a.aaz308,a.eke048,aaz216,a.aaz107,aaz217,aac001,aab302,aka030,ake010,akc021,akc194,akc264,eke060,akc253,akb081,aka151,eke020,elc007,akb067,ake038,ake034,ake036,ake039,ake029,ake035,ake026,eke024,ake043,ake032,eke006 from kc25_dz a,kb01 b where a.aaz107=b.aaz107 and  cyjlssbz='2'" 
	if(document.all.ake010beg.value){
		sql =sql +" and  ake010 >= '"+ake010beg+"'";
	}
	if(document.all.ake010end.value){
		sql =sql +" and ake010 <= '"+ake010end+"'";
	}
 	if(document.all.aaz107.value){
		sql =sql +" and a.aaz107 ='" +document.all.aaz107.value+"'";
	}
	if(document.all.aab302.value){
		sql=sql+" and aab302 ='"+document.all.aab302.value+"'";
	} 
		if(document.all.eke048.value==1){
		sql=sql+" and a.eke048 ='"+document.all.eke048.value+"'";
	} 		if(document.all.eke048.value==0&&document.all.eke048.value!=""&&document.all.eke048.value!=null){
		sql=sql+" and (a.eke048 ='0' or a.eke048 is null)";
	} 
			document.all.aaa123.value =sql;
	        var params = {};
	        params.querySQL = sql  ;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid3', params);
    	}	
    }
    
}


///////////////日期格式///////////////
function doTime(obj){
	
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}

//////////////单击grid////////////
function doClick(grid,rowIndex,event){
	var ds=grid.store.data;
	document.all.aaz216.value = ds.itemAt(rowIndex).get("aaz216");
}
function doAae031(obj){
	doTime(obj);
	if(obj.value==""){
		return false;
	}
	if(obj.value<document.all.ake010beg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}
     function getInfo(record,index){  
     //	alert(1);
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:60;dialogHeight:40");	
		if(rs){
			document.all.aae044.value=rs.aae044;   
			document.all.aaz107.value=rs.aaz107;	 
			odin.setSelectValue("aae044",rs.aae044);
		}
}
//////////////////查询////////////
//function doQuery(){
//	qrDTO={};
//	if(radio[0].checked){
//		qrDTO.eke044 = "%";
//	}
//	if(radio[1].checked){
//		qrDTO.eke044 = "0";
//	}
//	qrDTO.aaz107 = document.all.aaz107.value;
//	qrDTO.ake010bg = document.all.ake010bg.value;
//	qrDTO.ake010ed = document.all.ake010ed.value;
//	qrDTO.aka078 = document.all.aka078.value;
////	qrDTO.eka024 = document.all.eka024.value;
////	query(qrDTO,querySuccess,null);
//}

//function querySuccess(response){
//	var grid1Store=Ext.getCmp("grid1").store;
//	var grid1Data = new Array(response.data.list_zxd.length);
//	for(var i=0;i<response.data.list_zxd.length;i++){	
//		grid1Data[i]=new Ext.data.Record({});
//		grid1Data[i].data.aaz216=(response.data.list_zxd[i]).aaz216;
//		grid1Data[i].data.aaz107=(response.data.list_zxd[i]).aaz107;
//		grid1Data[i].data.aae036=odin.Ajax.formatDate((response.data.list_zxd[i]).aae036);
//		grid1Data[i].data.aae013=(response.data.list_zxd[i]).aae013;
//		grid1Data[i].data.akb081=(response.data.list_zxd[i]).akb081;
//		grid1Data[i].data.ake034=(response.data.list_zxd[i]).ake034;
//		grid1Data[i].data.费用分组="中心多余";
//	}	
//	grid1Store.removeAll();
//	grid1Store.add(grid1Data);
//	
//	var grid2Store=Ext.getCmp("grid2").store;
//	var grid2Data = new Array(response.data.list_yyd.length);
//	for(var i=0;i<response.data.list_yyd.length;i++){	
//		grid2Data[i]=new Ext.data.Record({});
//		grid2Data[i].data.aaz216=(response.data.list_yyd[i]).aaz216;
//		grid2Data[i].data.aaz107=(response.data.list_yyd[i]).aaz107;
//		grid2Data[i].data.aae036=odin.Ajax.formatDateTime((response.data.list_yyd[i]).aae036);
//		grid2Data[i].data.aae013=(response.data.list_yyd[i]).aae013;
//		grid2Data[i].data.akb081=(response.data.list_yyd[i]).akb081;
//		grid2Data[i].data.ake034=(response.data.list_yyd[i]).ake034;
//		grid2Data[i].data.费用分组="医院多余";
//	}	
//	grid2Store.removeAll();
//	grid2Store.add(grid2Data);  
//			
//	document.all.yykfze.value = response.data.yykf;
//	document.all.ybkfze.value = response.data.ybkf;
//	document.all.ce.value = Math.round(parseFloat(response.data.yykf - response.data.ybkf)*100)/100;
//}

////////////////清数据库/////////
function doClear(){
	qrDTO={};
	clear(qrDTO,clearSuccess,null);
}

function clearSuccess(){
	
}

function save(){
	
	if(flag==1){
		alert("该数据不用核对")
		return false;
	}
	
	if(flag==2){

	var benefitListStore=Ext.getCmp("grid2").store;
	 	var saveData = new Array(); 
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			j++;	
 			var check = benefitListStore.data.itemAt(i).get('check');
 			var eke048 = benefitListStore.data.itemAt(i).get('eke048');
  			if(check==true){
  				if(eke048!=1){
	  			saveData[j]={};
	  			saveData[j].aaz308=benefitListStore.data.itemAt(i).get('aaz308');
  				}else{
  				alert("第"+j+"记录已审核");
  				return false;
  				}
	  			
	  		}
 		}	
 		
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.grid2Data.value = gridJsonStr;
  		odin.submit(document.TransactionCheckForm,saveSuccess,null);
 
  	}
  	if(flag==3){
  			var benefitListStore=Ext.getCmp("grid3").store;
	 		 	var saveData = new Array(); 
	 	var j=0;   
 		for(var i=0;i<benefitListStore.data.length;i++){  
 			j++;	
 			var check = benefitListStore.data.itemAt(i).get('check');
 			var eke048 = benefitListStore.data.itemAt(i).get('eke048');
  			if(check==true){
  				if(eke048!=1){
	  			saveData[j]={};
	  			saveData[j].aaz308=benefitListStore.data.itemAt(i).get('aaz308');
  				}else{
  				alert("第"+j+"记录已审核");
  				return false;
  				}
	  			
	  		}
 		}	
 		var gridJsonStr = Ext.util.JSON.encode(saveData);
        document.all.grid3Data.value = gridJsonStr;
  		odin.submit(document.TransactionCheckForm,saveSuccess,null);
	  }
}

function saveSuccess(){
	
	alert("审核成功！");
	query();
}

function expMyExcel1(){
	expExcel("grid1");
}
function expMyExcel2(){
	expExcel("grid2");
}
function expMyExcel3(){
	expExcel("grid3");
}

