function sele(){
var aac001=document.all.aac001.value;
var begin =document.all.begin.value;
var end=document.all.end.value;
sql1="select ac01.aac003 aac003,ac01.aae135 aae135,ac01.eac001 eac001,substr(substr(a.DIGEST,instr(a.DIGEST,'终止类型:','1','1')+5,20),"+
" 0, instr(substr(a.DIGEST,instr(a.DIGEST,'终止类型:','1','1')+5,12),',',1,1)-1) zzlx, substr(substr(a.DIGEST,instr(a.DIGEST,'支付总额:','1','1')+5,20),"+
" 0, instr(substr(a.DIGEST,instr(a.DIGEST,'支付总额:','1','1')+5,12),',',1,1)-1) zfze,substr(substr(a.DIGEST,instr(a.DIGEST,'单位编码:','1','1')+5,20),"+
" 0,instr(substr(a.DIGEST,instr(a.DIGEST,'单位编码:','1','1')+5,12),',',1,1)-1) aab001,substr(substr(a.DIGEST,instr(a.DIGEST,'单位名称:','1','1')+5,20),"+
" 0, 300) aab004, decode(b.auflag,'0','未审核','1','已初审') auflag,decode(a.functionid,'5a14680b7d4a10815182618a415b841f','退休待遇终止支付','47813331ee30592d62c8c8dbcf27c5a2','退休待遇终止支付(乡镇)') functionid"+
" from sbds_userlog a,operationaudit b,ac01 ac01 where a.functionid in('5a14680b7d4a10815182618a415b841f','47813331ee30592d62c8c8dbcf27c5a2') "+
" and a.opseno=b.opseno and ac01.aac001=a.aac001 ";
   
if(aac001)
sql1=sql1+" and a.aac001='"+aac001+"'";
if(begin)
sql1=sql1+" and to_char(aae036,'yyyymmdd')>='"+begin+"'";
if(end)
sql1=sql1+" and to_char(aae036,'yyyymmdd')<='"+end+"'";
//odin.alert(sql1);
//querySQL=sql1;

odin.loadPageGridWithQueryParams("list1",{querySQL:sql1,sqlType:"SQL"});
}
function doSelect(record){
	document.all.aac001.value=record.aac001;
	sele();
}
function query(){
}

