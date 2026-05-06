var fileNameSim = "";
var sheetNameSim = "";
var querySQLSim = "";
var DCML="";
var DCMX="";

function getInfo(record,index){
	document.all.aaz1071.value=record.get('key'); 
	document.all.aae0441.value=record.get('value'); 
}
function savetoall(){
	document.all.flag.value = "3";
	var store = odin.ext.getCmp('grid1').store;
  	var isCheck = false;
  	for(i=0;i<store.getCount();i++){
  	    var rs = store.getAt(i);
  	    if(rs.get('check')==true&&(rs.get('aae016')=="0")){
  	       isCheck = true;
  	    }
  	}
  	isCheck=true;
  	if(isCheck==false){
  	   alert("请选择未复核通过记录");
  	}else{  
		odin.getGridJsonData("grid1");
		 	odin.submit(document.AllocateMonthlyVerifyForm,saveSuccess,null);
	}
}

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz1071.value=rs.aaz107;
		odin.setSelectValue("aae0441",rs.aae044);
	}	
}

function onQuery(){
	var aae030 = document.all.aae0301.value.replace(/(-)/g,"");//现拿月结算时间
	var aae031 = document.all.aae0311.value.replace(/(-)/g,"");
	var aaz107 = document.all.aaz1071.value;//机构id
	
	var sql="";var sql1="";var sql2="";var sql3="";
	if(aae031!=null&&aae031!=""){sql1=" and a.eke111 <='"+aae031+"' ";}
	if(aae030!=null&&aae030!=""){sql2=" and a.eke111 >='"+aae030+"' ";}
	if(aaz107!=null&&aaz107!=""){sql3=" and a.aaz107 ='"+aaz107+"' ";}
	var hql="select d.aac003,c.aae008,c.aae009,c.aae010,a.eae020, "+//b.*
		"b.aaz308,b.aaz002,b.aae002,b.aac001,b.aaz159,b.aaz001,b.aaz217,b.akc190,b.amc026,to_char(b.amc020,'YYYY-MM-DD'),b.amc021,b.amc022, "+
		"b.amc028,b.emc001,b.eac079,b.eac080,b.eac081,b.eac082,b.emc002,b.emc003,b.eac044,b.eac045,b.eac046,b.aae013, "+
		"b.prseno,b.amc024,b.aka107,b.amc027,b.amc030,b.aaz313,b.akb020,b.alc200,b.aae005,b.alc202,b.aae006,b.aae007,b.amc031, "+
		"d.eac001,d.aae135,(SELECT AAE030 FROM AC20 WHERE aac001=d.aac001 and aae140='40' and aac031=1 and ROWNUM <= 1) as aae030 "+
		"from kc25_Sy a,mc09 b,mc08 c,ac01 d,kc29 e "+
		"where a.aae140='40' And a.aaz217 = e.aaz217 And b.akc190 = e.akc190 and a.aac001=b.aac001 And ((a.Aaz216 = c.Aaz217 And a.Aka130 = 51) Or (a.Aaz217 = c.Aaz217 And a.Aka130 = 52)) and a.aac001=d.aac001 and c.aae100='1' and a.EKZ025='3' ";
	sql = hql+sql1+sql2+sql3;
	DCML = "select d.aac003 as 姓名,d.eac001 as 手册号,(SELECT AAE030 FROM AC20 WHERE aac001=d.aac001 and aae140='40' and aac031=1 and ROWNUM <= 1) as 参保时间,"+
		"to_char(b.amc020,'YYYY-MM-DD') as 出生日期,"+
		"d.aae135 as 身份证号,DECODE(c.AMC026,'0106','难产剖宫产','0103','妊娠7个月（含7个月）以上生产或7个月以上早产',b.amc026) as 生育类型,"+
		"(select aaa103 from v_aa10 where aaa100='AAE008' and aaa102=c.AAE008) as 银行名称,c.aae009 as 银行户名,c.aae010 银行卡号,"+
		"b.eac044 as 生育医疗费补差,b.eac045 as 生育津贴,b.eac046 社保拨付金额 "+
		"from kc25_Sy a,mc09 b,mc08 c,ac01 d,kc29 e "+
		"where a.aae140='40' And a.aaz217 = e.aaz217 And b.akc190 = e.akc190 and a.aac001=b.aac001 And ((a.Aaz216 = c.Aaz217 And a.Aka130 = 51) Or (a.Aaz217 = c.Aaz217 And a.Aka130 = 52)) and a.aac001=d.aac001 and a.EKZ025='3' and c.aae100='1' "+
		sql1+sql2+sql3;;
	query0(sql,queryShtgSuccess,null);
}


