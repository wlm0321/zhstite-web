 var change='0';
  function query(){
  	change='1';
   var aa = document.all.aa.value;
   var bb =document.all.bb.value;
   var sql="select rownum nm,b.aac003 aac003,b.eac001 eac001,a.ead031 ead031,to_char(aae036,'yyyymmdd') jssj" +
   		" from ad11 a,ac01 b where a.aaa121='L10025' and a.aae117=9 and a.aac001=b.aac001 " +
   		" and to_char(a.aae036,'yyyymmdd')>='"+aa+"' and to_char(a.aae036,'yyyymmdd')<='"+bb+"'";
	odin.loadPageGridWithQueryParams("benefitList",{querySQL:sql,sqlType:"SQL"});
 }

 function print(){

 	if(change=='0'){
 		alert("请先点击查询");
 		return;
 	}
 	var cc=(document.all.bb.value).substr(0,4)+'年'+(document.all.bb.value).substr(4,2)+'月';
 	odin.reportPrint("JX10210091","Q001","aa "+document.all.aa.value+" bb "+document.all.bb.value+" cc "+cc);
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
	

