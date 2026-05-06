	var fileNameSim = "个人费用明细导出";
	var sheetNameSim ="个人费用明细导出";
    var querySQLSim = "";

function query(){
var Qsql1="select min(d.EAZ027) eaz027, a.aac001,min(a.aac003) aac003,min(a.eac001) eac001, min(a.aae135) aae135, sum(b.akc264) akc264,sum(b.ELC007 - b.AKE029) sbzf,sum(b.AKE029) ake029,sum(b.EKB066) ekb066,sum(b.EKB065) ekb065, sum(b.AKB067) akb067 from ac01 a,kc25 b,kb01 c,kc63 d, (select c.aaz216, c.aae283,sum(c.AKC226) akc226 from kc22 c, v_catalog e where c.ake001 = e.ake001 ";
var Qsql="";
var sql="select min(d.EAZ027) eaz027,a.aac001,min( a.aac003) aac003,min(a.eac001) eac001,min(a.aae135) aae135,sum(b.akc264) akc264, sum(b.ELC007-b.AKE029)  sbzf,sum(b.AKE029)  ake029,sum(b.EKB066) ekb066,sum(b.EKB065) ekb065,sum(b.AKB067) akb067  from   ac01 a , kc25 b ,kb01 c,kc63 d   where a.aac001=b.aac001  and d.aac001(+)=a.aac001 and c.aaz107=b.aaz107 and aaz216 in (select c.aaz216 from kc22 c,v_catalog e where c.ake001=e.ake001 and c.aac001=a.aac001 ) and b.ake010='20100901' and a.aac001=806507 group by a.aac001";

if(document.all.aae044.value.replace(/(^\s*)|(\s*$)/g, "").length>0){
  		 	Qsql=Qsql+"  and c.aaz107='" +document.all.aaz107.value+"' ";
           }
if(document.all.aae030bg.value.toString().replace(/(-)/g,"").length>0){
	Qsql=Qsql+" and  b.ake010   >= " + document.all.aae030bg.value.toString().replace(/(-)/g,"");	
		
	}
		if(document.all.aae030ed.value.toString().replace(/(-)/g,"").length>0){
	Qsql=Qsql+" and  b.ake010  <= " + document.all.aae030ed.value.toString().replace(/(-)/g,"");	
		
	}
	if(document.all.akb023.value.toString().replace(/(^\s*)|(\s*$)/g,"").length>0){
		Qsql=Qsql+" and c.akb023 ='"+document.all.akb023.value+"' ";
	}
	if(document.all.aka101.value.toString().replace(/(^\s*)|(\s*$)/g,"").length>0){
		Qsql=Qsql+" and c.aka101 ='"+document.all.aka101.value+"' ";
	}
	if(document.all.ywlx.value.replace(/(^\s*)|(\s*$)/g,"").length>0){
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
    }
	        	    
	        	    
	    Qsql=Qsql+" and b.aka130 in( " +sql9+") ";
	    }

	if(document.all.eae0201.value.replace(/(-)/g,"").length>0){
		//	alert(document.all.eae0201.value);
		if(document.all.eae0201.value=='22'){
		 
				Qsql=Qsql+" and b.eae020 in('20','24') and b.akc021<>'31' ";
		}else if(document.all.eae0201.value=='33'){
	 		Qsql=Qsql+" and b.eae020 in('20','24')   ";
		}	
		else if(document.all.eae0201.value!='31'){
	 	Qsql=Qsql+" and b.eae020='"+document.all.eae0201.value+"'";
	}else{
 	Qsql=Qsql+" and b.akc021 =31";	
	}	
} 
if(document.all.zxbm.value.replace(/(-)/g,"").length>0){
	Qsql1=Qsql1+" and e.ake001 like '%"+document.all.zxbm.value+"%' ";
	
}
if(document.all.yybm.value.replace(/(-)/g,"").length>0){
	Qsql1=Qsql1+" and c.ake005 like '%"+document.all.yybm.value.replace(/(^\s*)|(\s*$)/g, "")+"%' " ;
	
}
if(document.all.aka030.value.toString().replace(/(-)/g,"").length>0){
			//alert(document.all.aka030.value);
   Qsql=Qsql+" and b.aka030='"+document.all.aka030.value+"' ";
			
	}
	if(document.all.dj.value.replace(/(-)/g,"").length>0){
Qsql1=Qsql1+" and c.aka068>="+document.all.dj.value;
	}
	if(document.all.je.value.replace(/(-)/g,"").length>0){
Qsql1=Qsql1+" and c.aae019>="+document.all.je.value;
	}
	if(document.all.aka063.value.replace(/(-)/g,"").length>0){
Qsql1=Qsql1+" and c.aka063='"+document.all.aka063.value+"'";
	}
	
	if(document.all.zxml.value.replace(/(-)/g,"").length>0){
Qsql1=Qsql1+" and e.ake002 like '%"+document.all.zxml.value+"%' ";
	}
	
		if(document.all.yyml.value.replace(/(-)/g,"").length>0){
Qsql1=Qsql1+" and c.ake006 like '%"+document.all.yyml.value.replace(/(^\s*)|(\s*$)/g, "")+"%' " ;
	}
	
Qsql1=Qsql1+" group by c.aaz216, c.aae283   ) k where a.aac001 = b.aac001 and k.aaz216 = b.aaz216 and k.aae283 = b.aae283 and d.aac001(+) = b.aac001 and c.aaz107 = b.aaz107 and d.aae030(+) <= to_char(sysdate,'YYYYmmdd') and  nvl(eaa034(+),sysdate)>=sysdate "+Qsql+" group by a.aac001  "
if(document.all.fyfscs.value.replace(/(-)/g,"").length>0){
Qsql1=Qsql1+"having sum(akc226)>="+document.all.fyfscs.value;
	}
	Qsql1=Qsql1+" order by a.aac001 ";
 //document.all.zxml.value=Qsql1;
 
odin.loadPageGridWithQueryParams("grid1",{querySQL:Qsql1,sqlType:"SQL"});
	
	querySQLSim=Qsql1;
	}	
	
	
	
	
	
function click(){
	odin.showWindowWithSrc('simpleExpWin',contextPath+"/sys/excel/simpleExpExcelWindow.jsp");	
}

function doDbClick1(grid,rowIndex,e){
	var ds=grid.store.data; 
	var aac001=ds.itemAt(rowIndex).get('aac001');
		var rs=window.showModalDialog(contextPath+"/pages/medicalmgmt/medexpquery/OpenmedexpqueryAction.do?aac001="+aac001 ,null,"help:no;status:yes;dialogWidth:50;dialogHeight:40");
	
}
function getInfo(record,index){  
	document.all.aaz107.value=record.get('key'); 
	odin.setSelectValue("aae044",record.get('value'))
	}
	
	function click2(){
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	 document.all.flag.value="2";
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
		
		odin.submit(document.pmmForm, doSuccess2, null);
	}
}
function doSuccess2() {
	alert("操作成功");
	 query();
	
}
function click1(){
	var store = odin.ext.getCmp('grid1').store;
	var isCheck = false;
	  document.all.flag.value="1";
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
		
		odin.submit(document.pmmForm, doSuccess1, null);
	}
}


function doSuccess1() {
	alert("操作成功");
	 
	query();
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