function queryShtgSuccess(response){
	var grid1Store=Ext.getCmp("grid1").store;
	var grid1Data=new Array(response.data.length);
	for(var i=0;i<response.data.length;i++){
		grid1Data[i]=new Ext.data.Record({});
		grid1Data[i].data.check=false;
		grid1Data[i].data.aka018='审核通过';
		grid1Data[i].data.aac003=response.data[i][0];
		grid1Data[i].data.aae008=response.data[i][1];
		grid1Data[i].data.aae009=response.data[i][2];
		grid1Data[i].data.aae010=response.data[i][3];
		grid1Data[i].data.eae020=response.data[i][4];
		grid1Data[i].data.aaz308=response.data[i][5];
		grid1Data[i].data.aaz002=response.data[i][6];
		grid1Data[i].data.aae002=response.data[i][7];
		grid1Data[i].data.aac001=response.data[i][8];
		grid1Data[i].data.aaz159=response.data[i][9];
		grid1Data[i].data.aaz001=response.data[i][10];
		grid1Data[i].data.aaz217=response.data[i][11];
		grid1Data[i].data.akc190=response.data[i][12];
		grid1Data[i].data.amc026=response.data[i][13];
		grid1Data[i].data.amc020=response.data[i][14];//数据异常
		grid1Data[i].data.amc021=response.data[i][15];
		grid1Data[i].data.amc022=response.data[i][16];
		grid1Data[i].data.amc028=response.data[i][17];
		grid1Data[i].data.emc001=response.data[i][18];
		grid1Data[i].data.eac079=response.data[i][19];
		grid1Data[i].data.eac080=response.data[i][20];
		grid1Data[i].data.eac081=response.data[i][21];
		grid1Data[i].data.eac082=response.data[i][22];
		grid1Data[i].data.emc002=response.data[i][23];
		grid1Data[i].data.emc003=response.data[i][24];
		grid1Data[i].data.eac044=response.data[i][25];
		grid1Data[i].data.eac045=response.data[i][26];
		grid1Data[i].data.eac046=response.data[i][27];
		grid1Data[i].data.aae013=response.data[i][28];//后空一格
		grid1Data[i].data.amc024=response.data[i][30];
		grid1Data[i].data.aka107=response.data[i][31];
		grid1Data[i].data.amc027=response.data[i][32];
		grid1Data[i].data.amc030=response.data[i][33];
		grid1Data[i].data.aaz313=response.data[i][34];
		grid1Data[i].data.akb020=response.data[i][35];
		grid1Data[i].data.alc200=response.data[i][36];
		grid1Data[i].data.aae005=response.data[i][37];
		grid1Data[i].data.alc202=response.data[i][38];
		grid1Data[i].data.aae006=response.data[i][39];
		grid1Data[i].data.aae007=response.data[i][40];
		grid1Data[i].data.amc031=response.data[i][41];
		grid1Data[i].data.eac001=response.data[i][42];
		grid1Data[i].data.aae135=response.data[i][43];
		grid1Data[i].data.aae030=response.data[i][44];
	}
	grid1Store.removeAll();
	grid1Store.add(grid1Data);
}



