
	var fileNameSim = "结算记录导出";
	var sheetNameSim ="结算记录导出";
    var querySQLSim = "";

var DCML="";// 导出明细
var DCMX="";// 导出报销记录

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}	
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.akb020.value=record.get('value'); 
}
//function query(){
//	var qemDTO = {};
//	if(document.all.aae044.value == ""){
//		document.all.aaz107.value = null;
//	}
//	qemDTO.aaz107 = document.all.aaz107.value;
//	qemDTO.aac001 = document.all.aac001.value;
//	qemDTO.aae030bg = document.all.aae030bg.value;
//	qemDTO.aae030ed = document.all.aae030ed.value;
//	qemDTO.akc190 = document.all.akc190.value;
//	qemDTO.akc021 = document.all.akc021.value;
//	if (radio[0].checked){
//		qemDTO.flag = 0;
//	}
//	if (radio[1].checked){
//		qemDTO.flag = 1;
//	}
//	if (radio[2].checked){
//		qemDTO.flag = 2;
//	}
//	applyQuery(qemDTO,queryExpMasterSuccess,null);
//}
function query(){
	Ext.getCmp("grihd1").store.removeAll();
//	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length<1){
//		alert("请选择开始结算时间段");
//		return;
//	}
////		if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length<1){
////		alert("请选择开始结算时间段");
////		return;
////	}
//		if(document.all.aaz107.value.toString().replace(/(-)/g,"").length<1){
//		alert("请选择医院");
//		return;
//	}
//	
	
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
	
	var querySQL="";
	var querySQL1=
"select b.eae020,b.aka130,b.elc007,b.akb067,b.akc264,e.aae044, b.aka077,b.aae283,  b.ake010,b.aaz218,b.aaz216,b.aaz217,c.eac001,c.aac003,c.aac004,(select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual ) nianling ,b.akc021,d.akb020,d.akc190,d.ake023,d.ekz024,d.ekc005, to_char(d.eke130,'YYYY-MM-DD') eke130, to_char(d.eke131,'YYYY-MM-DD') eke131,  to_char(b.akc194,'YYYY-MM-dd hh24:mi:ss'  ) akc194,b.ake029,(b.elc007-b.ake029) sbzf\n" +
"\n  from kc25 b  ,ac01 c ,kc29 d ,kb01 e  where  e.aaz107=b.aaz107 and   b.aac001=c.aac001 and     d.aaz217=b.aaz217 and b.aka077='0' and b.aka077='0' and b.aaz308 in ( select a.aaz308  " + 
" from kc25 a,kc25 b,ac01 c ,kc29 d ,kb01 e \n" + 
"where e.aaz107=b.aaz107 and  a.aac001=b.aac001 and a.akc264=b.akc264 and a.aka130=b.aka130  and  c.aac001=b.aac001 and d.aaz217=b.aaz217 and a.aka077='0' and b.aka077='0'";
	
	 if(document.all.aaz107.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and a.aaz107="+document.all.aaz107.value;
//	querySQL=querySQL+" and b.aaz107="+document.all.aaz107.value;
	 }
	if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and  a.ake010   >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");	
//	querySQL=querySQL+" and  b.ake010   >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");	
		
	}
		if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length>0){
	querySQL=querySQL+" and  a.ake010  <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");	
//	querySQL=querySQL+" and  b.ake010  <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");	
		
	}
		if(document.all.aka030.value.toString().replace(/(-)/g,"").length>0){
			//alert(document.all.aka030.value);
   querySQL=querySQL+" and b.aka030='"+document.all.aka030.value+"' ";
//   querySQL=querySQL+" and a.aka030='"+document.all.aka030.value+"' ";		
	}
	if(document.all.sbzf.value){
		querySQL = querySQL +" and (b.elc007-b.ake029)>"+ document.all.sbzf.value;
	}
	if(document.all.akc264.value){
		querySQL = querySQL +" and b.akc264 >"+ document.all.akc264.value;
	}
	if(document.all.aac001.value){
			querySQL=querySQL+" and b.aac001="+document.all.aac001.value;	 
//		querySQL=querySQL+" and a.aac001="+document.all.aac001.value;
	}
	if(document.all.ekf004.value){
		querySQL =querySQL +" and e.ekf004 ="+ document.all.ekf004.value;
	}
		if(document.all.eac001.value){
	
		querySQL=querySQL+" and c.eac001='"+document.all.eac001.value+"'";
	}
 
		if(document.all.eae0201.value.replace(/(-)/g,"").length>0)
		{
		//	alert(document.all.eae0201.value);
			if(document.all.eae0201.value=='22'){
		        querySQL=querySQL+" and b.eae020 in('20','24') and b.akc021<>'31' ";
				}else if(document.all.eae0201.value=='33'){
	 		    querySQL=querySQL+" and b.eae020 in('20','24')   ";
						} else if(document.all.eae0201.value!='31'){
	 	                querySQL=querySQL+" and b.eae020='"+document.all.eae0201.value+"'";
								}else{
 										querySQL=querySQL+" and b.akc021 =31";	
										}
	
			} 
    var sql9="";
    var ywlx=document.all.ywlx.value;
    if(ywlx!=null&&ywlx!=""){
	        	 	 
	        	 	if(ywlx=='1'){
	        	 		sql9=" '11','12','13','14' ,'16','17','18','19'  ";
	        	 	}
	        	    if(ywlx=='2'){
	        	    	sql9=" '21','22','23','24' ,'25'  ,'27','28','29'  ";
	        	    }
	        	       if(ywlx=='3'){
	        	    	sql9=" 15  ";//门诊规定病
	        	    	
	        	    }
	        	        if(ywlx=='4'){
	        	    	sql9=" 26 "; //家庭病床
	        	    }
	        	    
	        	    
	        	    
	    querySQL=querySQL+" and b.aka130 in( " +sql9+") ";  
    }
    
    
 

