
function doTime(obj){
	var thisTime = obj.value.replace(/-/g,"");
	if(thisTime==""){
		obj.value="";
	}else{
		obj.value = thisTime.substr(0,4)+"-"+thisTime.substr(4,2)+"-"+thisTime.substr(6,2);
	}	
}
	function expMyExcelML(){                                                                                                                                                                       
                                                                                                                                                                                                      
		odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	                                                                                                        
		}	
function doTab(obj){
	if(window.event.keyCode == "0x09"){
		doTime(obj);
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

function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
function query1(){
	var querysql="";
	var querysql1="";
	querysql="select distinct(s.eac001),k.aae044,b.akc194,s.aac003,s.aac004,(select to_number(to_char(sysdate,'YYYY'))- to_number(substr(s.aac006,1,4)) from dual ) nianling,b.aae030,b.aae031,b.akc264,b.akb067,(b.elc007-b.ake029) sbzf,b.ake029,b.eae020,b.akc021,b.aae283,b.aaz216   from kc22 a, kc25 b ,ke12 c,kb01 k,ac01 s  where   a.aac001=s.aac001 and k.aaz107=c.aaz107 and a.aaz216=b.aaz216 and a.aae283=b.aae283 and  c.aae030<= a.ake007 and nvl(c.aae031,'99999999')>=a.ake007 and a.ake005=c.ake005  and b.aaz107=c.aaz107  " ;
	
		if(document.all.sxyjq.value || document.all.sxzjq.value ||document.all.bxyjq.value || document.all.bxzjq.value){
			if(!document.all.sxyjq.value){document.all.sxyjq.value="0";}
			if(!document.all.sxzjq.value){document.all.sxzjq.value="0";}
			if(!document.all.bxyjq.value){document.all.bxyjq.value="0";}
			if(!document.all.bxzjq.value){document.all.bxzjq.value="0";}
 		querysql=querysql+" and Substr( a.ake006,1+"+document.all.sxyjq.value+",length(a.ake006)-"+document.all.sxzjq.value+")<>Substr( c.ake006,1+"+document.all.bxyjq.value+",length(c.ake006)-"+document.all.bxzjq.value+") ";	
 		}else	{
 		querysql=querysql+"and a.ake006<>c.ake006 ";
 		
 		}
		
			if(document.all.aac001.value){                                                                                                                                                                        
 querysql=querysql+   "    and a.aac001="+     document.all.aac001.value ;                                                                                                                        
} 

			if(document.all.eac001.value){                                                                                                                                                                        
 querysql=querysql+   "    and s.eac001='"+     document.all.eac001.value +"' ";                                                                                                                        
} 
			if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		   
  		 	querysql=querysql+"  and a.aaz107='" +document.all.aaz107.value+"' ";
           }
           
         if(document.all.ake010bg.value.replace(/(^\s*)|(\s*$)/g, "").length>0)  {
         	querysql=querysql+" and b.ake010>="+document.all.ake010bg.value.replace(/(-)/g,"");
         }
         
           if(document.all.ake010ed.value.replace(/(^\s*)|(\s*$)/g, "").length>0)  {
         	querysql=querysql+" and b.ake010<="+document.all.ake010ed.value.replace(/(-)/g,"");
         }
           if(document.all.akb023.value.replace(/(^\s*)|(\s*$)/g, "").length>0)  {
         	querysql=querysql+" and k.akb023="+document.all.akb023.value ;
         }
          if(document.all.aka101.value.replace(/(^\s*)|(\s*$)/g, "").length>0)  {
         	querysql=querysql+" and k.aka101='"+document.all.aka101.value+"' " ;
         }
         	
         	if(document.all.eae0201.value.replace(/(-)/g,"").length>0){
		//	alert(document.all.eae0201.value);
		
		if(document.all.eae0201.value=='22'){
		 
				querysql=querysql+" and b.eae020 in('20','24') and b.akc021<>'31' ";
		}else if(document.all.eae0201.value=='33'){
	 		querysql=querysql+" and b.eae020 in('20','24')   ";
		}	
		else if(document.all.eae0201.value!='31'){
	 	querysql=querysql+" and b.eae020='"+document.all.eae0201.value+"'";
	}else{
 	querysql=querysql+" and b.akc021 =31";	
	}
         	}
     querysql=querysql+" order by eac001";    	
	//document.all.ake010bg.value=querysql;
	 odin.loadPageGridWithQueryParams("grid1",{querySQL:querysql,sqlType:"SQL"});
}

function doDbClick(grid,rowIndex,event){
	var ds=grid.store.data	;
	var dto={};
	var aaz216=ds.itemAt(rowIndex).get("aaz216");
	 
var aka063=ds.itemAt(rowIndex).get("aka063");
    var aae283=ds.itemAt(rowIndex).get("aae283");
    if(aae283==null){
    	return;
    }
    var sxyjq=document.all.sxyjq.value;
    var sxzjq=document.all.sxzjq.value;
    var bxyjq=document.all.bxyjq.value;
    var bxzjq=document.all.bxzjq.value;
  //alert(aae283+"  "+aka063+" "+aaz216+sxyjq);
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/directorycomparison/medList.jsp?aaz216="+aaz216+"&aae283="+aae283+"&aka063=null"+"&sxyjq="+sxyjq+"&sxzjq="+sxzjq+"&bxyjq="+bxyjq+"&bxzjq="+bxzjq ,null,"help:no;status:no;dialogWidth:75;dialogHeight:43");
 
	
	
	
}
function openQuery(){
	var rs=window.showModalDialog(contextPath+"/pages/common/openHospitalInfoCommonQueryAction.do",null,"help:no;status:yes;dialogWidth:50;dialogHeight:30");	
	if(rs){
		document.all.aaz107.value=rs.aaz107;
		odin.setSelectValue('aae044',rs.aae044);
	
	}	
}