function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
	
	document.all.ekb036.value = ds.itemAt(rowIndex).get("ekb036");
	document.all.ekb034.value = ds.itemAt(rowIndex).get("ekb034");
	document.all.ekb016.value = ds.itemAt(rowIndex).get("ekb016");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb001a.value = ds.itemAt(rowIndex).get("ekb001a");
	document.all.ekb001b.value = ds.itemAt(rowIndex).get("ekb001b");
	
	document.all.aaz272.value = ds.itemAt(rowIndex).get("aaz272");
 	document.all.aae044_1.value = ds.itemAt(rowIndex).get("aae044");
 	document.all.aae030_1.value = ds.itemAt(rowIndex).get("aae030");
	document.all.aae031_1.value = ds.itemAt(rowIndex).get("aae031");
	document.all.akb065.value = ds.itemAt(rowIndex).get("akb065");
	document.all.ekb009.value = ds.itemAt(rowIndex).get("ekb009");
	document.all.akb079.value = ds.itemAt(rowIndex).get("akb079");
	document.all.ekb014.value = ds.itemAt(rowIndex).get("ekb014");
	document.all.ekb015.value = ds.itemAt(rowIndex).get("ekb015");
	document.all.ake046.value = ds.itemAt(rowIndex).get("ake046");
	document.all.akb068.value = ds.itemAt(rowIndex).get("akb068");
	document.all.ekb001.value = ds.itemAt(rowIndex).get("ekb001");
	document.all.ekb002.value = ds.itemAt(rowIndex).get("ekb002");
	document.all.ekb005.value = ds.itemAt(rowIndex).get("ekb005");
	document.all.ekb003.value = ds.itemAt(rowIndex).get("ekb003");
	document.all.ekb017.value = ds.itemAt(rowIndex).get("ekb017");
	document.all.ekb004.value = ds.itemAt(rowIndex).get("ekb004");
	document.all.akb094.value = ds.itemAt(rowIndex).get("akb094");
	document.all.akb082.value = ds.itemAt(rowIndex).get("akb082");
	document.all.akb090.value = ds.itemAt(rowIndex).get("akb090");
	document.all.akb069.value = ds.itemAt(rowIndex).get("akb069");
	document.all.akc264.value = ds.itemAt(rowIndex).get("akc264");
	document.all.akc2641.value=ds.itemAt(rowIndex).get("akc264");
	document.all.aae013.value = ds.itemAt(rowIndex).get("aae013");
	document.all.eaz002.value = ds.itemAt(rowIndex).get("eaz002");// 审核状态 为 1 的 表示审核通过
	document.all.ekb020.value = ds.itemAt(rowIndex).get("ekb020");
	document.all.ekb028.value = ds.itemAt(rowIndex).get("ekb028");
	document.all.ekb011.value = ds.itemAt(rowIndex).get("ekb011");
	document.all.ekb029.value = ds.itemAt(rowIndex).get("ekb029");
	document.all.ekb027.value = ds.itemAt(rowIndex).get("ekb027");
	document.all.ekb021.value = ds.itemAt(rowIndex).get("ekb021");
	document.all.ekb022.value = ds.itemAt(rowIndex).get("ekb022");
	document.all.akb070.value = ds.itemAt(rowIndex).get("akb070");
	document.all.akb071.value = ds.itemAt(rowIndex).get("akb071");
}

