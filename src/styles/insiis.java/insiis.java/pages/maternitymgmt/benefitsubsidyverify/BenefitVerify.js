var fileNameSim = "结算记录导出";
var sheetNameSim ="结算记录导出";
var querySQLSim = "";
var DCML="";
////////////////////页面分页显示///////////////////////
function onQuery(){
	var aaz107 = document.all.aaz107.value;
	var ekf004 = document.all.ekf004.value;
	if(document.all.all.checked==false){
		if(aaz107.replace(/(-)/g,"").length==0&&ekf004.replace(/(-)/g,"").length==0){
			alert("请先选择医院、管理员或全选");
			return;
		}
	}
	var ekz025=document.all.ekz025.value;
	document.all.ekz025_1.value=ekz025;
	var eae020=document.all.eae020.value;
	
	//\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\/////////////////////////////////////
	
	//定点机构
	var akb020=document.all.akb020.value;
	//alert(akb020+"!!!!!!!!!!");得到的是实际名称而不是编号
	
	//结算日期
	var aa = document.all.ake010ed.value;
	var aaa = document.all.ake010bg.value;
	var ake010ed;
	var ake010bg;
	if(aa!=""){
    	var bb = aa.split('-');
    	ake010ed = bb[0] + bb[1] + bb[2];
	}else{
		ake010ed = "99999999";
	}
	if(aaa!=""){
    	var bbb = aaa.split('-');
    	ake010bg = bbb[0] + bbb[1] + bbb[2];
	}else{
		ake010bg = "00000000";
	}
	
	//社保编码转为人员ID\业务类型\登账状态\险种类型
	var aac001=document.all.aac001.value;
	//var aka078=document.all.aka078.value;//都为生育住院
	var ekz025=document.all.ekz025.value;
	var eae020=document.all.eae020.value;//
	
	//登帐时间
	var eke111bg=document.all.eke111bg.value.toString().replace(/(-)/g,"");
	var eke111ed=document.all.eke111ed.value.toString().replace(/(-)/g,"");
	//月结算时间
	var ake056bg=document.all.ake056bg.value.toString().replace(/(-)/g,"");
	var ake056ed=document.all.ake056ed.value.toString().replace(/(-)/g,"");
	
	//sql部分
	var sql1;var sql2;var sql3;var sql4;var sql5;var sql7 ="";var sql8 ="";var sql9;
	if(akb020!=null&&akb020!=""){
		sql1 = " and b.aae044 like '%"+akb020+"%'";
	}else{sql1="";}
	
	if(ake010ed!=null&&ake010ed!=""){
		sql2 = " and a.ake010 <= '"+ake010ed+"'";
	}else{
		sql2 = "";
	}
	if(ake010bg!=null&&ake010bg!=""){
		sql3 = " and '"+ake010bg+ "'<=a.ake010";
	}else{
		sql3 = "";
	}
	if(aac001!=null&&aac001!=""){
		sql4 = " and a.aac001 = '"+aac001+"'";
	}else{sql4 = "";}
	if(eae020!=null&&eae020!=""){
		sql6 = " and a.eae020 = '"+eae020+"'";
	}else{sql6 = "";}
	
	if(eke111bg>0){
		sql7 += " and a.eke111 >= " + eke111bg;	
	}
	if(eke111ed>0){
		sql7 += " and a.eke111 <= " + eke111ed;
	}
	if(ake056bg>0){
		sql8 += " and exists(select 1 from kf20 where aaz272=a.aaz272 and ake056 >= " + ake056bg;
		if(ake056ed>0){
			sql8 += " and ake056 <= " + ake056ed;
		}
		sql8 += " ) ";
	}
	sql9 = " and a.AAZ308 not in (select AAZ308 from kc25_sy e where e.ake010 <= '"+ake010ed+"' and '"+ake010bg+ "'<=e.ake010 and e.ekz025 !=0)"
	
	
	var querySQL="select distinct a.*,b.aae044,b.akb020,b.ekc005,b.amc020,b.amc028,c.AMC026,c.AAE101,c.EAC101,c.AAE008,c.AAE009,c.AAE010,d.EAC001,d.AAC003 from kc25 a,kc29 b,mc08 c,ac01 d "+
		"where a.aae140=40 and a.aaz217=b.aaz217 and ((a.aaz216=c.aaz217 and a.aka130=51) or (a.aaz217=c.aaz217 and a.aka130=52)) and a.aac001=d.aac001 and a.aka077=0 and c.aae100=1  ";
	
	var querytj = "";
	if(ekz025!=null&&ekz025!=""&&ekz025!=6&&ekz025==0){
		querytj = sql1+sql2+sql3+sql4+sql6+sql7+sql8+sql9;
		querySQL+=querytj;
		
		//alert("sql:"+querySQL);
	}
	else if(ekz025!=null&&ekz025!=""&&ekz025!=6){
		//在kc25_sy中查ekz025=ekz025
		querySQL="select distinct a.*,b.aae044,b.akb020,b.ekc005,b.amc020,b.amc028,c.AMC026,c.AAE101,c.EAC101,c.AAE008,c.AAE009,c.AAE010,d.EAC001,d.AAC003 from kc25_sy a,kc29 b,mc08 c,ac01 d "+
		"where a.aae140=40 and a.aaz217=b.aaz217 and ((a.aaz217=c.aaz217 and a.aka130=51) or (a.aaz217=c.aaz217 and a.aka130=52)) and a.aac001=d.aac001 and a.aka077=0 and c.aae100=1 ";
		sql5 = " and a.ekz025 = '"+ekz025+"'";
		querytj = sql1+sql2+sql3+sql4+sql5+sql6+sql7+sql8;
		querySQL+=querytj;
	}
	else{
		//在kc25里查全部
		querytj = sql1+sql2+sql3+sql4+sql6+sql7+sql8;
		querySQL+=querytj;
	}
	//odin.alert("sql:"+querySQL);
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
	//querySum(querytj,querySumInfoSuccess,null);
}

