 var change='0';
  function query(){
  	change='1';
   var aa = document.all.aa.value;
   var bb =document.all.bb.value;
   var sql=" select count(distinct a.aac001) s1,sum(a.ead031) s2, "+
	" (select count(distinct b.aac001) "+
	" from ad11 b where b.aae117=0 "+
	" and to_char(b.AAE036,'yyyymmdd')>='"+aa+"' and to_char(b.AAE036,'yyyymmdd')<='"+bb+"' and b.aaa121=a.aaa121 ) s3, "+
	" (select nvl(sum(b.ead031),0) "+
	" from ad11 b where b.aae117=0 "+
	" and to_char(b.AAE036,'yyyymmdd')>='"+aa+"' and to_char(b.AAE036,'yyyymmdd')<='"+bb+"' and b.aaa121=a.aaa121 ) s4, "+
	" a.aaa121 s5 "+
	" from ad11 a "+
	" where  a.aae117=9 "+
	" and to_char(a.ead185,'yyyymmdd')>='"+aa+"' and to_char(a.ead185,'yyyymmdd')<='"+bb+"' "+
	" and a.aaa121 in ('K10030','K10031','K10032','K10033','K10051','N10012','N10013','K10001','A20043','A20024','D10006','D10031','K10057','K10056','') "+
	" group by a.aaa121 "+
	" union all"+
	" select count(distinct a.aac001) s1,sum(a.ead168) s2, "+
	" (select count(distinct b.aac001) "+
	" from ad10 b where b.ead136=0 "+
	" and to_char(b.AAE036,'yyyymmdd')>='"+aa+"' and to_char(b.AAE036,'yyyymmdd')<='"+bb+"' and b.aaa121=a.aaa121 ) s3, "+
	" (select nvl(sum(b.ead168),0) "+
	" from ad10 b where b.ead136=0 "+
	" and to_char(b.AAE036,'yyyymmdd')>='"+aa+"' and to_char(b.AAE036,'yyyymmdd')<='"+bb+"' and b.aaa121=a.aaa121 ) s4, "+
	" a.aaa121 s5 "+
	" from ad10 a "+
	" where  a.ead136=9 "+
	" and to_char(a.AAE079,'yyyymmdd')>='"+aa+"' and to_char(a.AAE079,'yyyymmdd')<='"+bb+"' "+
	" and a.aaa121 in ('A20062') "+
	" group by a.aaa121 ";

	//"(select aac001,aae117,aae036,aaa121,ead185,ead031 from ad11 union all select aac001,ead136 aae117,aae036,aaa121,AAE079 ead185,ead168 ead031 from ad10)"
	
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
	

