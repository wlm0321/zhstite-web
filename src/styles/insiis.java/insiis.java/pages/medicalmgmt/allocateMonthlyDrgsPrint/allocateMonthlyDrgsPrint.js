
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
	//document.all.akb020.value=record.get('value'); 
}
function onQuery(){
	var queryDTO = {};
	var sql1="";
 	if((document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0||document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0)
 	&&document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0){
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
	var akb022=document.all.akb022.value;
	
	
	if(akb022!=null&&akb022!=""){
		if(akb022=="1"){
			sql1 += " and (b.akb022='"+akb022+"' or b.aaz107 in (31010020014,31010020007,31010020002)) ";
		} else {
			sql1 += " and b.akb022='"+akb022+"'";
		}
	}
	
	//根据DRGs选项查询机构
    var drgs = document.all.drgs.value;
    if(drgs.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
    	if(drgs =='1'){
    	  sql1 += " and (a.aaz107 In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') Or a.aaz107 = 33040020002)";
    	}else{
    	  sql1 += " and (a.aaz107 Not In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') And a.aaz107 <> 33040020002)"
    	}
   	} 
	
	if(akb022=='4' && MDParam.param1=='4'){
    	sql1 += " and b.aaz107 in (31010020014,31010020007,31010020002) " ;
    } else if(akb022=='4' && MDParam.param1=='56') {
    	sql1 += " and b.aaz107 not in (31010020014,31010020007,31010020002) " ;
    }
	var querySQL="select b.aae044, a.AAZ002,a.AAZ308,a.AAZ272,a.AAA027,a.AAZ107,a.AKB020," +
			" a.AKA028,a.EKE108,a.EAE020,a.AAE030,a.AAE031,a.AAE209,a.AKE056,a.AKB079," +
			" a.EKB009,a.EKB012,a.EKB013,a.AKB065,a.EKB014,a.EKB015,nvl(a.ake046,0) ake046,a.AKB066,a.AKB067," +
			" decode(a.eke108,'25',0,a.ekb001) Ekb001,a.EKB002,a.EKB003,a.EKB017,a.EKB004,a.EKB005,a.AKB068,a.EKB016,a.AKB069," +
			" a.EKB011,a.AKB082,a.AKB090,a.AKB094,a.AKC264,a.AKA018,a.AKE058,a.EKZ002,a.AAE011," +
			" a.AAE036,a.EAZ003,a.EAZ004,a.EAZ002,a.AAE016,a.AAE014,a.AAE015,a.AAE013,a.EKB018," +
			" a.EKB019,a.EKB020,a.EKB021,a.EKB022,a.EKB023,a.EKB024,a.EKB025,a.EKB026,a.EKB027,a.EKB028,a.EKB029, " +
			"  Nvl(a.Ekb036,0) Ekb0361,Nvl(a.Ekb034,0) Ekb0341,Nvl(a.Ekb016,0) Ekb0161," +
			" decode(a.eke108,'25',a.ekb001,0) ekb001a,a.ekb001 ekb001b, nvl(a.akb070,0) akb070,nvl(a.akb071,0) akb071, "+
			" a.ekb102,a.ekb103,a.ekb104,a.ekb105,a.ekb106,a.ekb107,a.ekb108 " +
			" from kf24 a,kb01 b " +
			" where a.eaz002 in ('0', '1') and a.aaz107=b.aaz107 and a.aae016 in('0','1') "+sql1+"";


    querySQL += "union all select b.aae044, a.AAZ002,a.AAZ308,a.AAZ272,a.AAA027,a.AAZ107,a.AKB020," +
			" a.AKA028,a.EKE108,a.EAE020,a.AAE030,a.AAE031,a.AAE209,a.AKE056,a.AKB079," +
			" a.EKB009,a.EKB012,a.EKB013,a.AKB065,a.EKB014,a.EKB015,nvl(a.ake046,0) ake046,a.AKB066,a.AKB067," +
			" decode(a.eke108,'25',0,a.ekb001) Ekb001,a.EKB002,a.EKB003,a.EKB017,a.EKB004,a.EKB005,a.AKB068,a.EKB016,a.AKB069," +
			" a.EKB011,a.AKB082,a.AKB090,a.AKB094,a.AKC264,a.AKA018,a.AKE058,a.EKZ002,a.AAE011," +
			" a.AAE036,a.EAZ003,a.EAZ004,a.EAZ002,a.AAE016,a.AAE014,a.AAE015,a.AAE013,a.EKB018," +
			" a.EKB019,a.EKB020,a.EKB021,a.EKB022,a.EKB023,a.EKB024,a.EKB025,a.EKB026,a.EKB027,a.EKB028,a.EKB029, " +
			"  Nvl(a.Ekb036,0) Ekb0361,Nvl(a.Ekb034,0) Ekb0341,Nvl(a.Ekb016,0) Ekb0161," +
			" decode(a.eke108,'25',a.ekb001,0) ekb001a,a.ekb001 ekb001b, nvl(a.akb070,0) akb070,nvl(a.akb071,0) akb071, "+
			" 0 ekb102,0 ekb103,0 ekb104,0 ekb105,0 ekb106,0 ekb107,0 ekb108 " +
			" from kf20 a,kb01 b " +
			" where a.eaz002 in ('0', '1') and a.aaz107=b.aaz107 and a.aae016 in('0','1') "+sql1+"";


	var params = {};
		sql = " select aaz272 from kf24 a,kb01 b where a.aaz107=b.aaz107 and  a.eaz002='1' " +sql1+" ";
	  	params.querySQL = " select aaz272 from kf24 a,kb01 b where a.aaz107=b.aaz107 and  a.eaz002 in ('0', '1') " +sql1+" union all select aaz272 from kf20 a,kb01 b where a.aaz107=b.aaz107 and  a.eaz002 in ('0', '1') " +sql1+" ";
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


function seriousprint(){

  if(data1!=null&&data1.length>0){
  var ake056_bg = document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
  var ake056_ed = document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
 
  var aae002=document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
  if(document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length<=0){
		aae002="'-1'";
   	}
   	
  var aae011 = document.all.aae011.value;
  
  if(aae011 == null || aae011==""){
 	aae011 = "-1";
   }
   
  var ekf004 = document.all.ekf004.value;
  
  if(ekf004 == null || ekf004==""){
 	ekf004 = "-1";
 	}
  
  var drgs = document.all.drgs.value;
  if(drgs==0 || drgs==""){
 	 drgs='-1';
   } 
    
  var aaz107=document.all.aaz107.value;
  if(aaz107==0 || aaz107==""){
    aaz107="'-1'";
  }	
  
  var eke108 = document.all.eae020.value;
 	if(eke108=="100"){
 	 eke108 ="'20','25','27'";
 	}else if(eke108=="25"){
 	 eke108 ="'25'"	;
 	}else{
 	 eke108="'20','27'";
 	}
 	
 if(document.all.bfny.value.replace(/(^\s*)|(\s*$)/g, "").length<8){
 	alert("请先填写正确拨付年月");
 	return;
 }
 
 var bfny=document.all.bfny.value.substr(0,4)+"年"+document.all.bfny.value.substr(4,2)+"月"+document.all.bfny.value.substr(6,2)+"日";;
   if(document.all.bfny2.value.replace(/(^\s*)|(\s*$)/g, "").length>5){
	 bfny=bfny+"-"+document.all.bfny2.value.substr(0,4)+"年"+document.all.bfny2.value.substr(4,2)+"月"+document.all.bfny2.value.substr(6,2)+"日";;
 }
    	 
  var akb022 = document.all.akb022.value;

  if(akb022=='1'){
   odin.billPrint("JX20210720",""," ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aae011 "+aae011+" ekf004 "+ekf004+" drgs "+drgs+" aae002 "+aae002+" aaz107 "+aaz107+" bfny "+bfny,true);
   odin.billPrint("JX20210723",""," ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aae011 "+aae011+" ekf004 "+ekf004+" drgs "+drgs+" aae002 "+aae002+" aaz107 "+aaz107+" eke108 "+eke108,true);
   
  }else{
    alert('请选择本地数据');
  }
  
  
  }else{
    alert("请选择已结算数据!");
 	return;
  }


}

function easyprint(){

  if(data1!=null&&data1.length>0){
  var ake056_bg = document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
  var ake056_ed = document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
 
  var aae002=document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "");
  if(document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length<=0){
		aae002="'-1'";
   	}
   	
  var aae011 = document.all.aae011.value;
  
  if(aae011 == null || aae011==""){
 	aae011 = "-1";
   }
   
  var ekf004 = document.all.ekf004.value;
  if(ekf004 == null || ekf004==""){
 	ekf004 ="-1";
 	}
  
  var drgs = document.all.drgs.value;
  if(drgs == null || drgs==""){
 	 drgs='-1';
   } 
    	
  var aaz107=document.all.aaz107.value;
  if(aaz107==0 || aaz107==""){
     aaz107= "'-1'" ;
  }
    	 
  var eke108 = document.all.eae020.value;
 	if(eke108=="100"){
 	 eke108 ="'20','25','27'";
 	}else if(eke108=="25"){
 	 eke108 ="'25'"	;
 	}else{
 	 eke108="'20','27'";
 	}
 	
   if(document.all.bfny.value.replace(/(^\s*)|(\s*$)/g, "").length<8){
 		alert("请先填写正确拨付年月");
 	    return;
 	}
    var bfny=document.all.bfny.value.substr(0,4)+"年"+document.all.bfny.value.substr(4,2)+"月"+document.all.bfny.value.substr(6,2)+"日";;
	 if(document.all.bfny2.value.replace(/(^\s*)|(\s*$)/g, "").length>5){
	   bfny=bfny+"-"+document.all.bfny2.value.substr(0,4)+"年"+document.all.bfny2.value.substr(4,2)+"月"+document.all.bfny2.value.substr(6,2)+"日";;
 	}
 		  	 
  var akb022 = document.all.akb022.value;
  if(akb022=='1'){
   odin.billPrint("JX20210908",""," ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aae011 "+aae011+" ekf004 "+ekf004+" drgs "+drgs+" aae002 "+aae002+" aaz107 "+aaz107+" bfny "+bfny,true);
   odin.billPrint("JX20210909",""," ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aae011 "+aae011+" ekf004 "+ekf004+" drgs "+drgs+" aae002 "+aae002+" aaz107 "+aaz107+" eke108 "+eke108,true);
   
  }else{
    alert('请选择本地数据');
  }
  
  
  }else{
    alert("请选择已结算数据!");
 	return;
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
 		var akb022 = document.all.akb022.value;
 		var drgs = document.all.drgs.value;
 		if(drgs.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length<=0){
 			drgs='-1';
    	 } 
		if(akb022=='1'){
	 		odin.billPrint("JX20201220","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+" drgs "+drgs+ " jbr "+g_username+ " aae044 "+"全部定点机构",true);
			odin.billPrint("JX20201221","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+" drgs "+drgs+ " jbr "+g_username,true);
			odin.billPrint("JX20201222","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+" drgs "+drgs+ " jbr "+g_username,true);
    	
    	}  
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
			odin.billPrint("JX20201223","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
    	
		}else{
			odin.billPrint("JX20201223","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
    	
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
			odin.billPrint("JX20201224","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
    	
		}else{
			odin.billPrint("JX20201224","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
    	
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
//	 		alert(rs.get('aaz272'));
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
			odin.billPrint("JX20201223","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
			odin.billPrint("JX20201224","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,true);
    	
		}else{
			odin.billPrint("JX20201223","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
			odin.billPrint("JX20201224","","aaz272 "+ aaz272   +" bfny  "+bfny+ " jbr "+g_username+ " aae044 "+aae044,false);
    	
		}
	}

}

function divideIntoGroupsByAaz107Fail2(response){
	odin.showErrorMessage();
}


function listprint(){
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
 		var akb022 = document.all.akb022.value;
 		
 		var drgs = document.all.drgs.value;
 		if(drgs.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length<=0){
 			drgs='-1';
    	 } 
		odin.billPrint("JX20201225","","ake056_bg "+ake056_bg+" ake056_ed "+ake056_ed+" aaz107 "+aaz107+" aae011 "+aae011+" eke108 "+eke108+" ekf004 "+ekf004+" akb022 "+akb022+" bfny  "+bfny+" drgs "+drgs+ " jbr "+g_username,true);
 	}else{
 		alert("请选择已结算数据!");
 		return;
 	}
}

var fileNameSim = "明细记录导出";
var sheetNameSim ="明细记录导出";
var querySQLSim = "";

function expMyExcelMX(){
	fileNameSim = "定点机构拨付明细数据";
	sheetNameSim = "定点机构拨付明细数据";
	
	var sql1="";
 	if((document.all.ake056_bg.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0||document.all.ake056_ed.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0)
 	&&document.all.aae002.value.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length==0){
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
	var akb022=document.all.akb022.value;
	if(akb022!=null&&akb022!=""){
		if(akb022=="1"){
			sql1 += " and (b.akb022='"+akb022+"' or b.aaz107 in (31010020014,31010020007,31010020002)) ";
		} else {
			sql1 += " and b.akb022='"+akb022+"'";
		}
	}
	
	//根据DRGs选项查询机构
    var drgs = document.all.drgs.value;
    if(drgs.replace(/(-)/g,"").replace(/(^\s*)|(\s*$)/g, "").length>0){
    	if(drgs =='1'){
    	  sql1 += " and (a.aaz107 In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') Or a.aaz107 = 33040020002)";
    	}else{
    	  sql1 += " and (a.aaz107 Not In (Select t.aaz107 From Kb01_drgs t Where t.aae100='1') And a.aaz107 <> 33040020002)"
    	}
   	} 
	
	if(akb022=='4' && MDParam.param1=='4'){
    	sql1 += " and b.aaz107 in (31010020014,31010020007,31010020002) " ;
    } else if(akb022=='4' && MDParam.param1=='56') {
    	sql1 += " and b.aaz107 not in (31010020014,31010020007,31010020002) " ;
    }
	var querySQL=" Select b.Aae044 定点机构,a.Aaz107 定点机构编码,f_Getaa10('EAE0201',a.Eke108) 险种类型,a.Aae011 经办人,a.Ake056 经办日期," +
                 " a.Aae030 开始日期,a.Aae031 结束日期,a.Akb065 总费用,a.Ekb009 门诊次数,a.Akb079 住院次数,a.Ekb022 家庭病床人次," +
                 " a.Ekb021 规定病人次,a.Ekb014 + a.Ekb015 + a.Ake046 个人账户,a.Akb068 统筹基金,a.Ekb002 公务员补,a.Ekb005 单位补助," +
	             " a.Ekb017 二乙基金,a.Ekb004 劳模基金,a.Ekb003 离休基金,a.Ekb036 残保基金,a.Ekb034 优抚基金,a.Ekb016 医疗救助, 0 补充保险," +
	             " a.Ekb001 大病保险,a.Ekb103 Drgs支付额,a.Ekb104 本地追加金额,a.Ekb106 住院未列drgs金额,a.Ekb105 异地追加金额," +
	             " a.Ekb108 异地调整,a.Akb094 社保支付,a.Ekb020 审核扣款,a.Akb070 诚信金扣款,a.Akb071 阳光医保审核扣款,a.Akc264 社保实付 " +
				 " from kf24 a,kb01 b " +
				 " where a.eaz002 in ('0', '1') and a.aaz107=b.aaz107 and a.aae016 in('0','1') "+sql1+"";

    querySQL += " Union All Select b.Aae044 定点机构,a.Aaz107 定点机构编码,f_Getaa10('EAE0201', a.Eke108) 险种类型,a.Aae011 经办人,a.Ake056 经办日期," +
                " a.Aae030 开始日期,a.Aae031 结束日期,a.Akb065 总费用,a.Ekb009 门诊次数,a.Akb079 住院次数,a.Ekb022 家庭病床人次," +
                " a.Ekb021 规定病人次,a.Ekb014 + a.Ekb015 + a.Ake046 个人账户,a.Akb068 统筹基金,a.Ekb002 公务员补,a.Ekb005 单位补助," +
                " a.Ekb017 二乙基金,a.Ekb004 劳模基金,a.Ekb003 离休基金,a.Ekb036 残保基金,a.Ekb034 优抚基金,a.Ekb016 医疗救助,0 补充保险," +
                " a.Ekb001 大病保险,0 Drgs支付额,0 本地追加金额,0 住院未列drgs金额,0 异地追加金额,0 异地调整,a.Akb094 社保支付," +
                " a.Ekb020 审核扣款,a.Akb070 诚信金扣款,a.Akb071 阳光医保审核扣款,a.Akc264 社保实付" +
			       " from kf20 a,kb01 b " +
			       " where a.eaz002 in ('0', '1') and a.aaz107=b.aaz107 and a.aae016 in('0','1') "+sql1+"";
    querySQLSim = querySQL; 
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}