function querySumInfoSuccess(response){
      document.all.akc264.value=response.data[0][0]   ;  
      document.all.elc007.value=response.data[0][1]   ;  
      document.all.ekb065.value=response.data[0][2]   ;  
      document.all.ekb066.value=response.data[0][3]   ;  
      document.all.akb067.value=response.data[0][4]   ;  
      document.all.ake039.value=response.data[0][6]   ;  
      document.all.ake029.value=response.data[0][7]   ;  
      document.all.ake035.value=response.data[0][8]   ;  
      document.all.ake026.value=response.data[0][9]   ;  
      document.all.eke024.value=response.data[0][10]  ;  
      document.all.ake043.value=response.data[0][11]  ;  
      document.all.ake032.value=response.data[0][12]  ;  
      document.all.ake034.value=response.data[0][13]  ;  
      document.all.ake036.value=response.data[0][14]  ;  
      document.all.ake046.value=response.data[0][14]  ;  
      
      document.all.eke048.value=response.data[0][15]  ; 
      document.all.eke046.value=response.data[0][16]  ; 
      document.all.eke045.value=response.data[0][17]  ; 
      document.all.eke133.value=response.data[0][18]  ; 
      document.all.bcdbzf.value=response.data[0][7]+response.data[0][18];
      
      document.all.sbje.value=odin.round((response.data[0][1]-response.data[0][7]-response.data[0][18]),4);
      document.all.ake046.value=response.data[0][19]  ;
      document.all.ame001.value=response.data[0][20]  ;  
}
	///////////////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\


