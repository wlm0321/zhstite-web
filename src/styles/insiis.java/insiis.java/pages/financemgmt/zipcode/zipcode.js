 var change='0';
  function query(){
  	change='1';
   var aa = document.all.aa.value;
   var bb = document.all.bb.value;
   var sql="";
   if(MDParam.param1=='YB'){
   	sql= " select a.aac003 aac003,(c.elc007-c.ake029 ) aae119 ,"+
           " b.eac016 eac016 ,b.eac014 eac014 ,"+
		   " b.eac015 eac015,a.eac001 eac001,"+
		   " ltrim(trim(to_char(ceil((decode(greatest(mod(c.elc007-c.ake029,50000),200),200,2,"+
" decode(least(mod(c.elc007-c.ake029,50000),5000),5000,50,mod(c.elc007-c.ake029,50000)*0.01))+  "+
" floor((c.elc007-c.ake029)/50000)*50)*100)/100,'00000000000.00' )),0)  elc007,"+
" c.ake010 ake010 " +
" from ac01 a,kc54 b ,kc25 c,kc29 d,ad11 e " +
" where a.aac001=c.aac001 and b.aac001(+)=d.aac001  and d.aae145=b.aae145(+)   and d.aae145='12' " +
" and c.aka030='1'  and c.aka077='0'" +
" and c.aaz217=d.aaz217 and c.aka030='1'   and c.aka077='0'   and c.elc007-c.ake029>0" +
" and d.aae016='1' and d.eaz002='1' and e.aac001=b.aac001" +
" and to_char(e.aae036,'yyyymmdd')>='"+aa+"' and to_char(e.aae036,'yyyymmdd')<='"+bb+"'  and e.aaa121='K10001' and e.aae117='0' " ;
   }else{
   sql=" select a.aac003 aac003,(c.elc007-c.ake029 ) aae119 ,"+
           " b.eac016 eac016 ,b.eac014 eac014 ,"+
		   " b.eac015 eac015,a.eac001 eac001,    "+
		   " ltrim(trim(to_char(ceil((decode(greatest(mod(c.elc007-c.ake029,50000),200),200,2,"+
" decode(least(mod(c.elc007-c.ake029,50000),5000),5000,50,mod(c.elc007-c.ake029,50000)*0.01))+  "+
" floor((c.elc007-c.ake029)/50000)*50)*100)/100,'00000000000.00' )),0)  elc007,"+
" c.ake010 ake010 " +
" from ac01 a,kc54 b ,kc25 c,kc29 d,ad11 e " +
" where a.aac001=c.aac001 and b.aac001(+)=d.aac001  and d.aae145=b.aae145(+)   and d.aae145='12' " +
" and c.aka030='1'  and c.aka077='0'"+
" and c.aaz217=d.aaz217 and c.aka030='1'   and c.aka077='0'   and c.elc007-c.ake029>0 "  + 
" and d.aae016='1' and d.eaz002='1' and e.aac001=b.aac001"+
" and to_char(e.ead185,'yyyymmdd')>='"+aa+"'and to_char(e.ead185,'yyyymmdd')<='"+bb+"' and e.aaa121 in ('K10053','K10003') and e.aae117='9'";
     }
	odin.loadPageGridWithQueryParams("benefitList",{querySQL:sql,sqlType:"SQL"});
 }

 function print(){

 	if(change=='0'){
 		alert("请先点击查询");
 		return;
 	}
 if(MDParam.param1=='YB'){
 	odin.reportPrint("JX01020099","Q001","temp_data "+document.all.aa.value+" bb "+document.all.bb.value);
 }else{
 	odin.reportPrint("JX01020098","Q001","temp_data "+document.all.aa.value+" bb "+document.all.bb.value);
 }
 	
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
	

