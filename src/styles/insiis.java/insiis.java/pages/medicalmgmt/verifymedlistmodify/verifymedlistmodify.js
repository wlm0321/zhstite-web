	var fileNameSim = "匹配目录导出";
	var sheetNameSim ="匹配目录导出";
    var querySQLSim = "";
var aae030s="";
var aae031s="";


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
 	var querySQL1="select a.aae013 aae013,b.aka052 aka052s, b.aka061 aka061s,a.aka041,b.aka041 aka041s,a.aka042,b.aka042 aka042s, a.AAZ278 ,b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065 ,a.AAA027,a.AKE005 ,a.AKE006 ,a.AKA061 ,a.AKA062 , a.AKE003 ,a.AKA063  ,a.AKA070 ,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 , a.EKE001 ,a.AKE001 ,b.eke004,b.eke047,b.aka070 aka070s,  c.aae044,to_char(a.aae015,'YYYY-MM-DD') aae015 ,to_char(a.aae036,'YYYY-MM-DD') aae036,a.aae011 ,to_char(a.aae035,'YYYY-MM-DD') aae035 ,a.eke110 ,a.aae030,a.aae031 ,a.aae014,b.aka074 aka074s,b.aka068 aka068s,b.eke001 eke001s,aka043 from ke12 a,ka02 b,kb01 c where a.ake001=b.ake001 and a.ake003=b.ake003 and a.aaz107=c.aaz107"  
  		+" and a.aae016='1'  ";	
  	var querySQL2="select a.aae013 aae013,b.aka052 aka052s, b.aka061 aka061s,a.aka041,null aka041s,a.aka042,null aka042s,a.AAZ278 ,b.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,b.aka065  ,a.AAA027,a.AKE005 ,a.AKE006 ,a.AKA061 ,a.AKA062 , a.AKE003 ,a.AKA063  ,a.AKA070 ,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 , a.EKE001 ,a.AKE001 , null aka070s,null eke004,null eke047, c.aae044,to_char(a.aae015,'YYYY-MM-DD') aae015 ,to_char(a.aae036,'YYYY-MM-DD') aae036,a.aae011 ,to_char(a.aae035,'YYYY-MM-DD') aae035 ,a.eke110 ,a.aae030,a.aae031,a.aae014,null aka074s,null aka068s,null eke001s ,null aka043  from ke12 a,ka03 b,kb01 c where a.ake001=b.ake001 and a.ake003=b.ake003  and a.aaz107=c.aaz107"  
  		+" and a.aae016='1'   ";
  		
  	   if(document.all.aae030_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and  a.aae030>=to_number("+document.all.aae030_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and  a.aae030>=to_number("+document.all.aae030_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  
   }
      if(document.all.aae030_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and  a.aae030<=to_number("+document.all.aae030_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and  a.aae030<=to_number("+document.all.aae030_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  	
   }	
   
     	   if(document.all.aae031_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and  a.aae031>=to_number("+document.all.aae031_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and  a.aae031>=to_number("+document.all.aae031_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  
   }
  // alert(SysParam.sysdate.format('Ymd'));
      if(document.all.yxbz.value.replace(/(^\s*)|(\s*$)/g, "")=='1'){
   	querySQL1=querySQL1+" and  nvl(a.aae031,99999999)>=to_number("+ SysParam.sysdate.format('Ymd')+") " ;
   	querySQL2=querySQL2+" and  nvl(a.aae031,99999999)>=to_number("+ SysParam.sysdate.format('Ymd')+") " ;
  	
   }
         if(document.all.yxbz.value.replace(/(^\s*)|(\s*$)/g, "")=='2'){
   	querySQL1=querySQL1+" and  nvl(a.aae031,99999999)<=to_number("+ SysParam.sysdate.format('Ymd')+") " ;
   	querySQL2=querySQL2+" and  nvl(a.aae031,99999999)<=to_number("+ SysParam.sysdate.format('Ymd')+") " ;
  	
   }
      if(document.all.aae031_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and  a.aae031<=to_number("+document.all.aae031_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and  a.aae031<=to_number("+document.all.aae031_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  	
   }
       if(document.all.aaz107.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and a.aaz107="+document.all.aaz107.value ;
   	querySQL2=querySQL2+" and a.aaz107="+document.all.aaz107.value ;
   }
   
  	
  	// 修改时间
  	   if(document.all.aae035_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and    to_char(a.aae035,'YYYYMMDD')>=to_number("+document.all.aae035_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and    to_char(a.aae035,'YYYYMMDD')>=to_number("+document.all.aae035_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  
   }
        if(document.all.aae035_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and   to_number(to_char(a.aae035,'YYYYMMDD'))<=to_number("+document.all.aae035_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and   to_number(to_char(a.aae035,'YYYYMMDD'))<=to_number("+document.all.aae035_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  
   }
   //审核时间
   
     	   if(document.all.aae015_str.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and   to_number(to_char(a.aae015,'YYYYMMDD'))>=to_number("+document.all.aae015_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and   to_number(to_char(a.aae015,'YYYYMMDD'))>=to_number("+document.all.aae015_str.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  
   }
        if(document.all.aae015_end.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and   to_number(to_char(a.aae015,'YYYYMMDD'))<=to_number("+document.all.aae015_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
   	querySQL2=querySQL2+" and   to_number(to_char(a.aae015,'YYYYMMDD'))<=to_number("+document.all.aae015_end.value.replace(/-/g,"").replace(/(^\s*)|(\s*$)/g, "")+") " ;
  
   }	
   // 目录类别
    if(document.all.ake003.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and a.ake003="+document.all.ake003.value ;
   	querySQL2=querySQL2+" and a.ake003="+document.all.ake003.value ;
   }	
   // 收费类别
    if(document.all.saka063.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and b.aka063="+document.all.saka063.value ;
   	querySQL2=querySQL2+" and b.aka063="+document.all.saka063.value ;
   }
      // 中心目录
    if(document.all.ake001.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and b.ake001 like '%"+document.all.ake001.value+"%' " ;
   	querySQL2=querySQL2+" and b.ake001 like '%"+document.all.ake001.value+"%' " ;
   }
     // 中心目录
    if(document.all.ake002.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and b.ake002 like '%"+document.all.ake002.value+"%' " ;
   	querySQL2=querySQL2+" and b.ake002 like '%"+document.all.ake002.value+"%' " ;
   }
     if(document.all.ake005.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and a.ake005 like '%"+document.all.ake005.value+"%' " ;
   	querySQL2=querySQL2+" and a.ake005 like '%"+document.all.ake005.value+"%' " ;
   }
   // 医院目录
    if(document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
   	querySQL1=querySQL1+" and a.ake006 like '%"+document.all.ake006.value.replace(/(^\s*)|(\s*$)/g, "")+"%' " ;
   	querySQL2=querySQL2+" and a.ake006 like '%"+document.all.ake006.value .replace(/(^\s*)|(\s*$)/g, "")+"%' " ;
   }
      var	querySQL=
   
 "select a.aae013,a.aka043,a.aka074s,a.aka068s,a.eke001s,a.aka052s, a.aka061s,a.aka041,a.aka041s,a.aka042,a.aka042s,a.AAZ278 ,a.ake002, a.AAZ308 ,a.AAZ107 ,a.AKB020 ,a.aka065  ,a.AAA027,a.AKE005 ,a.AKE006 ,a.AKA061 ,a.AKA062 , a.AKE003 ,a.AKA063  ,a.AKA070 ,a.AKA052 ,a.AKA074 ,a.AKA068 ,a.AKE004 , a.EKE001 ,a.AKE001  ,a.aae044 ,a.aae015 ,a.aae036,a.aae011, a.aae035 ,a.eke110,a.aae030,a.aae031 ,a.aae014,a.eke004,a.eke047,a.aka070s " +
 "from ("  
   +
   	querySQL1+"    union all "	+querySQL2+" ) a order by aae015 desc";
  
 //document.all.ake002.value=querySQL; 
  querySQLSim="select aae044 定点机构 ,     sbp_public.f_Get_Codeview('AKE003', ake003)  类别 , ake002 中心名称 ,ake006 医院名称, ake001 中心编码, ake005 医院编码   , sbp_public.f_Get_Codeview('AKA063', aka063) 收费类别," +
  		"sbp_public.f_Get_Codeview('AKA065', aka065)  收费项目等级,  aka070 医院剂型 , aka070s 医院剂型, aka074 医院规格,aka074s 中心规格, aka052 医院单位  ,aka052s 中心单位,aka068 价格,eke001 医院产地, eke001s 中心产地,aka041 医院转换比,  aka041s 中心转换比, "+
  		"aae030 生效时间, aae031 失效时间 , aae011  申请人, aae036 申请时间, aae014 审核人, aae015 审核时间 ,eke110 变更人, aae035 变更时间" ;
  
 querySQLSim=querySQLSim +
  " from ("  
   +
   	querySQL1+"    union all "	+querySQL2+" ) a order by aae015 desc";
 //document.all.ake002.value=querySQL;
// 	document.all.ake002.value=querySQLSim;
  	 odin.loadPageGridWithQueryParams("grid1",{querySQL:querySQL,sqlType:"SQL"});
  			
 }
 function  rowDB(grid,rowIndex,e){	
  if(MDParam.param1=='chaxun'){
  //	return;
  }
  

 	 	var ds=grid.store.data;    	
		 var aka078=ds.itemAt(rowIndex).get('aaz278');
		 var obj ={};
		 obj.chaxun=MDParam.param1;
		 obj.aae044=ds.itemAt(rowIndex).get('aae044');
		 obj.ake003=ds.itemAt(rowIndex).get('ake003');
		 obj.ake002=ds.itemAt(rowIndex).get('ake002');
		 obj.ake001=ds.itemAt(rowIndex).get('ake001');
		 obj.ake006=ds.itemAt(rowIndex).get('ake006');
		 obj.ake005=ds.itemAt(rowIndex).get('ake005');
		 obj.aka063=ds.itemAt(rowIndex).get('aka063');
		 obj.aka065=ds.itemAt(rowIndex).get('aka065');
		 obj.aka074=ds.itemAt(rowIndex).get('aka074');
		 obj.aka070=ds.itemAt(rowIndex).get('aka070');
		 obj.aka052=ds.itemAt(rowIndex).get('aka052');
		 obj.aka068=ds.itemAt(rowIndex).get('aka068');
		 obj.eke001=ds.itemAt(rowIndex).get('eke001');		 
		 obj.aae011=ds.itemAt(rowIndex).get('aae011');
		 obj.aae036=ds.itemAt(rowIndex).get('aae036');
	     obj.eke110=ds.itemAt(rowIndex).get('eke110');
		 obj.aae035=ds.itemAt(rowIndex).get('aae035');
		 
		 		 obj.aka074s=ds.itemAt(rowIndex).get('aka074s');
		 		 obj.aka070s=ds.itemAt(rowIndex).get('aka070s');
		 		 obj.aka052s=ds.itemAt(rowIndex).get('aka052s');
		 		 obj.aka041s=ds.itemAt(rowIndex).get('aka041s');
		 		 obj.aka041=ds.itemAt(rowIndex).get('aka041');
		 		 obj.aka043=ds.itemAt(rowIndex).get('aka043');
		 		 
		 		 obj.aka042s=ds.itemAt(rowIndex).get('aka042s');
		 		 obj.aka068s=ds.itemAt(rowIndex).get('aka068s');
		 		 obj.aka061s=ds.itemAt(rowIndex).get('aka061s');
		 		 obj.eke001s=ds.itemAt(rowIndex).get('eke001s');
		 		 obj.aae013=ds.itemAt(rowIndex).get('aae013');
		 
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
		 
		 
		 
		 
   	var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/verifymedlistmodify/verifymedlistmodify_time.jsp",obj,"help:no;status:yes;dialogWidth:45;dialogHeight:25");	
	if(rs){
		document.all.aae030.value=rs.aae030;
		document.all.aae031.value=rs.aae031;
		var dto={};
		dto.aae030=document.all.aae030.value; 
		dto.aae031=document.all.aae031.value; 
		dto.ake003=rs.ake003; 
		dto.aae013=rs.aae013;
		dto.aaz278=aka078;
		dto.saveno=rs.saveno;
	aae030s=rs.aae030;
	aae031s=rs.aae031;
	
	
	
	var grid=Ext.getCmp('grid1');
	 
	//alert('1111');
	 saveToDate(dto,suss,null);
	  }
	}
	
function	suss(response){
//	alert(aae030s);
//	var grid=Ext.getCmp('grid1');
//	
//	    	  var record = grid.record;
//	    	  	alert(aae030s);
//	    var field = e.field;
//	    var originalValue = e.originalValue;
//	    var value = e.value;
//	    row = e.row;
//	    var column = e.column;
//	    var rowData=grid.store.getAt(row);
//	    		alert(aae030s);
//	record.set('aae030',aae030s);
//	record.set('aae031',aae031s);
	alert("修改成功");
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
	  	function expPersonInfo(){
 
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
		}