//querySQL=querySQL+"  order by ake010 desc ";
 document.all.aaz216.value="";
	 
 document.all.aae283.value="";
 //querySQLSim=querySQLSim+querySQL+" order by b.ake010 desc ";
 //DCML=DCML+querySQL+" order by b.ake010 desc ";


 

DCML=
"select b.AAZ216 结算流水号,c.aac003 姓名,c.eac001 社保编号,c.aac004 性别,(select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual )  年龄,d.ekc005 诊断疾病,  to_char(b.akc194 ,'YYYY-MM-dd hh24:mi:ss'  ) 结算时间, to_char(d.eke130,'YYYY-MM-DD')  开始时间, to_char(d.eke131,'YYYY-MM-DD') 结束时间,b.akc264 总费用,b.akb067 现金支付,b.elc007 合计报销金额,  b.ake029 补充支付,(b.elc007-b.ake029)  社保支付, b.eae020 险种类型, b.akc021 待遇类别, b.aka130 报销类型,e.aae044 就诊医院,d.ake023 就诊科室,d.akc190 住院号,d.ekz024 病案号,b.aka077 退费结算标志,b.aae283 结算次序号,  b.ake010 就诊结算日期,b.aaz218 人员医疗就诊ID,b.aaz216 人员医疗结算ID,b.aaz217 人员医疗就诊所在医疗机构ID,d.akb020 医疗服务机构编号" +
" from kc25 b  ,ac01 c ,kc29 d ,kb01 e  where  e.aaz107=b.aaz107 and   b.aac001=c.aac001 and     d.aaz217=b.aaz217 and b.aka077='0' and b.aka077='0' and b.aaz308 in ( select a.aaz308  " + 
" from kc25 a,kc25 b,ac01 c ,kc29 d ,kb01 e " + 
"where e.aaz107=b.aaz107 and  a.aac001=b.aac001 and a.akc264=b.akc264 and a.aka130=b.aka130  and  c.aac001=b.aac001 and d.aaz217=b.aaz217 and a.aka077='0' and b.aka077='0'"+querySQL+" and a.aaz308<>b.aaz308 and a.ake010=B.AKE010" +
" AND ABS(A.AKC194-B.AKC194)<1/24" + 
" )" + 
" order by b.aac001 ,b.akc194";

DCMX=
"select b.AAZ216 结算流水号, c.aac003 姓名,c.eac001 社保编号,c.aac004 性别,(select to_number(to_char(sysdate,'YYYY'))- to_number(substr(c.aac006,1,4)) from dual )  年龄,d.ekc005 诊断疾病,  to_char(b.akc194 ,'YYYY-MM-dd hh24:mi:ss'  ) 结算时间, to_char(d.eke130,'YYYY-MM-DD')  开始时间, to_char(d.eke131,'YYYY-MM-DD') 结束时间,b.akc264 总费用,b.akb067 现金支付,b.elc007 合计报销金额,  b.ake029 补充支付,(b.elc007-b.ake029)  社保支付, b.eae020 险种类型, b.akc021 待遇类别, b.aka130 报销类型,e.aae044 就诊医院,d.ake023 就诊科室,d.akc190 住院号,d.ekz024 病案号" +
" from kc25 b  ,ac01 c ,kc29 d ,kb01 e  where  e.aaz107=b.aaz107 and   b.aac001=c.aac001 and     d.aaz217=b.aaz217 and b.aka077='0' and b.aka077='0' and b.aaz308 in ( select a.aaz308  " + 
" from kc25 a,kc25 b,ac01 c ,kc29 d ,kb01 e " + 
"where e.aaz107=b.aaz107 and  a.aac001=b.aac001 and a.akc264=b.akc264 and a.aka130=b.aka130  and  c.aac001=b.aac001 and d.aaz217=b.aaz217 and a.aka077='0' and b.aka077='0'"+querySQL+" and a.aaz308<>b.aaz308 and a.ake010=B.AKE010" +
" AND ABS(A.AKC194-B.AKC194)<1/24" + 
" )" + 
" order by b.aac001 ,b.akc194";

