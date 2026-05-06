 var change='0';
  function query(){
  	change='1';
   var aae036 = document.all.aae036.value;
   var aae036s = document.all.aae036s.value;
   var aae145 = document.all.aae145.value;
   var aae117 = MDParam.param1;

   var sql="select c.nm, c.eac001,c.aac003 ,c.aae010,c.ead031,'医疗费' ylf from( " +
   		" select rownum nm, b.eac001,b.aac003 ,a.aae010,a.ead031,a.aae145 " +
   		" FROM ad11 a,ac01 b,ad16 c ,ad13 d " +
   		" where  a.aaa121='K10053' and a.aac001=b.aac001 and aae117 in ("+aae117+")  " +
   		" and a.ead028=d.ead028 and d.ead030=c.ead030 " +
   		" and to_char(c.aae036,'yyyyMMdd')>='"+aae036+"' and to_char(c.aae036,'yyyyMMdd')<='"+aae036s+"'" +
   		" union all " +
   		" select  max(rownum+1) nm, '' eac001,'' aac003,'' aae010,sum(a.ead031) ead031, a.aae145 " +
   		" FROM ad11 a,ac01 b,ad16 c ,ad13 d " +
   		" where  a.aaa121='K10053' and a.aac001=b.aac001 and aae117 in ("+aae117+") and a.ead028=d.ead028 " +
   		" and to_char(c.aae036,'yyyyMMdd')>='"+aae036+"' and to_char(c.aae036,'yyyyMMdd')<='"+aae036s+"' " +
   		" and d.ead030=c.ead030  group by a.aae145  ) c " +
   		" where 1=1 ";

   	 if(aae145!=null && aae145!=""){
   	 	sql = sql+"and c.aae145 = '"+aae145+"'"; 
  	 }	
   	  sql = sql+" order by nm ";
   		
	odin.loadPageGridWithQueryParams("benefitList",{querySQL:sql,sqlType:"SQL"});
 }

 function print(){

 	if(change=='0'){
 		alert("请先点击查询");
 		return;
 	}
 	var aae145=document.all.aae145.value;
 	if(aae145==null || aae145==""){
 		aae145='0';
 	}
 	odin.reportPrint("JX01020006","Q001","CZNY "+document.all.aae036.value+" JSSJ "+document.all.aae036s.value+" MDS "+MDParam.param1+" ZFFS "+aae145);
 	change='0';
 }
 function expExcelData1(){
		expExcel("benefitList");
	} 
	
	function chang(){
		var benefitListStore = Ext.getCmp("benefitList").store;
	}
	
	function doChangeDate(obj){
		var date=obj.value;
		date=date.replace(/\s|\-/g, "");//去掉所有空格及"-"
		obj.value=date.substr(0,4)+"-"+date.substr(4,2)+"-"+date.substr(6,2);

}
	

