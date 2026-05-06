	var fileNameSim = "匹配目录导出";
	var sheetNameSim ="匹配目录导出";
    var querySQLSim = "";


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
 function  query(){
 	odin.ext.getCmp('grid1').store.removeAll();
 	var querySQL ="select  b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065 ,a.AAA027,a.AKE005 ,a.AKE006 , a.AKE003  ,a.AKA070 ,a.AKA052 "+
 	  	          " ,a.AKA074 ,a.AKA068 , a.EKE001 ,a.AKE001 ,   c.aae044,to_char(a.aae015,'YYYY-MM-DD') aae015 ,to_char(a.aae036,'YYYY-MM-DD')"+
 	  	          " aae036,a.aae011  ,a.aae030,a.aae031 ,a.aae014 ,a.eaz002 ,a.aaz279 from ke12_ch a,v_catalog b,kb01 c where a.ake001=b.ake001(+)"+
 	  	          " and a.ake003=b.ake003(+) and a.aaz107=c.aaz107 ";
 	  //定点机构 	          	
 	if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 	querySQL=querySQL+" and  a.aaz107=to_number("+document.all.aaz107.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;	
 	}
 	 //生效时间 	          	
 	if(document.all.aae030_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
 	querySQL=querySQL+" and  a.aae030>=to_number("+document.all.aae030_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;	
 	}  
     if(document.all.aae030_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  	querySQL=querySQL+" and  a.aae030<=to_number("+document.all.aae030_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
     }	  
     //失效时间  
     	   if(document.all.aae031_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and  a.aae031>=to_number("+document.all.aae031_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   
   }
   if(document.all.aae031_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
    	querySQL=querySQL+" and  a.aae031<=to_number("+document.all.aae031_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
 	}
 	//审核时间  
     	   if(document.all.aae015_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and   to_number(to_char(a.aae015,'YYYYMMDD'))>=to_number("+document.all.aae015_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
    }
        if(document.all.aae015_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and   to_number(to_char(a.aae015,'YYYYMMDD'))<=to_number("+document.all.aae015_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;   
   }
   //    目录类别
    if(document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and a.ake003="+document.all.ake003.value ;
    }	
      // 中心编码
    if(document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and b.ake001 like '%"+document.all.ake001.value+"%' " ;
   }
     // 中心目录
    if(document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and b.ake002 like '%"+document.all.ake002.value+"%' " ;
   }
   //医院编码
     if(document.all.ake005.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and a.ake005 like '%"+document.all.ake005.value+"%' " ;
   }
   // 医院目录
    if(document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL=querySQL+" and a.ake006 like '%"+document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "")+"%' " ;
   }
   //审核状态
   if(document.all.eaz002.value){
   	querySQL=querySQL+" and a.eaz002 = "+document.all.eaz002.value;
   }
   //药品类别
     if(document.all.aka063.value){
   	querySQL=querySQL+" and b.aka063 = "+document.all.aka063.value;
   }
   	//有效状态
  if(document.all.yxbz.value.replace(/(^\s*)|(\s*$)/g, "")=='1'){
   	querySQL=querySQL//+" and  (nvl(a.aae031,99999999)>=to_number("+ SysParam.sysdate.format('Ymd')+") or nvl(b.aae031,99999999)>=to_number("+ SysParam.sysdate.format('Ymd')+") )" ;
   	
   }
  if(document.all.yxbz.value.replace(/(^\s*)|(\s*$)/g, "")=='2'){
   	querySQL=querySQL+//" and ( ( nvl(a.aae031,99999999)<=to_number("+ SysParam.sysdate.format('Ymd')+") or nvl(b.aae031,99999999)<=to_number("+ SysParam.sysdate.format('Ymd')+")) " +
   			" or Not Exists  (Select 1 From v_Ka02ka03list b Where a.Ake001 = b.Ake001)) " ;
   	
   }   

    querySQLSim="select aae044 定点机构 ,     sbp_public.f_Get_Codeview('AKE003', ake003)  类别 , ake002 中心名称 ,ake006 医院名称, ake001 中心编码, ake005 医院编码   ," +
   		"sbp_public.f_Get_Codeview('AKA065', aka065)  收费项目等级,  aka070 剂型 , aka074 规格, aka052 单位  ,aka068 价格,eke001 产地, aae030 生效时间, aae031 失效时间 , aae011  申请人, aae036 申请时间, sbp_public.f_Get_Codeview('AAE011',aae014) 审核人, aae015 审核时间  " ;
  querySQLSim=querySQLSim +  "from (" +querySQL +" ) a order by aae015 desc";
   	 odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});	
 }
 function  rowDB(grid,rowIndex,e){	
  if(MDParam.param1=='chaxun'){
   	return;
  }
   
 	 	var ds=grid.store.data;    	
		 var aaz279=ds.itemAt(rowIndex).get('aaz279');
		 var obj ={};
		 obj.chaxun=MDParam.param1;
		 obj.aae044=ds.itemAt(rowIndex).get('aae044');
		 obj.ake003=ds.itemAt(rowIndex).get('ake003');
		 obj.ake002=ds.itemAt(rowIndex).get('ake002');
		 obj.ake001=ds.itemAt(rowIndex).get('ake001');
		 obj.ake006=ds.itemAt(rowIndex).get('ake006');
		 obj.ake005=ds.itemAt(rowIndex).get('ake005');
		 obj.aka065=ds.itemAt(rowIndex).get('aka065');
		 obj.aka074=ds.itemAt(rowIndex).get('aka074');
		 obj.aka070=ds.itemAt(rowIndex).get('aka070');
		 obj.aka052=ds.itemAt(rowIndex).get('aka052');
		 obj.aka068=ds.itemAt(rowIndex).get('aka068');
		 obj.eke001=ds.itemAt(rowIndex).get('eke001');
		 obj.aae011=ds.itemAt(rowIndex).get('aae011');
		 obj.aae036=ds.itemAt(rowIndex).get('aae036');
		 obj.eaz002=ds.itemAt(rowIndex).get('eaz002');
		var aae030= ds.itemAt(rowIndex).get('aae030');
		var aae031= ds.itemAt(rowIndex).get('aae031');
		
		 var a= aae030.toString().substr(0,4)+"-"+aae030.toString().substr(4,2)+"-"+aae030.toString().substr(6,2);
	    
	  if(aae031!=null&&aae031!=""){
	     var b= aae031.toString().substr(0,4)+"-"+aae031.toString().substr(4,2)+"-"+aae031.toString().substr(6,2);  
	  	
	  }else{
	  	var b=aae031;
	  }     
		 obj.aae030=a
		 obj.aae031=b;
		 	 
		 
 var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/changhaiyiyuanmulupipei/ChangHaiYiYuanMuLuPiPeiList.jsp",obj,"help:no;status:yes;dialogWidth:50;dialogHeight:20");	
 	if(rs){
		document.all.aae030.value=rs.aae030;
		document.all.aae031.value=rs.aae031;
		var dto={};
		dto.aae030=document.all.aae030.value; 
		dto.aae031=document.all.aae031.value; 
		dto.ake001=rs.ake001;; 
		dto.aaz279=aaz279;
		dto.saveno=rs.saveno;
		 saveToDate(dto,suss,null);
	  }
	}