//选定数据审核通过
function doVerify(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='0'){
		alert("只能对未登帐数据进行登帐操作");
		return false;
	}
	document.all.flag.value = "1";
	document.all.operatedes.value= "部分登帐";
	selectsave();
}
//选定数据审核不通过
function unSave(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='1'){
		alert("只能对未结算数据进行取消登帐");
		return false;
	}
	document.all.flag.value = "-1";
	document.all.operatedes.value= "部分取消登帐";
	selectsave();
}
//只对选定的数据进行审核
function selectsave(){
	var store = odin.ext.getCmp('grid1').store;
  	/*var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true){
  	       isCheck = true;
  	    }
  	}
  	if(isCheck==false){
  	   alert("请选择数据");
  	}else{*/
  		//odin.getGridJsonData("grid1");
  		var gridItemStore=Ext.getCmp("grid1").store;
		var grid1Data=new Array();
		var j=0;
  		for(var i=0;i<gridItemStore.data.length;i++){
			if(gridItemStore.data.itemAt(i).get('check')){	
				grid1Data[j]={};
				for(k in gridItemStore.data.itemAt(i).data){
					grid1Data[j][k]=gridItemStore.data.itemAt(i).data[k];
				}
				j++;
			}		 
		}
		var store = Ext.util.JSON.encode(grid1Data);//把数组打包成json
	   		document.all.grid1Data.value=store;
	   		//alert(document.all.grid1Data.value);
	    	if(store==""){
	    		alert("请选择要保存的项目");
	    		return;
	    }
	    odin.submit(document.BenefitVerifyForm2,auditSuccess,null); //传到save方法
	//}
}
function auditSuccess(){
	alert("操作成功！");
	onQuery();
}
//////////////批量审核通过////////
function doSave(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='0'){
		alert("只能对未登帐数据进行登帐操作");
		return false;
	}
	document.all.flag.value='2';
	document.all.operatedes.value= "批量登帐";
	allsave();
}
///////////////批量审核不通过////////////
function doUnsave(){
	var ekz025_1=document.all.ekz025_1.value;
	if(ekz025_1!='1'){
		alert("只能对未结算数据进行取消登帐");
		return false;
	}
	document.all.flag.value='-2';
	document.all.operatedes.value= "批量取消登帐";
	allsave();
}
//批量操作
function allsave(){
	var ekz025_1=document.all.ekz025_1.value;
	document.all.param1.value = MDParam.param1;
	if(ekz025_1!=document.all.ekz025.value){
	 	alert("请先查询");
	 	return;
	}
	var aaz107=document.all.aaz107.value;
	var ekf004=document.all.ekf004.value;
	if(document.all.all.checked==false){
		if( aaz107.replace(/(-)/g,"").length==0&&ekf004.replace(/(-)/g,"").length==0){
			alert("请先选择医院,管理员或全选");
			return;
		}
	}
	var operatedes=document.all.operatedes.value;
	if(confirm(" 确认 "+operatedes+"？'  ")){
		odin.submit(document.ExpenseVerifyForm,batchVerifySuccess,null); //传到save方法
	}
}
function batchVerifySuccess(){
	alert("批量操作成功！");
	onQuery();
}

/////////////////////////////////\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\\


function doDbClick1(grid,rowIndex,event){
 	var ds=grid.store.data;
   	var aaz216=ds.itemAt(rowIndex).get("aaz216");
   	var aae283=ds.itemAt(rowIndex).get("aae283");
   	var aka063='0';
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/hospitalizeexpenseverifyquery/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063="+aka063,null,"help:no;status:no;dialogWidth:65;dialogHeight:43");
}

