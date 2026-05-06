function doStop(){
	var store = odin.ext.getCmp('grid2').store;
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
			odin.getGridJsonData("grid2");	 
			document.all.flag.value="-1";
           odin.submit(document.all.EspecialListRegForm,doStopSuccess,null);
	  	    }
}
function doStopSuccess(){
	alert("操作成功");
	odin.formClear(document.all.EspecialListRegForm);
	 odin.ext.getCmp('grid2').store.removeAll();
	 query();
}
 function doSave(){
 	 
 	var store = odin.ext.getCmp('grid2').store;
	  	var isCheck = false;
	  	for(i=0;i<store.getCount();i++){
	  	 
	  	    var rs = store.getAt(i);
	  	    if(rs.get('check')==true){
	  
	  	    	if(rs.get('eke097')>0){
	  	    		 
	  	    		alert("该目录:"+rs.get('ake006')+" 不允许再次审核通过 ");
	  	    		return;
	  	    	}
	  	       isCheck = true;
	  	    }
	  	}
	  	if(isCheck==false){
	  	   alert("请选择数据");
	  	}else{
			odin.getGridJsonData("grid2");	 
            odin.submit(document.all.EspecialListRegForm,doSaveSuccess,null);
	 } 
 
}
function doSaveSuccess(response){
	 alert("操作成功");
	odin.ext.getCmp('grid2').store.removeAll();
	 query();
}


function doDbClick(grid,rowIndex,event){    
	  
	var mygroupBox = Ext.getCmp('grid2');
		mygroupBox.show();
	   
	var ds=grid.store.data	;
	document.all.aaz216.value=ds.itemAt(rowIndex).get("aaz216");
	//alert(eae020);alert(akc021);
	var eae020=ds.itemAt(rowIndex).get("eae020");
	var akc021=ds.itemAt(rowIndex).get("akc021");
   var aaz216 =document.all.aaz216.value;
   var sql=" where a.aaz217=e.aaz217 and a.ake001=d.ake001 and  a.ake001=b.ake001 and a.aaz216="+aaz216 ;
//   var sql ="where  a.aaz217=b.aaz217(+)  and c.aaz267(+) =b.aaz267 and a.aaz217=e.aaz217(+) and a.ake001=d.ake001 and b.ake001(+)=a.ake001 and a.aaz216="+aaz216 ;
   if(document.all.ake006.value.replace(/(-)/g,"").length>0){
   	sql=sql+ " and a.ake006 like '%"+document.all.ake006.value.replace(/(-)/g,"") +"%' ";
   }
   var sql1=" select a.aae019,a.aka068,a.aka070,a.aka074,a.akc226,a.eke097,a.aaz213,  a.ake001,d.ake002,a.ake005,a.ake006  ,e.aae044  ,e.ekc004,e.akc193   ,a.ake003 ,a.aac001,a.aaz217   ,e.aaz107,b.aka057 ,a.eke022,a.aka067 aka067 ,decode(a.eke097,0,'未审核' ,'已审核') shzt from kci4 a,kci2 e ,(select a.ake001,aka057 from ka23 a where eae020='20' and  instr((select aaa105 from aa10 where aaa100='EKA018' and aaa102=a.eka018),'11' ,1,1)>0 ) b ,";
  var sqlLead =sql1 +" ka02 d "+sql +" union all "+sql1+ " ka03 d "+sql;
    
 // document.all.aae030bg.value= sqlLead;
   
  
	 
	  
 		  var params = {};
	        params.querySQL = sqlLead;
	        params.sqlType = "SQL";
	        odin.loadPageGridWithQueryParams('grid2', params);
 
}

function query(){
	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length<1){
		alert("请选择开始结算时间段");
		return;
	}
//		if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length<1){
//		alert("请选择开始结算时间段");
//		return;
//	}
		if(document.all.aaz107.value.toString().replace(/(-)/g,"").length<1){
		alert("请选择医院");
		return;  
	}
	
	
//	if(document.all.aac001.value=="" || document.all.aac001.value==null){
//		if(document.all.aae030bg.value =="" ||document.all.aae030bg.value ==null){
//			alert("数据量太大,请输入开始日期！");
//			return false;
//		}
//		if(document.all.aae030ed.value =="" ||document.all.aae030ed.value ==null){
//			alert("数据量太大,请输入结算日期！");
//			return false;
//		}
//		if(document.all.aaz107.value =="" || document.all.aaz107.value ==null){
//			alert("数据量太大,请输入定点医疗机构！");
//			return false;
//		}
//	}	
		var querySQL="select b.eae020,  b.ake010,a.aaz218,b.aaz216,b.aaz217,c.eac001,c.aac003,b.akc021,a.akb020,a.akc190,a.ake023,a.ekz024,a.ekc004, to_char(a.eke130,'YYYY-MM-DD') eke130,a.ake020,aae044 " +
			" from kci2 a,kci5  b,ac01 c where a.aaz218=b.aaz218 and a.aac001=c.aac001 and b.aka030='2'  and substr(b.aka130,1,1) ='2' ";
	 
	querySQL=querySQL+" and a.aaz107="+document.all.aaz107.value;
	
	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and to_number(to_char(a.eke130,'YYYYMMDD')) >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");	
		
	}
		if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and to_number(to_char(a.eke130,'YYYYMMDD')) <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");	
		
	}
	if(document.all.aac001.value){
		 
		querySQL=querySQL+" and a.aac001="+document.all.aac001.value;
	}
 
 
//	if(radio[1].checked){
//		querySQL=querySQL+" and (a.eae020 = '25' or a.eae020 = '26')";	
//	}
//	if(radio[2].checked){
//		querySQL=querySQL+" and a.eae020 = '20'";	
//	}
	odin.loadPageGridWithQueryParams("grihd1",{querySQL:querySQL,sqlType:"SQL"});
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
	if(obj.value<document.all.aae030bg.value){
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
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}