function	suss(response){
	alert("修改成功");
	query();
}
function	getInfo1(){
 }

 
function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
function openQuery(){
 var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:60;dialogHeight:50");	
 	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	
	}	
}
	  	function expPersonInfo(){
 
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}
		
	//批量审核不通过	
function noalladuit(){
//	alert(".....");
	if(document.all.eaz002.value!='0' ){
		alert("该批已审核");
	} else {
	document.all.flag.value ="-1";//不通过标志
	var store = odin.ext.getCmp('grid1').store;
    
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
			
			isCheck = true;
       //    alert("批量123")
		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	} else {     
    odin.getCheckGridToJsonData("grid1");
    
	odin.submit(document.ChangHaiForm, doSuccess, null);
	}
	}
 
	return;	
}

function doSuccess(){
	alert("批量操作成功");
	query();
}		
	
	
	
	
	function allpass(){
			document.all.flag.value ="1";//通过标志
 	if(document.all.eaz002.value!='0' ){
		alert("该批已审核");
	} else {
	var store = odin.ext.getCmp('grid1').store;
    
	var isCheck = false;
	for (i = 0; i < store.getCount(); i++) {
		var rs = store.getAt(i);
		if (rs.get('check') == true) {
 			isCheck = true;
 		}
	}
	if (isCheck == false) {
		alert("请选择数据");
	} else {     
    odin.getCheckGridToJsonData("grid1");
   	odin.submit(document.ChangHaiForm, doSuccess, null);
	}
	}
 
	return;	
}
		