querySQL=querySQL1+querySQL+
" and a.aaz308<>b.aaz308 and a.ake010=B.AKE010\n" +
" AND ABS(A.AKC194-B.AKC194)<1/24\n" + 
"\n )" + 
" order by b.aac001 ,b.akc194";

//   document.all.aae030bg.value=querySQL;
	odin.loadPageGridWithQueryParams("grihd1",{querySQL:querySQL,sqlType:"SQL"});
}

function queryExpMasterSuccess(response){
	Ext.getCmp("grihd1").store.removeAll();
	Ext.getCmp("grid2").store.removeAll();
	Ext.getCmp("grid3").store.removeAll();
	var grid1Store=Ext.getCmp("grihd1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.eac001=(response.data[i])[1];
		grid1Data[i].data.aac003=(response.data[i])[2];
		grid1Data[i].data.aka130=(response.data[i])[3];
		grid1Data[i].data.akb020=(response.data[i])[4];
		grid1Data[i].data.aaz217=(response.data[i])[0];
		grid1Data[i].data.akc190=(response.data[i])[5];
		grid1Data[i].data.ake023=(response.data[i])[6];
		grid1Data[i].data.ekc004=(response.data[i])[7];
		grid1Data[i].data.aae030=(response.data[i])[8];
		grid1Data[i].data.ake020=(response.data[i])[9];
		grid1Data[i].data.aaz216=(response.data[i])[10];
		grid1Data[i].data.ake024=(response.data[i])[11];
		grid1Data[i].data.ake010=(response.data[i])[12];
		grid1Data[i].data.akc021=(response.data[i])[13];
  		}  		
  		grid1Store.removeAll();
  		grid1Store.add(grid1Data);
}
function doDbClick(grid,rowIndex,event){
		var ds=grid.store.data	;
	var dto={};
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	 
var aka063=null;
    var aae283=ds.itemAt(rowIndex).get("aae283");
  //  alert(aka063+" "+aaz216);
    if(aae283==null){
    	return;
    }
  //  alert(aae283+"  "+aka063+" "+aaz216);
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063 ,null,"help:no;status:no;dialogWidth:75;dialogHeight:43");
 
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

function click (){
	if(document.all.aaz216.value=="" ){
		alert("请先选择费用");
		return;
	}
var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+document.all.aaz216.value+"&aae283="+document.all.aae283.value+"&aka063=null"  ,null,"help:no;status:no;dialogWidth:75;dialogHeight:43");
 
}

function costList(costlist,params,record,rowIndex){
		var row= rowIndex;
		
	   var aae283=record.data.aae283;
		var aaz216=record.data.aaz216;
		var eae020=record.data.eae020;
		var aka130=record.data.aka130;
		var fla='结算单';
		if(aaz216==null){
			fla="";
		}
        return	"<a href='javascript:showDetail1("+aaz216+"," +aka130+","+eae020+","+aae283+")'>"+fla+"</a>";		
		
	}
		function showDetail1(aaz216 ,aka130,eae020,aae283){
				if(aaz216==null){
			alert("该列为统计列");
			return;
		}
	//	alert(aka130);
     	if(aka130=='12'
  		||aka130=='13'
  		||aka130=='14'
  		||aka130=='17'||
  		aka130=='11'
  		){
  			if(eae020=='27'){
  				 
  				odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
  			}else {
  				 
  		odin.billPrint("JX03010002","","JSID "+aaz216+" JSCXH " +aae283,true);
  			}
  			}else if(
  		  aka130=='21'// 住院
  	    ||aka130=='15'//规定病
  		||aka130=='23'
  		||aka130=='26'
  		||aka130=='27'
  		||aka130=='28'
  		){
  			if(eae020=='27'){
  				odin.billPrint("JX03010003","","JSID "+aaz216+" JSCXH " +aae283,true);
  			}else {
  				odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH " +aae283,true);
  			} 
  			
  			
  		}
  		
  		else{ 
  			odin.billPrint("JX03010001","","JSID "+aaz216+" JSCXH "+aae283,true);
  		
  		}
	}
	
		function expMyExcelML(){   
			fileNameSim = "导出全部明细信息";
			sheetNameSim = "导出全部明细";                                                                                                                                                                    
	        querySQLSim=  DCML;                                                                                                                                                                                     
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	                                                                                                        
		}	
		
		function expMyExcelMX(){   
			fileNameSim = "导出全部记录信息";
			sheetNameSim = "导出全部记录";                                                                                                                                                                     
	        querySQLSim=  DCMX;                                                                                                                                                                                     
			odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	                                                                                                        
		}	
	
	 	
	
	

