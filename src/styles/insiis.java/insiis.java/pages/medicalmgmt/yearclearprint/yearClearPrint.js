
var data1="";
var sql = "";

function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do?c=1",null,"help:no;status:yes;dialogWidth:50;dialogHeight:35");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue("aae044",rs.aae044);
	}
}

function getInfo(record,index){
 	document.all.aaz107.value=record.get('key');
}

function onQuery(){
	var queryDTO = {};
	var sql1="";
 	if((document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0||
 	document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0)){
 		alert("请先选择时间！");
 		return;
 	}
   	if(document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake056>="+document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
    if(document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake056<="+document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aaz107="+document.all.aaz107.value;
   	}
	if(document.all.aae011.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aae011="+document.all.aae011.value;
   	}
	if(document.all.eae020.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		var cc=document.all.eae020.value;
		if(document.all.eae020.value==20){
			cc="20,24";
		}
		if(document.all.eae020.value=="100"){
			sql1 += " and a.eke108 in('20','25','27')";
		}else{
			sql1 += " and a.eke108 in('"+document.all.eae020.value+"' )";
		}
	}
	if(document.all.ekf004.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and b.ekf004='"+document.all.ekf004.value+"'";
	}
	
	var querySQL="select a.aae016,a.aka018,b.aae044,b.aae008,b.aae009," +
			" b.aae010,a.AAZ308,a.AAZ272,a.AAA027,a.AAZ107," +
			" a.AKB020,a.AKA028,a.EKE108 eae020,a.AAE030,a.AAE031,a.AKE056,a.AKB079," +
			" a.akb065,a.akb068,a.ekb102,a.ekb103,a.ekb104,a.ekb105,a.ekb108,a.ekb109," +
			" a.ekb110,a.ekb111,a.akc264,a.aae013 " +
			" from kf25 a,kb01 b " +
			" where a.aaz107=b.aaz107 and eaz002='1' and a.aae016 in ('0','1') "+sql1+"";
	
	var params = {};
  	params.querySQL = querySQL;
    params.sqlType = "SQL";
	var req = odin.commonQuery(params,odin.ajaxSuccessFunc,null,false,false);
	data1 = odin.ext.decode(req.responseText).data.data;
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}


function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data;	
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
	if(obj.value<document.all.ake056_bg.value){
		alert("开始时间不能大于结束时间！");
		obj.value="";
	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function allprintnew(){
	var aaz272 ="";
	if(data1!=null&&data1.length>0){
		for(i=0;i<data1.length;i++){
			if(i==data1.length-1){
				aaz272=aaz272+data1[i].aaz272	;
			}else{
 			 	aaz272=aaz272+	data1[i].aaz272+",";
			}
 		}
 		if(document.all.bfny.value.replace(/(^\s*)|(\s*$)/g, "").length<8){
 			alert("请先填写正确拨付年月");
 			return;
 		}
 	   	var bfny=document.all.bfny.value.substr(0,4)+"年"+document.all.bfny.value.substr(4,2)+"月"+document.all.bfny.value.substr(6,2)+"日";;
		if(document.all.bfny2.value.replace(/(^\s*)|(\s*$)/g, "").length>5){
			bfny=bfny+"-"+document.all.bfny2.value.substr(0,4)+"年"+document.all.bfny2.value.substr(4,2)+"月"+document.all.bfny2.value.substr(6,2)+"日";;
 		}
// 		odin.alert(sql);
 		var ake056_bg = document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
 		var ake056_ed = document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
 		var aaz107 = document.all.aaz107.value;
 		if(aaz107 == null || aaz107==""){
 			aaz107 = "-1";
 		}
 		var aae011 = document.all.aae011.value;
 		if(aae011 == null || aae011==""){
 			aae011 = "-1";
 		}
 		var eke108 = document.all.eae020.value;
 		if(eke108=="100"){
 			eke108 ="'20','25','27'";
 		}else if(eke108=="20"){
 			eke108 ="20";
 		}else if(eke108=="25"){
 			eke108 ="25";
 		}else if(eke108=="27"){
 			eke108 ="27";
 		}
 		var ekf004 = document.all.ekf004.value;
 		if(ekf004 == null || ekf004==""){
 			ekf004 = "-1";
 		}
 		odin.billPrint("JX20210521","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+"全部定点机构",true);
 		odin.billPrint("JX20210522","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+"全部定点机构",true);
 		odin.billPrint("JX20210526","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+"全部定点机构",true);
 		odin.billPrint("JX20210523","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004,true);
 		odin.billPrint("JX20210524","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004,true);
 		odin.billPrint("JX20210525","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004,true);
    	
 	}else{
 		alert("请选择已结算数据!");
 		return;
 	}
}

function doSaveallnew(){
	var aaz272 ="";
	if(data1!=null&&data1.length>0){
		for(i=0;i<data1.length;i++){
			if(i==data1.length-1){
				aaz272=aaz272+data1[i].aaz272	;
			}else{
 			 	aaz272=aaz272+	data1[i].aaz272+",";
			}
 		}
 		if(document.all.bfny.value.replace(/(^\s*)|(\s*$)/g, "").length<8){
 			alert("请先填写正确拨付年月");
 			return;
 		}
 		divideIntoGroupsByAaz107(aaz272,divideIntoGroupsByAaz107Success,divideIntoGroupsByAaz107Fail);
 	}else{
 		alert("请选择已结算数据!");
 		return;
 	}
}
function divideIntoGroupsByAaz107Success(response){
	
	var bfny=document.all.bfny.value.substr(0,4)+"年"+document.all.bfny.value.substr(4,2)+"月"+document.all.bfny.value.substr(6,2)+"日";;
	var djl001=document.all.djl001.value;
	if(document.all.bfny2.value.replace(/(^\s*)|(\s*$)/g, "").length>5){
		bfny=bfny+"-"+document.all.bfny2.value.substr(0,4)+"年"+document.all.bfny2.value.substr(4,2)+"月"+document.all.bfny2.value.substr(6,2)+"日";;
 	}
	for(var i=0;i<response.data.length;i++){
		var result = response.data[i].split(",");
		var aae044 = result[0];
		var aae044Length = result[0].length;
		var aaz272 = response.data[i].substr(aae044Length+1);
		if(djl001=='1'||djl001==null||djl001==''){
		if(i==0){
			odin.billPrint("JX20210519","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
    	
		}else{
			odin.billPrint("JX20210519","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
    	
		}
			
		}
	}
	for(var i=0;i<response.data.length;i++){
		var result = response.data[i].split(",");
		var aae044 = result[0];
		var aae044Length = result[0].length;
		var aaz272 = response.data[i].substr(aae044Length+1);
		if(djl001=='2'||djl001==null||djl001==''){
		if(i==0){
			odin.billPrint("JX20210520","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
			odin.billPrint("JX20210527","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
		}else{
			odin.billPrint("JX20210520","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
    		odin.billPrint("JX20210527","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
		}
		}
	}
}

function divideIntoGroupsByAaz107Fail(response){
	odin.showErrorMessage();
}

function doSavenew(){
	var aaz272 ="";
	var store = odin.ext.getCmp('grid1').store;
	var d="0";
	for(i=0;i<store.getCount();i++){
		var rs = store.getAt(i);
	 	if(rs.get('check')==true){
 			aaz272=aaz272+rs.get('aaz272')+",";
			d="1";
	 	}
	}
	if(d=="1"){
		divideIntoGroupsByAaz107(aaz272,divideIntoGroupsByAaz107Success2,divideIntoGroupsByAaz107Fail2);
	}else{
		alert("请选择已结算数据!");
 		return;
	}
}


function divideIntoGroupsByAaz107Success2(response){

	
	var bfny=document.all.bfny.value.substr(0,4)+"年"+document.all.bfny.value.substr(4,2)+"月"+document.all.bfny.value.substr(6,2)+"日";;
	if(document.all.bfny2.value.replace(/(^\s*)|(\s*$)/g, "").length>5){
		bfny=bfny+"-"+document.all.bfny2.value.substr(0,4)+"年"+document.all.bfny2.value.substr(4,2)+"月"+document.all.bfny2.value.substr(6,2)+"日";;
 	}
	for(var i=0;i<response.data.length;i++){
		var result = response.data[i].split(",");
		var aae044 = result[0];
		var aae044Length = result[0].length;
		var aaz272 = response.data[i].substr(aae044Length+1);
		if(i==0){
			odin.billPrint("JX20210519","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
			odin.billPrint("JX20210520","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
			odin.billPrint("JX20210527","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
		}else{
			odin.billPrint("JX20210519","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
			odin.billPrint("JX20210520","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
			odin.billPrint("JX20210527","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
		}
	}

}

function divideIntoGroupsByAaz107Fail2(response){
	odin.showErrorMessage();
}

var fileNameSim = "明细记录导出";
var sheetNameSim ="明细记录导出";
var querySQLSim = "";

function expMyExcelMX(){
	fileNameSim = "定点机构拨付明细数据";
	sheetNameSim = "定点机构拨付明细数据";
	
	var sql1="";
 	if((document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0||
 		document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0)){
 		alert("请先选择时间！");
 		return;
 	}
 	if(document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aae002="+document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	if(document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake056>="+document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
    if(document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.ake056<="+document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
   	}
   	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aaz107="+document.all.aaz107.value;
   	}
	if(document.all.aae011.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and a.aae011="+document.all.aae011.value;
   	}
	if(document.all.eae020.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		var cc=document.all.eae020.value;
		if(document.all.eae020.value==20){
			cc="20,24";
		}
		if(document.all.eae020.value=="100"){
			sql1 += " and a.eke108 in('20','25','27')";
		}else{
			sql1 += " and a.eke108 in("+document.all.eae020.value+" )";
		}
	}
	if(document.all.ekf004.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		sql1 += " and b.ekf004='"+document.all.ekf004.value+"'";
	}
	
	var querySQL=" Select b.Aae044 定点机构,a.Aaz107 定点机构编码,f_Getaa10('EAE0201',a.Eke108) 险种类型,a.Aae011 经办人,a.Ake056 经办日期," +
                 " a.Aae030 开始日期,a.Aae031 结束日期,a.Akb065 总费用,a.Akb079 住院次数,a.akb068 年终本地统筹基金拨付总额," +
                 " a.ekb102 月度结算按项目支付额合计,a.ekb103 月度DRGS支付额合计,a.ekb104 月度本地高倍率追加金额合计,a.ekb105 月度异地高倍率追加金额合计," +
	             " a.ekb108 月度异地调整金额合计,a.ekb109 年终异地参保人调整金额,a.ekb110 年终DRGS统筹基金拨付总额,a.ekb111  年终DRGS清算金额," +
	             " a.akc264 实际支付金额,a.aae013 备注 " +
				 " from kf25 a,kb01 b " +
				 " where a.aaz107=b.aaz107 and eaz002='1' and a.aae016 in ('0','1') "+sql1+"";

    querySQLSim = querySQL; 
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}