/////////////////双击弹出框架/////////////////////////
function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	queryItem(aaz216,itemQuerySuccess,null);      
}
function itemQuerySuccess(response){
    var grid1Data = new Array(response.data.queryList_yp.length);
		for(var i=0;i<response.data.queryList_yp.length;i++){	
			grid1Data[i]=new Ext.data.Record({});
			grid1Data[i].data.eke057=(response.data.queryList_yp[i])[0];
			grid1Data[i].data.ake007=(response.data.queryList_yp[i])[18];
			grid1Data[i].data.ake001=(response.data.queryList_yp[i])[1];
			grid1Data[i].data.ake002=(response.data.queryList_yp[i])[2];
			grid1Data[i].data.ake005=(response.data.queryList_yp[i])[16];
			grid1Data[i].data.ake006=(response.data.queryList_yp[i])[17];
			grid1Data[i].data.aka067=(response.data.queryList_yp[i])[3];
			grid1Data[i].data.aka068=(response.data.queryList_yp[i])[4];
			grid1Data[i].data.akc226=(response.data.queryList_yp[i])[5];
			grid1Data[i].data.aae019=(response.data.queryList_yp[i])[6];
			grid1Data[i].data.aka069=(response.data.queryList_yp[i])[7];
			grid1Data[i].data.akc228=(response.data.queryList_yp[i])[8];
			grid1Data[i].data.aac001=(response.data.queryList_yp[i])[9];
			grid1Data[i].data.aaz107=(response.data.queryList_yp[i])[10];
			grid1Data[i].data.aaz216=(response.data.queryList_yp[i])[11];
			grid1Data[i].data.aaz217=(response.data.queryList_yp[i])[12];
			grid1Data[i].data.aaz213=(response.data.queryList_yp[i])[13];
			grid1Data[i].data.aaz210=(response.data.queryList_yp[i])[14];
			grid1Data[i].data.kbje=odin.round((response.data.queryList_yp[i])[6] - (response.data.queryList_yp[i])[8],2);
			grid1Data[i].data.aka061=(response.data.queryList_yp[i])[15];
		}
		var grid2Data = new Array(response.data.queryList_zl.length);
		for(var i=0;i<response.data.queryList_zl.length;i++){	
			grid2Data[i]=new Ext.data.Record({});
			grid2Data[i].data.eke057=(response.data.queryList_zl[i])[0];
			grid2Data[i].data.ake007=(response.data.queryList_zl[i])[18];
			grid2Data[i].data.ake001=(response.data.queryList_zl[i])[1];
			grid2Data[i].data.ake002=(response.data.queryList_zl[i])[2];
			grid2Data[i].data.ake005=(response.data.queryList_zl[i])[16];
			grid2Data[i].data.ake006=(response.data.queryList_zl[i])[17];
			grid2Data[i].data.aka067=(response.data.queryList_zl[i])[3];
			grid2Data[i].data.aka068=(response.data.queryList_zl[i])[4];
			grid2Data[i].data.akc226=(response.data.queryList_zl[i])[5];
			grid2Data[i].data.aae019=(response.data.queryList_zl[i])[6];
			grid2Data[i].data.aka069=(response.data.queryList_zl[i])[7];
			grid2Data[i].data.akc228=(response.data.queryList_zl[i])[8];
			grid2Data[i].data.aac001=(response.data.queryList_zl[i])[9];
			grid2Data[i].data.aaz107=(response.data.queryList_zl[i])[10];
			grid2Data[i].data.aaz216=(response.data.queryList_zl[i])[11];
			grid2Data[i].data.aaz217=(response.data.queryList_zl[i])[12];
			grid2Data[i].data.aaz213=(response.data.queryList_zl[i])[13];
			grid2Data[i].data.aaz210=(response.data.queryList_zl[i])[14];
			grid2Data[i].data.kbje=odin.round((response.data.queryList_zl[i])[6] - (response.data.queryList_zl[i])[8],2);
			grid2Data[i].data.aka061=(response.data.queryList_zl[i])[15];
		}
		var obj ={};
		obj.grid1Data=grid1Data;
		obj.grid2Data=grid2Data;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/applyespecially/ApplyEspecially_info.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
}
///////////////////定点医疗机构查询///////////
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
			document.all.aae044.value=rs.aae044;   
			document.all.aaz107.value=rs.aaz107;
			odin.setSelectValue("akb020",rs.aae044);
	}
}
function getInfo(record,index){
	document.all.aaz107.value=record.get('key');
	document.all.aae044.value=record.get('value'); 
	odin.setSelectValue("akb020",record.get('value'));	
}
////////////////时间格式调整///////////////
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
}
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function costList(costlist,params,record,rowIndex){
	var row= rowIndex;
	var ekz025=record.data.ekz025;
	var aaz216=record.data.aaz216;
	var aae283=record.data.aae283;
	var ekz025=record.data.ekz025;
	var eke111=record.data.eke111;
	if(eke111== null){
		eke111="";
	}
	return	"<a href='javascript:showDetail1("+aaz216+"," +aae283+"," +ekz025+ ")'>  "+eke111+"  </a>";		
}

function showDetail1(aaz216,aae283,ekz025){
	if(ekz025=='2'||ekz025=='3'||ekz025=='4'||ekz025=='5'){
		alert("该费用已经月结算过");
		return false;
	}
	var obj={};
		obj.aaz216=aaz216;
		obj.aae283=aae283;
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/expenseverify/expenseVerify_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
	if(rs){
		var dto={};
			dto.aaz216=aaz216;
			dto.aae283=aae283;
			dto.eke111=rs.eke111;
		saveEke111Time(dto,success1,fail);
	}	
}
function success1(response){
	alert("操作成功");
	onQuery();
}
function fail(response){
	alert("操作不成功");
}
function expPersonInfo(){
	fileNameSim = "结算记录导出";
	sheetNameSim = "结算记录导出";
	querySQLSim = DCML;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}



