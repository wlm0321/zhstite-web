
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
//	if(obj.value<document.all.aae127_str.value){
//		alert("开始时间不能大于结束时间！");
//		obj.value="";
//	}
}

function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
	}
}

function query1(){
	if(document.all.aae016.value==""){
       alert("复核状态不能为空");
       return false;   
    }
  	 if(document.all.aae016.value=="1"||document.all.aae016.value=="2"){
       document.all.shtg.disabled=true;
       document.all.shbtg.disabled=true; 
    }else{
       document.all.shtg.disabled=false;
       document.all.shbtg.disabled=false;
    }
	odin.ext.getCmp('grid1').store.removeAll();
	var qemDTO = {};
	    qemDTO.eke037 = document.all.eke037.value;
	    qemDTO.ake003 = document.all.ake003.value;
		qemDTO.aaz107 = document.all.aaz107.value;
		qemDTO.aae016 = document.all.aae016.value;
	queryList(qemDTO,queryListSuccess,null); 			
}
function query(){
	aaz107all="";
  	aae127_strall="";
  	aae127_endall="";
  	aae016all="";
  	ake003all="";
  	ywlxall="";
	if(document.all.aae016.value=="1" ){  
		document.all.shtg.disabled=true;   
		document.all.plshtg.disabled=true;  
		document.all.shsj.disabled=false;
    	document.all.shbtg.disabled=false;
	} 
	if(document.all.aae016.value=="2" ){    
    	document.all.shtg.disabled=false;  
   		document.all.plshtg.disabled= false;  
    	document.all.shbtg.disabled=true;  
    	document.all.shsj.disabled=true;
	}
	if(document.all.aae016.value=="0" ){  
 		document.all.shbtg.disabled=false;    
   		document.all.plshtg.disabled= false;   
   		document.all.shtg.disabled=false;   
   		document.all.shsj.disabled=true;  
	}
//  if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
//     	alert("医院不能为空！");
//	    return false;
//  }
//   if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
//     	alert("医院不能为空！");
//	    return false;
//  }
	if(document.all.aae016.value.replace(/(^\s*)|(\s*$)/g, "").length<1){
     	alert("审核状态不能为空！");
	    return false;
  	}
  	var querySQL1="select a.AAZ278 ,b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065 ,a.AAA027,a.AKE005 ,a.AKE006 ,a.aae013, " +
  			" a.AKA061 ,a.AKA062 , a.AKE003 ,a.AKA063  ,b.AKA070 AKA0701,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 , " +
  			" a.EKE001 ,a.AKE001 , a.EKE037 ,a.AAE127  ,c.aae044,a.aae015 ,a.aae011,b.eke047,b.eke004,a.aka070," +
  			" b.aka074 aka074s,b.aka068 aka068s,b.eke001 eke001s  " +
  			" from ke11 a,ka02 b,kb01 c " +
  			" where a.ake001=b.ake001 and a.ake003=b.ake003  and a.aaz107=c.aaz107 and a.aae016="+document.all.aae016.value+"  ";	
  	var querySQL2="select  a.AAZ278 ,b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065  ,a.AAA027,a.AKE005 ,a.AKE006 ,a.aae013, " +
  			" a.AKA061 ,a.AKA062 ,a.AKE003 ,a.AKA063  ,a.AKA070 ,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 ,a.EKE001 ," +
  			" a.AKE001 ,a.EKE037 ,a.AAE127,c.aae044 ,a.aae015,a.aae011,null eke047,null eke004,null aka0701,null aka074s,null aka068s,null eke001s " +
  			" from ke11 a,ka03 b,kb01 c " +
  			" where a.ake001=b.ake001 and a.ake003=b.ake003 and a.aaz107=c.aaz107 and a.aae016="+document.all.aae016.value+"   "
  	
	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		document.all.aaz107all.value=document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "");
  		querySQL1=querySQL1+" and a.aaz107=" +document.all.aaz107.value;
    	querySQL2=querySQL2+" and a.aaz107=" +document.all.aaz107.value;
  	}
   	if(document.all.eke037.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		querySQL1=querySQL1+" and a.eke037="+document.all.eke037.value ;
   		querySQL2=querySQL2+" and a.eke037="+document.all.eke037.value ;
   	}
	if(document.all.aae127_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		document.all.aae127_strall.value=document.all.aae127_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.aae127>=to_number("+document.all.aae127_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   		querySQL2=querySQL2+" and a.aae127>=to_number("+document.all.aae127_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	}
	if(document.all.aae127_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		document.all.aae127_endall.value=document.all.aae127_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and  a.aae127<=to_number("+document.all.aae127_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   		querySQL2=querySQL2+" and  a.aae127<=to_number("+document.all.aae127_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
	}
   	if(document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake003all.value=document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake003="+document.all.ake003.value ;
   		querySQL2=querySQL2+" and a.ake003="+document.all.ake003.value ;
   	}
	if(document.all.akb023.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
     	document.all.akb023all.value=document.all.akb023.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and c.akb023="+document.all.akb023.value ;
   		querySQL2=querySQL2+" and c.akb023="+document.all.akb023.value ;
   	}
   	if(document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake001.value=document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake001 like '%"+document.all.ake001.value+"%'"  ;
   		querySQL2=querySQL2+" and a.ake001 like '%"+document.all.ake001.value+"%'"  ;
   	}
   	if(document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake002.value=document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and b.ake002 like '%"+document.all.ake002.value+"%'"  ;
   		querySQL2=querySQL2+" and b.ake002 like '%"+document.all.ake002.value+"%'"  ;
   	}
   	if(document.all.ake005.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake005.value=document.all.ake005.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake005 like '%"+document.all.ake005.value+"%'"  ;
   		querySQL2=querySQL2+" and a.ake005 like '%"+document.all.ake005.value+"%'"  ;
   	}
   	if(document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake006.value=document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake006 like '%"+document.all.ake006.value+"%'" ;
   		querySQL2=querySQL2+" and a.ake006 like '%"+document.all.ake006.value+"%'" ;
   	}
   	var	querySQL="select a.AAZ278 ,a.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,a.aka065 ,a.AAA027,a.AKE005 ,a.AKE006 ,a.aae013, " +
   			" a.AKA061 ,a.AKA062 , a.AKE003 ,a.AKA063  ,a.AKA070 ,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 , a.EKE001 ,a.AKE001 , " +
   			" a.EKE037 ,a.AAE127,a.aae044 ,a.aae015,a.aae011,a.eke047,a.eke004,a.aka0701  " +
 		" from ("+querySQL1+" union all "+querySQL2+" ) a order by a.aae015";
	odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
}
function saveall(){
	var obj ={};
 	// alert(document.all.aaz107all.value.length);
	if(document.all.aaz107all.value.length<1){
 		alert("批量审核通过前先选择医院并查询");
 		return;
 	}
 	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/verifymedlist/verifymedlist_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
	if(rs){
		document.all.aae030.value=rs.aae030;
		document.all.aae031.value=rs.aae031;
		document.all.aae013.value=rs.aae013;
	 	var dto={};
			dto.aaz107=document.all.aaz107all.value ;
			dto.aae030=document.all.aae030.value;
			dto.aae031=document.all.aae031.value;
			dto.aae013=document.all.aae013.value;
			dto.aae127_str=document.all.aae127_strall.value;
			dto.aae127_end=document.all.aae127_endall.value;
			dto.aae016=document.all.aae016all.value;
			dto.ake003=document.all.ake003all.value;
			dto.saka063=document.all.akb023all.value;//收费类别改成定点机构类别
	 	saveToAll(dto,doSuccess,null);
	}
}

function sjbg(){
	var obj ={};
	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/verifymedlist/verifymedlist_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");
	document.all.flag.value = '0';
	if(rs){
		document.all.aae030.value=rs.aae030;
		document.all.aae031.value=rs.aae031;
		document.all.aae013.value=rs.aae013;
		odin.getCheckGridToJsonData("grid1"); 
		odin.submit(document.VerifyMedListForm, doSuccess, null);
	}
}

function save(){
	var obj ={};
	document.all.flag.value = '1';
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	for(i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	if(isCheck == false) {
		alert("请选择数据");
	} 
	else {
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/verifymedlist/verifymedlist_time.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
		if(rs){
			document.all.aae030.value=rs.aae030;
			document.all.aae031.value=rs.aae031;
			document.all.aae013.value=rs.aae013;
			odin.getCheckGridToJsonData("grid1"); 
			odin.submit(document.VerifyMedListForm, doSuccess, null);
		}
		return;
	}
}
function doSuccess(){
  	alert("操作成功！");
  	query();
}
function update(){
	document.all.flag.value ="-1";
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	var obj ={};
	for(i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			isCheck = true;
		}
	}
	if(isCheck == false) {
		alert("请选择数据");
	} 
	else {
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/verifymedlist/verifymedlist_note.jsp",obj,"help:no;status:yes;dialogWidth:25;dialogHeight:10");	
		if(rs){
			document.all.aae013.value=rs.aae013;
		}
		odin.getCheckGridToJsonData("grid1");
		odin.submit(document.VerifyMedListForm, doSuccess1, null);
	}
	 
}
function doSuccess1() {
	alert("操作成功");
	query();
}
function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	}	
}



var fileNameSim = "明细记录导出";
var sheetNameSim ="明细记录导出";
var querySQLSim = "";

function expMyExcelMX(){
	fileNameSim = "定点机构目录审核数据";
	sheetNameSim = "定点机构目录审核数据";
	
	var querySQL1="select a.AAZ278 ,b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065 ,a.AAA027,a.AKE005 ,a.AKE006 ,a.aae013, " +
  			" a.AKA061 ,a.AKA062 , a.AKE003 ,a.AKA063  ,b.AKA070 AKA0701,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 , " +
  			" a.EKE001 ,a.AKE001 , a.EKE037 ,a.AAE127  ,c.aae044,a.aae015 ,a.aae011,b.eke047,b.eke004,a.aka070," +
  			" b.aka074 aka074s,b.aka068 aka068s,b.eke001 eke001s  " +
  			" from ke11 a,ka02 b,kb01 c " +
  			" where a.ake001=b.ake001 and a.ake003=b.ake003  and a.aaz107=c.aaz107 and a.aae016="+document.all.aae016.value+"  ";	
  	var querySQL2="select  a.AAZ278 ,b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065  ,a.AAA027,a.AKE005 ,a.AKE006 ,a.aae013, " +
  			" a.AKA061 ,a.AKA062 ,a.AKE003 ,a.AKA063  ,a.AKA070 ,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 ,a.EKE001 ," +
  			" a.AKE001 ,a.EKE037 ,a.AAE127,c.aae044 ,a.aae015,a.aae011,null eke047,null eke004,null aka0701,null aka074s,null aka068s,null eke001s " +
  			" from ke11 a,ka03 b,kb01 c " +
  			" where a.ake001=b.ake001 and a.ake003=b.ake003 and a.aaz107=c.aaz107 and a.aae016="+document.all.aae016.value+"   "
  	
	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		document.all.aaz107all.value=document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "");
  		querySQL1=querySQL1+" and a.aaz107=" +document.all.aaz107.value;
    	querySQL2=querySQL2+" and a.aaz107=" +document.all.aaz107.value;
  	}
   	if(document.all.eke037.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		querySQL1=querySQL1+" and a.eke037="+document.all.eke037.value ;
   		querySQL2=querySQL2+" and a.eke037="+document.all.eke037.value ;
   	}
	if(document.all.aae127_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		document.all.aae127_strall.value=document.all.aae127_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.aae127>=to_number("+document.all.aae127_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   		querySQL2=querySQL2+" and a.aae127>=to_number("+document.all.aae127_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	}
	if(document.all.aae127_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
		document.all.aae127_endall.value=document.all.aae127_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and  a.aae127<=to_number("+document.all.aae127_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   		querySQL2=querySQL2+" and  a.aae127<=to_number("+document.all.aae127_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
	}
   	if(document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake003all.value=document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake003="+document.all.ake003.value ;
   		querySQL2=querySQL2+" and a.ake003="+document.all.ake003.value ;
   	}
	if(document.all.akb023.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
     	document.all.akb023all.value=document.all.akb023.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and c.akb023="+document.all.akb023.value ;
   		querySQL2=querySQL2+" and c.akb023="+document.all.akb023.value ;
   	}
   	if(document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake001.value=document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake001 like '%"+document.all.ake001.value+"%'"  ;
   		querySQL2=querySQL2+" and a.ake001 like '%"+document.all.ake001.value+"%'"  ;
   	}
   	if(document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake002.value=document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and b.ake002 like '%"+document.all.ake002.value+"%'"  ;
   		querySQL2=querySQL2+" and b.ake002 like '%"+document.all.ake002.value+"%'"  ;
   	}
   	if(document.all.ake005.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake005.value=document.all.ake005.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake005 like '%"+document.all.ake005.value+"%'"  ;
   		querySQL2=querySQL2+" and a.ake005 like '%"+document.all.ake005.value+"%'"  ;
   	}
   	if(document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   		document.all.ake006.value=document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "");
   		querySQL1=querySQL1+" and a.ake006 like '%"+document.all.ake006.value+"%'" ;
   		querySQL2=querySQL2+" and a.ake006 like '%"+document.all.ake006.value+"%'" ;
   	}
   	var	querySQL="Select f_Getaa10('AKA065', a.Aka065) 收费等级,a.Ake001 中心编码,a.Ake002 中心名称,a.Ake006 医院名称, "+
        " a.Aae013 备注,a.Aka068 医院价格,a.Aka052 医院单位,a.Aae044 定点机构,a.Aka074 医院规格,a.Eke001 医院产地, "+
        " a.Aka0701 中心剂型,a.Eke047 限制标记,a.Eke004 批次,a.Aka070 医院剂型,a.Aka074s 中心规格,a.Aka068s 支付参考价, "+
        " f_Getaa10('EKE001', a.Eke001s) 中心生产厂家,f_Getaa10('AKE003', a.Ake003) 类别, a.Aae011 申请人,a.Ake005 医院编码, "+
        " a.Aae127 申请时间,f_Getaa10('EKE037', a.Eke037) 申请类型  "+
 		" from ("+querySQL1+" union all "+querySQL2+" ) a order by a.aae015"; 
    querySQLSim = querySQL; 
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}