function save(){
	if(document.all.eaz002.value == "1"){
 		alert("数据已审核通过！不能再次操作！");
 		return null;
 	}
 	document.all.flag.value = "1";
 	odin.getGridJsonData("grid1");
 	odin.submit(document.BenefitMonthlyVerifyForm2,saveSuccess,null);
	/*var store = odin.ext.getCmp('grid1').store;
	var gridItemStore=Ext.getCmp("grid1").store;
	var grid1Data=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
			grid1Data[j]={};
			for(k in gridItemStore.data.itemAt(i).data){
				grid1Data[j][k]=gridItemStore.data.itemAt(i).data[k];
				if(k=='aaz308'){
					//alert("aaa:"+grid1Data[j][k]);
					save0(grid1Data[j][k],saveSuccess,null);
				}
			}
			j++;
		}		 
	}*/
}
function saveSuccess(){
	//odin.formClear(BenefitMonthlyVerifyForm);
	alert("审核通过！");
	onQuery();
}
function saveNoPass(){
	if(document.all.eaz002.value == "1"){
		alert("数据已审核通过！不能再次操作！");
		return null;	
	}
	var store = odin.ext.getCmp('grid1').store;
	var gridItemStore=Ext.getCmp("grid1").store;
	var grid1Data=new Array();
	var j=0;
	for(var i=0;i<gridItemStore.data.length;i++){
		if(gridItemStore.data.itemAt(i).get('check')){	
			grid1Data[j]={};
			for(k in gridItemStore.data.itemAt(i).data){
				grid1Data[j][k]=gridItemStore.data.itemAt(i).data[k];
				if(k=='aaz308'){
					//alert("aaa:"+grid1Data[j][k]);
					save1(grid1Data[j][k],saveNoPassSuccess,null);
					//odin.submit(document.AllocateMonthlyVerifyForm,saveNoPassSuccess,null);
				}
			}
			j++;
		}
	}
}
function saveNoPassSuccess(){
	alert("审核不通过！");
	//odin.formClear(AllocateMonthlyVerifyForm);
	onQuery();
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
	if(obj.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
		return false;
	}
	if(obj.value<document.all.aae0301.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function foreSee(){
	
}

function ekb011change(obj){
	var ekb011=document.all.ekb011.value;
	var akc2641=document.all.akc2641.value;
	if(odin.round((ekb011),4)<0){
		if(!confirm("确认调增吗！"+"\n"+"执行修改点 “确定”")){
	   		document.all.ekb011.value='0';
	   		document.all.akc264.value=document.all.akc2641.value;
	   		return;	  
	  	}
	   document.all.ekb011.style.background="#EEEE00";
	}
	if(odin.round((ekb011),4)>0){	
		if(!confirm("确认调减吗！"+"\n"+"执行修改点 “确定”")){
	   		document.all.ekb011.value='0';
			document.all.akc264.value=document.all.akc2641.value;
			return;	  
		}
		document.all.ekb011.style.color="#FF0000"; 	
	}

	if(odin.round((akc2641-ekb011),4)<0){
		alert("请输入正确扣款金额");
		document.all.ekb011.value='0';
		document.all.akc264.value=document.all.akc2641.value;
		return;
	}
 	document.all.akc264.value =odin.round((document.all.akc2641.value-document.all.ekb011.value),4)  ;
}

function openQueryList(){
	var obj ={};
	obj.aae030 = document.all.aae030.value;
	obj.aae031 = document.all.aae031.value;
	obj.aaz107 = document.all.aaz107.value;
	obj.eka024 = document.all.eka024.value;
	
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/expenseverify/ExpenseVerifyForQuery.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
}

function selectakb022(){
	document.all.akb022.value=document.all.akb0221.value;
}
function selecteae020(){
	document.all.eae020.value=document.all.eae0201.value;
	document.all.eke108.value=document.all.eae0201.value;
}
function expPersonInfo(){
	fileNameSim = "导出全部查询结果";
	sheetNameSim = "导出全部查询结果";
	querySQLSim = DCML;
	//odin.alert(DCML);
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}
function expMyExcelMX(){
	fileNameSim = "导出全部明细信息";
	sheetNameSim = "导出全部明细";
	querySQLSim=  DCMX;
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");
}


function opsenoToRollbackUrl(aaz308){
//aac001,eie001,aaz002,aic162,eic071,eic020,eic072
return "<input type='button' value='打印' onclick='print("+aaz308+")'/>"
}
function print(aaz308){
	//var aa=odin.ext.getCmp('list1').store.data.itemAt(nump-1);
	//document.all.aaz002.value=aa.get("aaz002");
	//document.all.aac001.value=aa.get("aac001");
	//document.all.eac001.value=aa.get("eac001");
	//document.all.aac003.value=aa.get("aac003");
	//odin.submit(YlZhuanYForm,saveSuccess,failfun);
	//setPrint(aa.get("aaz002"),aa.get("aac001"));
	setPrint(aaz308)
}
function setPrint(aaz308){
	//alert(aaz308);
	odin.billPrint("JX010101SY","","aaz308 "+aaz308,true);
}


